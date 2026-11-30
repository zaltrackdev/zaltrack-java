package dev.zaltrack;

import java.util.Map;

/** Parameters of one endpoint, in wire order. Implemented by every class in {@code dev.zaltrack.params}. */
public interface ZalTrackParams {
  /** Wire name to value; null values are omitted from requests. */
  Map<String, Object> toMap();
}
