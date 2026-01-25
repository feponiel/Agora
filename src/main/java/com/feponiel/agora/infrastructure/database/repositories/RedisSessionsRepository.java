package com.feponiel.agora.infrastructure.database.repositories;

import java.time.Duration;
import java.time.Instant;
import java.util.Optional;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import com.feponiel.agora.core.valueobjects.UniqueEntityId;
import com.feponiel.agora.domain.forum.application.providers.IdProvider;
import com.feponiel.agora.domain.forum.application.repositories.SessionsRepository;
import com.feponiel.agora.domain.forum.business.entities.Session;
import com.feponiel.agora.infrastructure.database.mappers.SessionMapper;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class RedisSessionsRepository implements SessionsRepository {
  private final RedisTemplate<String, String> entityManager;
  private final SessionMapper sessionMapper;
  private final IdProvider idProvider;

  @Override
  public void create(Session session) {
    final String sessionKey = "session:" + idProvider.convertToString(session.getId().getValue());
    final String sessionContent = sessionMapper.toJSON(session);

    Duration ttl = Duration.between(Instant.now(), session.getExpiresAt());

    entityManager.opsForValue().set(sessionKey, sessionContent, ttl);
  }

  @Override
  public Optional<Session> findById(UniqueEntityId id) {
    final String sessionKey = "session:" + idProvider.convertToString(id.getValue());

    final String rawSession = entityManager.opsForValue().get(sessionKey);
    
    return Optional.ofNullable(rawSession)
      .map(sessionMapper::toDomain);
  }

  @Override
  public void deleteById(UniqueEntityId id) {
    final String sessionKey = "session:" + idProvider.convertToString(id.getValue());

    entityManager.delete(sessionKey);
  }
  
}
