import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MovieTest {
    @Test
    public void constructorTest() {
        Movie movie = new Movie("Inception", "Christopher Nolan", 2010, 148);
        assertEquals("Inception", movie.getTitle());
        assertEquals("Christopher Nolan", movie.getDirector());
        assertEquals(2010, movie.getReleaseYear());
        assertEquals(148, movie.getDuration());
        assertEquals("inan3", movie.getId());
    }

    @Test
    public void isClassicTest() {
        Movie movie = new Movie("Inception", "Christopher Nolan", 2010, 148);
        assertFalse(movie.isClassic());

        Movie movie2 = new Movie("Jumanji", "Joe Johnston", 1996, 104);
        assertTrue(movie2.isClassic());
    }

    @Test
    public void isSameDirectorTest() {
        Movie movie1 = new Movie("Inception", "Christopher Nolan", 2010, 148);
        Movie movie2 = new Movie("Interstellar", "Christopher Nolan", 2014, 169);
        Movie movie3 = new Movie("Jumanji", "Joe Johnston", 1996, 104);

        assertTrue(movie1.isSameDirector(movie2));
        assertFalse(movie1.isSameDirector(movie3));
    }

    @Test
    public void compareLength() {
        Movie movie1 = new Movie("Inception", "Christopher Nolan", 2010, 148);
        Movie movie2 = new Movie("Interstellar", "Christopher Nolan", 2014, 169);
        Movie movie3 = new Movie("Valami kitalált", "Valaki Híres", 2025, 148);
        
        assertEquals(1, movie1.compareLength(movie2));
        assertEquals(-1, movie2.compareLength(movie1));
        assertEquals(0, movie1.compareLength(movie3));
    }
}
