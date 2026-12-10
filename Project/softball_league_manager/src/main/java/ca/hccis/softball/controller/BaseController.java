package ca.hccis.softball.controller;

import ca.hccis.softball.model.bo.GameBO;
import ca.hccis.softball.model.dto.GameRequest;
import ca.hccis.softball.service.GameService;
import jakarta.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

/**
 * Base controller for the general functionality of the application.
 * The web layer which returns HTML views.
 * The controller receives a request, calls the service, and returns a response.
 * @author BML
 * @since 20261018
 */
@Controller
public class BaseController {
    private static final Logger logger = LoggerFactory.getLogger(BaseController.class);

    private final GameService service;

    @Autowired
    public BaseController(GameService service) {
        this.service = service;
    }

    // These model attributes are always added to the model anytime something routes through this controller.
    @ModelAttribute
    public void addIndexAttributes(Model model) {
        // Get the upcoming and past games and add them to the model.
        model.addAttribute("pastGames", service.getPlayedGames(LocalDate.now()));
        model.addAttribute("upcomingGames", service.getUnplayedGames(LocalDate.now()));

        // Get a sorted list of teams and add it to the model.
        model.addAttribute("teams", GameBO.selectAllTeamsSortedByPCT());
    }

    /**
     * Send the user to the home view.
     * TODO SPRINT 3 - List Functionality
     * @param session The current HTTP session
     * @return The home view
     * @author BML
     * @since 20261018
     */
    @RequestMapping("/")
    public String home(HttpSession session) {
        // TODO DONE Sprint 1 - Issue #1 Set the current date in the session.
        session.setAttribute("today", LocalDate.now());

        // Return the view.
        return "index";
    }

    /**
     * Send the user back to the index view.
     * TODO SPRINT 3 - Delete Functionality
     * @return The index view after deleting the game
     * @author BML
     * @since 20261028
     */
    @RequestMapping("/delete/{id}")
    public String delete(RedirectAttributes redirectAttributes, @PathVariable int id) {
        logger.info("Running the BaseController delete() method.");
        logger.debug("ID of game to delete: {}", id);

        // Make sure the game exists.
        if (service.existsById(id)) {
            // Get the game using the ID.
            GameRequest game = service.getGameById(id);

            // Try to delete the record.
            boolean wasDeleted = service.deleteGame(id);

            if (wasDeleted) {
                // Add a message to the model to tell the user that their game was deleted from the database. Use redirect attributes so that the message isn't lost on redirect.
                redirectAttributes.addFlashAttribute("successMessage", "%s vs. %s game deleted successfully.".formatted(game.homeTeamName(), game.awayTeamName()));
            }
        }

        return "redirect:/";
    }
}

