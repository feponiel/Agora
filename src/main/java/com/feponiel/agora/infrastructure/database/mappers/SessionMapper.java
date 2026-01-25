package com.feponiel.agora.infrastructure.database.mappers;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feponiel.agora.domain.forum.business.entities.Session;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class SessionMapper {
  private final ObjectMapper JSONMapper;

  public Session toDomain(String rawSession) {
    Session domainSession;

    try {
      domainSession = JSONMapper.readValue(rawSession, Session.class);
    } catch (Exception e) {
      throw new RuntimeException("Session deserializing error");
    }

    return domainSession;
  }

  public String toJSON(Session rawSession) {
    String JSONSession;

    try {
      JSONSession = JSONMapper.writeValueAsString(rawSession);
    } catch (JsonProcessingException e) {
      throw new RuntimeException("Session serializing error");
    }

    return JSONSession;
  }
}
