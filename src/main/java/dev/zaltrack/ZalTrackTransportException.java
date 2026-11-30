package dev.zaltrack;

/** The request failed before a complete HTTP response was received (network error, timeout). */
public final class ZalTrackTransportException extends ZalTrackException {
  private static final long serialVersionUID = 1L;

  /** Creates the exception. */
  public ZalTrackTransportException(String message, Throwable cause) {
    super(message, cause);
  }
}
