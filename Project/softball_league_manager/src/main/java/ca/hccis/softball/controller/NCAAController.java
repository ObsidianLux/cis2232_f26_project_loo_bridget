package ca.hccis.softball.controller;

import ca.hccis.softball.model.domain.NCAA;
import ca.hccis.softball.model.domain.School;
import ca.hccis.softball.util.NetworkUtility;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/ncaa")
public class NCAAController {
    private static final Logger logger = LoggerFactory.getLogger(NCAAController.class);

    public NCAAController() {}

    @RequestMapping("")
    public String home(Model model) {
        // Connect to the API and retrieve a list of conferences for the FBS division.
        String division = NetworkUtility.connectToApi(NCAA.getConnectionString("fbs"));

        logger.info("Connected to division {}", division);

        model.addAttribute("NCAA", new NCAA(division));

        return "externalAPI/ncaa";
    }

    @RequestMapping("/submit")
    public String submit(@RequestParam("selectedConference") String selectedConference, Model model) {
        logger.info("Selected conference {}", selectedConference);

        // Connect to the API and retrieve a list of conferences for the FBS division.
        String division = NetworkUtility.connectToApi(NCAA.getConnectionString("fbs"));

        // Create a new NCAA object and set the selected conference.
        NCAA ncaa = new NCAA(division);
        ncaa.setSelectedConference(selectedConference);

        // Get a list of schools for the selected conference.
        List<School> schools = ncaa.getSelectedStandings();

        logger.info("Retrieved schools {}", schools);

        // Add the NCAA and schools list to the model for access in the view.
        model.addAttribute("NCAA", ncaa);
        model.addAttribute("schools", schools);

        return "externalAPI/ncaa";
    }
}
