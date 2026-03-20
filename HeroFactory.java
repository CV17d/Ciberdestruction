public class HeroFactory {
    public static Hero createHero(String type) {
        if ("android".equals(type)) {
            return new AndroidSoldier();
        }
        return new CyberSurvivor();
    }
}
