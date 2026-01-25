package com.feponiel.agora.infrastructure.http.utils;

import java.net.URI;

import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

public final class HttpLocationBuilder {

  private HttpLocationBuilder() {}

  public static URI fromResourceId(String resourceId) {
    return ServletUriComponentsBuilder
      .fromCurrentRequest()
      .path("/{id}")
      .buildAndExpand(resourceId)
      .toUri();
  }
}
