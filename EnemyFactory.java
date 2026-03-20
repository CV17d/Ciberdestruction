public class EnemyFactory {
    public static Enemy createEnemy(String level) {
        if ("2".equals(level)) {
            return new MalwareBehemoth();
        }
        return new SecurityDrone();
    }
}
