package com.feponiel.agora.infrastructure.providers;

import com.feponiel.agora.core.valueobjects.UniqueEntityId;
import com.feponiel.agora.domain.forum.application.providers.IdProvider;
import com.feponiel.agora.domain.forum.application.providers.AccessTokenProvider;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class AccessTokenProviderImpl implements AccessTokenProvider {

  private final IdProvider idProvider;

  @Value("${security.jwt.issuer}")
  private String issuer;

  @Value("${security.jwt.secret}")
  private String jwtSecret;

  @Value("${security.jwt.access-token-expiration}")
  private long accessTokenExpiration;

  private SecretKey secretKey;

  @PostConstruct
  void init() {
    this.secretKey = Keys.hmacShaKeyFor(
      jwtSecret.getBytes(StandardCharsets.UTF_8)
    );
  }

  @Override
  public String generate(UniqueEntityId memberId) {
    Instant now = Instant.now();

    return Jwts.builder()
      .setIssuer(issuer)
      .setSubject(idProvider.convertToString(memberId.getValue()))
      .setIssuedAt(Date.from(now))
      .setExpiration(Date.from(now.plusMillis(accessTokenExpiration)))
      .signWith(secretKey, SignatureAlgorithm.HS256)
      .compact();
  }

  @Override
  public boolean validate(String token) {
    try {
      parse(token);

      return true;
    } catch (JwtException | IllegalArgumentException e) {
      return false;
    }
  }

  @Override
  public UniqueEntityId extractMemberId(String token) {
    Claims claims = parse(token).getBody();

    byte[] idToBytes = idProvider.convertToBytes(claims.getSubject());

    return UniqueEntityId.create(idProvider, idToBytes);
  }

  private Jws<Claims> parse(String token) {
    return Jwts.parserBuilder()
      .requireIssuer(issuer)
      .setSigningKey(secretKey)
      .build()
      .parseClaimsJws(token);
  }
}
