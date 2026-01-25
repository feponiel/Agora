package com.feponiel.agora.domain.forum.application.repositories;

import java.util.Optional;

import com.feponiel.agora.core.valueobjects.UniqueEntityId;
import com.feponiel.agora.domain.forum.business.entities.Session;

public interface SessionsRepository {
  void create(Session session);
  Optional<Session> findById(UniqueEntityId id);
  void deleteById(UniqueEntityId id);
}
