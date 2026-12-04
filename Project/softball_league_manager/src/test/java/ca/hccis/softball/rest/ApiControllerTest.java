package ca.hccis.softball.rest;

import ca.hccis.softball.model.dto.GameRequest;
import ca.hccis.softball.service.GameService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ApiControllerTest {
    @Mock
    private GameService service;

    @InjectMocks
    private ApiController controller;

    private static final String HOME = "Hit Happens";
    private static final String AWAY = "Bat Intentions";

    private GameRequest testGame() {
        return new GameRequest(1, HOME, AWAY, LocalDate.now().minusDays(1), false, null, List.of());
    }

    @Test
    void getGameById_existingGame_returns200WithBody() {
        GameRequest game = testGame();

        when(service.getGameById(1)).thenReturn(game);
        ResponseEntity<GameRequest> response = controller.getGameById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(game, response.getBody());
    }

    @Test
    void deleteGame_existingID_returns204WithNoBody() {
        ResponseEntity<Void> response = controller.deleteGame(1);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());

        verify(service).deleteGame(1);
    }
}
