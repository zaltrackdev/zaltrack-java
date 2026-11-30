package dev.zaltrack.params;

import dev.zaltrack.ZalTrackParams;
import dev.zaltrack.ZalTrackSerializationException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Parameters for {@code GET /search}.
 *
 * <p>Generated from the ZalTrack OpenAPI document. Do not edit by hand.
 */
public final class SearchZalandoParams implements ZalTrackParams {
  private final Map<String, Object> values;

  private SearchZalandoParams(Map<String, Object> values) {
    this.values = values;
  }

  /** Returns a new builder. */
  public static Builder builder() {
    return new Builder();
  }

  @Override
  public Map<String, Object> toMap() {
    return values;
  }

  /** Builder for {@link SearchZalandoParams}. */
  public static final class Builder {
    private final Map<String, Object> values = new LinkedHashMap<>();

    private Builder() {}

    /** Required. Keywords */
    public Builder query(String value) {
      values.put("query", value);
      return this;
    }

    /** Zalando store, e.g. de for zalando.de Allowed values: de, fr, it, es, co.uk. Default: "de". */
    public Builder marketplace(String value) {
      values.put("marketplace", value);
      return this;
    }

    /** Validates required parameters and returns the immutable {@link SearchZalandoParams}. */
    public SearchZalandoParams build() {
      if (values.get("query") == null) {
        throw new ZalTrackSerializationException("The \"query\" parameter is required.", "query");
      }
      return new SearchZalandoParams(java.util.Collections.unmodifiableMap(new LinkedHashMap<>(values)));
    }
  }
}
