package com.feponiel.agora.domain.forum.business.entities;

import java.time.Instant;

import com.feponiel.agora.core.entities.Entity;
import com.feponiel.agora.core.valueobjects.UniqueEntityId;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

@Getter
public class Session extends Entity {
  private UniqueEntityId memberId;
  private String ipAddress;
  private String userAgent;
  private Instant createdAt;
  private Instant expiresAt;
  private Instant absoluteExpiresAt;

  @Builder
  private Session(
    @NonNull UniqueEntityId id,
    @NonNull UniqueEntityId memberId,
    @NonNull String ipAddress,
    @NonNull String userAgent,
    @NonNull Instant createdAt,
    @NonNull Instant expiresAt,
    @NonNull Instant absoluteExpiresAt
  ) {
    super(id);
    this.memberId = memberId;
    this.ipAddress = ipAddress;
    this.userAgent = userAgent;
    this.createdAt = createdAt;
    this.expiresAt = expiresAt;
    this.absoluteExpiresAt = absoluteExpiresAt;
  }

  public static SessionBuilder create() {
    return new SessionBuilder();
  }

  public boolean isExpired() {
    return this.expiresAt.isBefore(Instant.now());
  }
}
