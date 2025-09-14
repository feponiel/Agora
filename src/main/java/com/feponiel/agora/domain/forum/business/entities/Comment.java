package com.feponiel.agora.domain.forum.business.entities;

import java.time.Instant;

import com.feponiel.agora.core.entities.Entity;
import com.feponiel.agora.core.valueobjects.UniqueEntityId;

import lombok.Getter;
import lombok.NonNull;

@Getter
public abstract class Comment extends Entity {
  private final UniqueEntityId authorId;
  private String content;
  private final Instant createdAt;
  private Instant updatedAt;

  protected Comment(
    @NonNull UniqueEntityId id,
    @NonNull UniqueEntityId authorId,
    @NonNull String content,
    Instant createdAt,
    Instant updatedAt
  ) {
    super(id);
    this.authorId = authorId;
    this.content = content;
    this.createdAt = (createdAt != null) ? createdAt : Instant.now();
    this.updatedAt = updatedAt;
  }

  protected void touch() {
    this.updatedAt = Instant.now();
  }

  public void editContent(String newContent) {
    this.content = newContent;
    this.touch();
  }
}
