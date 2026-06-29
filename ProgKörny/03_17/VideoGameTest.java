import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class VideoGameTest {
    
    @Test
    void setReleaseYearTest() {
        VideoGame game = new VideoGame();

        game.setReleaseYear(2001);
        assertEquals(game.releaseYear, 2001);
    }

    @Test
    void getReleaseYearTest() {
        VideoGame game = new VideoGame("Resident Evil 4", "Capcom", 2003, "PS2");

        assertEquals(game.getReleaseYear(), 2003);
    }

    @Test
    void reflexivityTest() {
        VideoGame game = new VideoGame("Elden Ring", "FromSoftware", 2022, "PC");

        assertEquals(game, game);
    }

    @Test
    void symmetryTest() {
        VideoGame game1 = new VideoGame("Metal Gear Solid", "Konami", 1998, "PS1");
        VideoGame game2 = new VideoGame("Metal Gear Solid", "Konami", 1998, "PS1");

        assertEquals(game1, game2);
        assertEquals(game2, game1);
    }

    @Test
    void transitivityTest() {
        VideoGame game1 = new VideoGame("Doom Eternal", "id Software", 2020, "PC");
        VideoGame game2 = new VideoGame("Doom Eternal", "id Software", 2020, "PC");
        VideoGame game3 = new VideoGame("Doom Eternal", "id Software", 2020, "PC");

        assertEquals(game1, game2);
        assertEquals(game2, game3);
        assertEquals(game1, game3);
    }

    @Test
    void hashCodeTest() {
        VideoGame game1 = new VideoGame("Doom Eternal", "id Software", 2020, "PC");
        VideoGame game2 = new VideoGame("Doom Eternal", "id Software", 2020, "PC");

        assertEquals(game1.hashCode(), game2.hashCode());
    }

    @Test
    void toStringTest() {
        VideoGame game = new VideoGame("The Witcher 3: Wild Hunt", "CD Projekt Red", 2015, "PC");

        assertEquals(game.toString(), "The Witcher 3: Wild Hunt, CD Projekt Red, 2015, PC");
    }

    @Test
    void isRetroTest() {
        VideoGame game1 = new VideoGame("Silent Hill 2", "Konami", 2001, "PS2");

        assertTrue(game1.isRetro());
    }

    @Test
    void isSameDeveloperTest() {
        VideoGame game1 = new VideoGame("Silent Hill 2", "Konami", 2001, "PS2");
        VideoGame game2 = new VideoGame("Silent Hill 3", "Konami", 2003, "PS2");

        assertTrue(game1.isSameDeveloper(game2));
    }
}
