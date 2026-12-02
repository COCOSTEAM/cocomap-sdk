package com.cocomap.map;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

/** 轻量 JSON 解析（仅支持 SDK 需要的 object 结构）。 */
final class JsonLite {
  private JsonLite() {}

  static Map<String, Object> parseObject(String json) {
    if (json == null || json.isBlank()) {
      throw new IllegalArgumentException("空响应体");
    }
    Object parsed = new Parser(json.trim()).parseValue();
    if (!(parsed instanceof Map)) {
      throw new IllegalArgumentException("响应必须是 JSON 对象");
    }
    Map<?, ?> map = (Map<?, ?>) parsed;
    Map<String, Object> out = new LinkedHashMap<>();
    for (Map.Entry<?, ?> entry : map.entrySet()) {
      out.put(String.valueOf(entry.getKey()), entry.getValue());
    }
    return out;
  }

  /** 校验任意 JSON 值（object / array / scalar） */
  static void assertValidJson(String json) {
    if (json == null || json.isBlank()) {
      throw new IllegalArgumentException("空 JSON");
    }
    new Parser(json.trim()).parseValue();
  }

  static String stringify(Object value) {
    if (value == null) return "null";
    if (value instanceof String) return quote((String) value);
    if (value instanceof Number || value instanceof Boolean) return String.valueOf(value);
    if (value instanceof Map) {
      StringJoiner joiner = new StringJoiner(",", "{", "}");
      for (Map.Entry<?, ?> entry : ((Map<?, ?>) value).entrySet()) {
        joiner.add(quote(String.valueOf(entry.getKey())) + ":" + stringify(entry.getValue()));
      }
      return joiner.toString();
    }
    if (value instanceof List) {
      StringJoiner joiner = new StringJoiner(",", "[", "]");
      for (Object item : (List<?>) value) {
        joiner.add(stringify(item));
      }
      return joiner.toString();
    }
    return quote(String.valueOf(value));
  }

  private static String quote(String text) {
    StringBuilder sb = new StringBuilder("\"");
    for (int i = 0; i < text.length(); i++) {
      char c = text.charAt(i);
      switch (c) {
        case '\\':
          sb.append("\\\\");
          break;
        case '"':
          sb.append("\\\"");
          break;
        case '\n':
          sb.append("\\n");
          break;
        case '\r':
          sb.append("\\r");
          break;
        case '\t':
          sb.append("\\t");
          break;
        default:
          sb.append(c);
      }
    }
    return sb.append('"').toString();
  }

  private static final class Parser {
    private final String text;
    private int index;

    Parser(String text) {
      this.text = text;
      this.index = 0;
    }

    Object parseValue() {
      skipWs();
      char c = text.charAt(index);
      if (c == '{') return parseObject();
      if (c == '[') return parseArray();
      if (c == '"') return parseString();
      if (c == 't' || c == 'f' || c == 'n') return parseLiteral();
      return parseNumber();
    }

    Map<String, Object> parseObject() {
      Map<String, Object> map = new LinkedHashMap<>();
      index++; // {
      skipWs();
      if (peek('}')) {
        index++;
        return map;
      }
      while (true) {
        skipWs();
        String key = parseString();
        skipWs();
        expect(':');
        map.put(key, parseValue());
        skipWs();
        if (peek('}')) {
          index++;
          break;
        }
        expect(',');
      }
      return map;
    }

    List<Object> parseArray() {
      List<Object> list = new ArrayList<>();
      index++; // [
      skipWs();
      if (peek(']')) {
        index++;
        return list;
      }
      while (true) {
        list.add(parseValue());
        skipWs();
        if (peek(']')) {
          index++;
          break;
        }
        expect(',');
        skipWs();
      }
      return list;
    }

    String parseString() {
      index++; // "
      StringBuilder sb = new StringBuilder();
      while (index < text.length()) {
        char c = text.charAt(index++);
        if (c == '"') return sb.toString();
        if (c == '\\') {
          char esc = text.charAt(index++);
          switch (esc) {
            case '"':
            case '\\':
            case '/':
              sb.append(esc);
              break;
            case 'b':
              sb.append('\b');
              break;
            case 'f':
              sb.append('\f');
              break;
            case 'n':
              sb.append('\n');
              break;
            case 'r':
              sb.append('\r');
              break;
            case 't':
              sb.append('\t');
              break;
            case 'u':
              sb.append((char) Integer.parseInt(text.substring(index, index + 4), 16));
              index += 4;
              break;
            default:
              sb.append(esc);
              break;
          }
        } else {
          sb.append(c);
        }
      }
      throw new IllegalArgumentException("Unterminated string");
    }

    Object parseLiteral() {
      if (text.startsWith("true", index)) {
        index += 4;
        return Boolean.TRUE;
      }
      if (text.startsWith("false", index)) {
        index += 5;
        return Boolean.FALSE;
      }
      if (text.startsWith("null", index)) {
        index += 4;
        return null;
      }
      throw new IllegalArgumentException("Invalid literal at " + index);
    }

    Number parseNumber() {
      int start = index;
      while (index < text.length()) {
        char c = text.charAt(index);
        if ((c >= '0' && c <= '9') || c == '-' || c == '+' || c == '.' || c == 'e' || c == 'E') {
          index++;
        } else {
          break;
        }
      }
      String num = text.substring(start, index);
      if (num.contains(".") || num.contains("e") || num.contains("E")) return Double.valueOf(num);
      return Long.valueOf(num);
    }

    void skipWs() {
      while (index < text.length() && Character.isWhitespace(text.charAt(index))) index++;
    }

    boolean peek(char c) {
      return index < text.length() && text.charAt(index) == c;
    }

    void expect(char c) {
      if (!peek(c)) throw new IllegalArgumentException("Expected '" + c + "' at " + index);
      index++;
    }
  }
}
