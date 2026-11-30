package dev.zaltrack.params;

import dev.zaltrack.ZalTrackParams;
import dev.zaltrack.ZalTrackSerializationException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Parameters for {@code GET /history}.
 *
 * <p>Generated from the ZalTrack OpenAPI document. Do not edit by hand.
 */
public final class GetArticleHistoryParams implements ZalTrackParams {
  private final Map<String, Object> values;

  private GetArticleHistoryParams(Map<String, Object> values) {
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

  /** Builder for {@link GetArticleHistoryParams}. */
  public static final class Builder {
    private final Map<String, Object> values = new LinkedHashMap<>();

    private Builder() {}

    /** Required. Zalando article reference (NI112N022-A11) */
    public Builder articleId(String value) {
      values.put("article_id", value);
      return this;
    }

    /** Zalando store, e.g. de for zalando.de Allowed values: de, fr, it, es, co.uk. Default: "de". */
    public Builder marketplace(String value) {
      values.put("marketplace", value);
      return this;
    }

    /** History period in days. The free plan reads the last 30: history_days says which period was returned. Default: 90. */
    public Builder days(Long value) {
      values.put("days", value);
      return this;
    }

    /** Validates required parameters and returns the immutable {@link GetArticleHistoryParams}. */
    public GetArticleHistoryParams build() {
      if (values.get("article_id") == null) {
        throw new ZalTrackSerializationException("The \"article_id\" parameter is required.", "article_id");
      }
      return new GetArticleHistoryParams(java.util.Collections.unmodifiableMap(new LinkedHashMap<>(values)));
    }
  }
}
