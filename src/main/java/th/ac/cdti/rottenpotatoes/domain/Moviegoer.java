package th.ac.cdti.rottenpotatoes.domain;

import java.util.Objects;

/**
 * A moviegoer with a name and an email address.
 *
 * @param name the moviegoer's name
 * @param email the moviegoer's email address
 */
public record Moviegoer(String name, String email) {

  /**
   * Creates a moviegoer.
   *
   * @param name the moviegoer's name
   * @param email the moviegoer's email address
   * @throws NullPointerException if name or email is null
   * @throws IllegalArgumentException if the name is blank or the email lacks an at sign
   */
  public Moviegoer {
    Objects.requireNonNull(name, "name");
    Objects.requireNonNull(email, "email");
    if (name.isBlank()) {
      throw new IllegalArgumentException("name must not be blank");
    }
    if (!email.contains("@")) {
      throw new IllegalArgumentException("email must contain @");
    }
  }
}