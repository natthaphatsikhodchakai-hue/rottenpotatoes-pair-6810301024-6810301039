package th.ac.cdti.rottenpotatoes.domain;

/** Movie ratings and their display labels. */
public enum Rating {
  G("G"),
  PG("PG"),
  PG13("PG-13"),
  R("R"),
  NC17("NC-17");

  private final String label;

  Rating(String label) {
    this.label = label;
  }

  /** Returns the display label for this rating. */
  public String label() {
    return label;
  }

  /**
   * Finds the rating with the given display label.
   *
   * @param label the display label to look up
   * @return the rating with that label
   * @throws IllegalArgumentException if no rating has that label
   */
  public static Rating fromLabel(String label) {
    for (Rating r : values()) {
      if (r.label.equals(label)) {
        return r;
      }
    }
    throw new IllegalArgumentException("unknown rating: " + label);
  }
}