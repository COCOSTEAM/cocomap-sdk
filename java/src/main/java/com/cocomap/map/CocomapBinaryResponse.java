package com.cocomap.map;

import java.util.Objects;

/** binary 成功响应（静态图等）。 */
public final class CocomapBinaryResponse {
  private final String contentType;
  private final byte[] content;

  CocomapBinaryResponse(String contentType, byte[] content) {
    this.contentType = Objects.requireNonNull(contentType, "contentType");
    this.content = Objects.requireNonNull(content, "content").clone();
  }

  public boolean isOk() {
    return true;
  }

  public String getContentType() {
    return contentType;
  }

  public byte[] getContent() {
    return content.clone();
  }

  public int getSize() {
    return content.length;
  }

  @Override
  public String toString() {
    return "CocomapBinaryResponse{contentType=" + contentType + ", size=" + content.length + "}";
  }
}
