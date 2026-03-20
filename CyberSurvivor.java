public class CyberSurvivor implements Hero {
    @Override
    public String getDescription() {
        return "Superviviente Cibernético (Base)";
    }
    @Override
    public double getAttackDamage() {
        return 10.0;
    }
    @Override
    public double getHealthPoints() {
        return 100.0;
    }
    @Override
    public double getDefense() {
        return 5.0;
    }
    @Override
    public String performAttack() {
        return "Lanza un golpe directo con sus puños desnudos.";
    }
}
