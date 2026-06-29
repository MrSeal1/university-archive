import java.util.Objects;
import java.time.Year;

class VideoGame {
    String title;
    String developer;
    int releaseYear;
    String platform;

    public VideoGame() {

    }

    public VideoGame(String title, String developer, int releaseYear, String platform) {
        this.title = title;
        this.developer = developer;
        this.releaseYear = releaseYear;
        this.platform = platform;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getDeveloper() {
        return developer;
    }
    public void setDeveloper(String developer) {
        this.developer = developer;
    }

    public int getReleaseYear() {
        return releaseYear;
    }
    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getPlatform() {
        return platform;
    }
    public void setPlatform(String platform) {
        this.platform = platform;
    }


    @Override
    public boolean equals(Object obj) {
        if(obj == null) return false;
        if(!(obj instanceof VideoGame)) return false;

        VideoGame that = (VideoGame)obj;

        return this.title == that.title && this.developer == that.developer && this.releaseYear == that.releaseYear && this.platform == that.platform;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, developer);
    }

    @Override
    public String toString() {
        return title + ", " + developer + ", " + releaseYear + ", " + platform;   
    }

    public boolean isRetro() {
        int currentYear = Year.now().getValue();

        return releaseYear < currentYear - 20;
    }

    public boolean isSameDeveloper(VideoGame that) {
        return this.developer == that.developer;
    }
}