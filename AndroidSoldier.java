public class AndroidSoldier implements Hero {
    @Override
    public String getDescription() { return "Soldado Androide Modelo X (Elite)"; }
    
    @Override
    public double getAttackDamage() { return 15.0; }
    
    @Override
    public double getHealthPoints() { return 120.0; }
    
    @Override
    public double getDefense() { return 10.0; }
    
    @Override
    public String performAttack() { return "Ejecuta una maniobra táctica letal."; }
}
