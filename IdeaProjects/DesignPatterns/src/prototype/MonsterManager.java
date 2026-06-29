package prototype;

public class MonsterManager {

    private Beholder beholder;
    private Ogre ogre;

    public MonsterManager() {
        beholder = new Beholder();
        ogre = new Ogre();
    }

    public Beholder createBeholder() {
        return (Beholder) beholder.clone();
    }

    public Ogre createOgre() {
        return (Ogre) ogre.clone();
    }
}
