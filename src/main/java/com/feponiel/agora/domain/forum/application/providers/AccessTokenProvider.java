package com.feponiel.agora.domain.forum.application.providers;

import com.feponiel.agora.core.valueobjects.UniqueEntityId;

public interface AccessTokenProvider {
  String generate(UniqueEntityId memberId);
  boolean validate(String token);
  UniqueEntityId extractMemberId(String token);
}
