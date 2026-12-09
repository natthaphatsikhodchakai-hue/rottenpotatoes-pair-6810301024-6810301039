package th.ac.cdti.rottenpotatoes.acceptance;

import static org.assertj.core.api.Assertions.assertThat;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import th.ac.cdti.rottenpotatoes.domain.Movie;
import th.ac.cdti.rottenpotatoes.domain.MovieCatalog;
import th.ac.cdti.rottenpotatoes.domain.Rating;

/** Step definitions for the movie features, run directly against the plain-Java domain. */
public class MovieSteps {

  private final List<Movie> movies = new ArrayList<>();
  private List<String> shown;

  @Given("a movie {string} rated {string} released in {int} is in the catalog")
  public void addMovieToTheCatalog(String title, String label, int year) {
    movies.add(new Movie(title, Rating.fromLabel(label), "", LocalDate.of(year, 1, 1)));
  }

  @Given("the catalog is empty")
  public void theCatalogIsEmpty() {
    movies.clear();
  }

  /** Keeps only the titles, because the Then steps compare titles. */
  @When("I filter movies by rating {string}")
  public void filterMoviesByRating(String label) {
    shown = new MovieCatalog(movies).byRating(Rating.fromLabel(label))
            .stream().map(Movie::title).toList();
  }

  /** Sorts movies newest first and keeps their titles for comparison. */
  @When("I sort movies newest first")
  public void sortMoviesNewestFirst() {
    shown = new MovieCatalog(movies).newestFirst(movies.size())
            .stream().map(Movie::title).toList();
  }

  @When("I sort movies alphabetically")
  public void sortMoviesAlphabetically() {
    shown = new MovieCatalog(movies).titlesSorted();
  }

  @Then("I should see {string}")
  public void shouldSee(String title) {
    assertThat(shown).contains(title);
  }

  @Then("I should not see {string}")
  public void shouldNotSee(String title) {
    assertThat(shown).doesNotContain(title);
  }

  /** Checks that the shown movie titles match the expected comma-separated order. */
  @Then("I should see the titles {string} in that order")
  public void shouldSeeTheTitlesInThatOrder(String titles) {
    List<String> expected = titles.isBlank()
            ? List.of()
            : Arrays.asList(titles.split(", "));
    assertThat(shown).containsExactlyElementsOf(expected);
  }

  @Then("I should see no movies")
  public void shouldSeeNoMovies() {
    assertThat(shown).isEmpty();
  }
}