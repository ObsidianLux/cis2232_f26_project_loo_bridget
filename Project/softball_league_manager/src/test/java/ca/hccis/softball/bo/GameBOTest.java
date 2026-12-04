package ca.hccis.softball.bo;

import ca.hccis.softball.model.bo.GameBO;
import ca.hccis.softball.model.dto.GameRequest;
import ca.hccis.softball.model.dto.InningRequest;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GameBOTest {
    private static final String HOME = "Hit Happens";
    private static final String AWAY = "Bat Intentions";

    // Boilerplate method to create a game for testing.
    private GameRequest getTestGame(List<InningRequest> innings) {
        return new GameRequest(
                1,
                HOME,
                AWAY,
                LocalDate.parse("2026-11-30"),
                false,
                null,
                innings
        );
    }

    @Test
    void getWinningTeam_awayScoresMore_returnsAwayTeam() {
        GameRequest game = getTestGame(List.of(
                new InningRequest(2, 3),
                new InningRequest(0, 2),
                new InningRequest(1, 1)
        ));

        assertEquals(AWAY, GameBO.getWinningTeam(game));
    }

    @Test
    void runTotals_SumAcrossAllInnings_HomeHas3_AwayHas6() {
        GameRequest game = getTestGame(List.of(
                new InningRequest(2, 3),
                new InningRequest(0, 2),
                new InningRequest(1, 1)
        ));

        assertEquals(3, GameBO.getHomeRuns(game));
        assertEquals(6, GameBO.getAwayRuns(game));
    }
}
