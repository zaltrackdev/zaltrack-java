package dev.zaltrack;

/** The client configuration is missing or unusable. */
public final class ZalTrackConfigurationException extends ZalTrackException {
  private static final long serialVersionUID = 1L;

  /** Creates the exception. */
  public ZalTrackConfigurationException(String message) {
    super(message, null);
  }

  /** Creates the exception with a cause. */
  public ZalTrackConfigurationException(String message, Throwable cause) {
    super(message, cause);
  }
}
