import java.time.Year;

public class Movie {
    String title;
    String director;
    int releaseYear;
    int duration;
    String id;

    public Movie(String title, String director, int releaseYear, int duration) {
        this.title = title;
        this.director = director;
        this.releaseYear = releaseYear;
        this.duration = duration;

        String T = title.substring(0, 2).toLowerCase();
        String D = director.substring(director.length() - 2);
        String Y = Integer.toString(evszam_szamjegyek_osszege(releaseYear));
        String ID = T + D + Y;

        this.id = ID;
    }

    private int evszam_szamjegyek_osszege(int szam) {
        int osszeg = 0;
        while(szam > 0) {
            osszeg = osszeg + (szam % 10);
            szam = szam / 10;
        }
        return osszeg;
    }

    public String getTitle() {
        return title;
    }

    public String getDirector() {
        return director;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public int getDuration() {
        return duration;
    }

    public String getId() {
        return id;
    }

    public boolean isClassic() {
        return (Year.now().getValue() - this.releaseYear) > 25;
    }

    public boolean isSameDirector(Movie other) {
        return other.director == this.director;
    }

    public int compareLength(Movie other) {
        if(other.duration > this.duration) return 1;

        if(other.duration < this.duration) return -1;

        return 0;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj == null || !(obj instanceof Movie)) return false;

        Movie other = (Movie)obj;

        return other.id == this.id;
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return title + " (" + director + ") - " + releaseYear + ", " + duration + " perc, ID: " + id;
    }
}
