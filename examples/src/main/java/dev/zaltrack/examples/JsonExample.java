package dev.zaltrack.examples;

import dev.zaltrack.ApiResponse;
import dev.zaltrack.ZalTrackClient;
import dev.zaltrack.params.SearchZalandoParams;

/** Run with ZALTRACK_API_KEY set. */
public final class JsonExample {
  private JsonExample() {}

  public static void main(String[] args) throws Exception {
    ZalTrackClient client = ZalTrackClient.fromEnv();
    ApiResponse response = client.searchZalando(SearchZalandoParams.builder().query("nike trainers").build());
    System.out.println(response.json().toPrettyString());
  }
}
