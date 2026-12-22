package th.ac.cdti.rottenpotatoes.web;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import th.ac.cdti.rottenpotatoes.domain.Rating;
import th.ac.cdti.rottenpotatoes.persistence.StoredMovie;
import th.ac.cdti.rottenpotatoes.service.MovieService;

/** Web layer for listing, showing, creating, editing and deleting movies. */
@Controller
@RequestMapping("/movies")
public class MoviesController {

  private final MovieService movies;

  public MoviesController(MovieService movies) {
    this.movies = movies;
  }

  /** The rating choices that the form page lists in its select box. */
  @ModelAttribute("ratings")
  public Rating[] ratings() {
    return Rating.values();
  }

  /** Shows every movie. */
  @GetMapping
  public String index(Model model) {
    model.addAttribute("movies", movies.all());
    return "movies/index";
  }

  /** Shows an empty form. */
  @GetMapping("/new")
  public String newForm(@ModelAttribute("movieForm") MovieForm form) {
    return "movies/new";
  }

  /**
   * Saves a valid form and redirects to the list (Post/Redirect/Get). An invalid form is
   * shown again with its field errors, and nothing is saved.
   */
  @PostMapping("/{id}")
  public String update(
      @Valid @ModelAttribute("movieForm") MovieForm form,
      BindingResult errors,
      @PathVariable long id,
      Model model,
      RedirectAttributes redirect) {
    model.addAttribute("movieId", id);
    if (errors.hasErrors()) {
      return "movies/edit";
    }
    StoredMovie saved = movies.update(id, form.toMovie());
    redirect.addFlashAttribute("notice",
        "Movie '%s' was updated.".formatted(saved.movie().title()));
    return "redirect:/movies/" + id;
  }

  /** Creates a movie from a valid form. */
  @PostMapping
  public String create(
      @Valid @ModelAttribute("movieForm") MovieForm form,
      BindingResult errors, // must directly follow the validated parameter
      RedirectAttributes redirect) {
    if (errors.hasErrors()) {
      return "movies/new";
    }
    StoredMovie saved = movies.add(form.toMovie());
    redirect.addFlashAttribute("notice", "Movie '%s' was added.".formatted(saved.movie().title()));
    return "redirect:/movies";
  }

  /** Shows one movie; an unknown id is a MovieNotFoundException from the service. */
  @GetMapping("/{id}/edit")
  public String editForm(@PathVariable long id, Model model) {
    model.addAttribute("movieId", id);
    model.addAttribute("movieForm", MovieForm.from(movies.get(id)));
    return "movies/edit";
  }

  /** Shows the details of one movie. */
  @GetMapping("/{id}")
  public String show(@PathVariable long id, Model model) {
    model.addAttribute("movie", movies.get(id));
    return "movies/show";
  }

  /** Deletes a movie and redirects to the list. */
  @PostMapping("/{id}/delete")
  public String delete(@PathVariable long id, RedirectAttributes redirect) {
    movies.delete(id);
    redirect.addFlashAttribute("notice", "Movie " + id + " was deleted.");
    return "redirect:/movies";
  }
}
