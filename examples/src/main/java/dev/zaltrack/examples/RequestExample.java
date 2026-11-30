package dev.zaltrack.examples;

import dev.zaltrack.ApiResponse;
import dev.zaltrack.ZalTrackApiException;
import dev.zaltrack.ZalTrackClient;
import java.util.Map;

/** Run with ZALTRACK_API_KEY set. */
public final class RequestExample {
  private RequestExample() {}

  public static void main(String[] args) throws Exception {
    ZalTrackClient client = ZalTrackClient.fromEnv();
    try {
      ApiResponse response = client.request("GET", "/account", Map.of());
      System.out.println(response.text());
    } catch (ZalTrackApiException e) {
      System.err.println("HTTP " + e.status() + ": " + e.getMessage());
    }
  }
}
