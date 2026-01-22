package com.feponiel.agora.infrastructure.providers;

import com.feponiel.agora.domain.forum.application.providers.RefreshTokenProvider;

import java.security.SecureRandom;
import java.util.Base64;

public class RefreshTokenProviderImpl implements RefreshTokenProvider {
  private static final SecureRandom secureRandom = new SecureRandom();
  private static final Base64.Encoder encoder = Base64.getUrlEncoder().withoutPadding();

  @Override
  public String generate() {
    byte[] randomBytes = new byte[64]; // 512 bits
    secureRandom.nextBytes(randomBytes);
    return encoder.encodeToString(randomBytes);
  }
}
