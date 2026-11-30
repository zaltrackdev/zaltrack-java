package dev.zaltrack;

/** Base class for every SDK-defined exception. */
public class ZalTrackException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  /** Creates the exception. */
  public ZalTrackException(String message, Throwable cause) {
    super(message, cause);
  }
}
