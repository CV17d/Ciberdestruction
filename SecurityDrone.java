public class SecurityDrone implements Enemy {
    @Override
    public String getName() { return "Dron de Seguridad Corrupto (Nivel 1)"; }
    
    @Override
    public double getHealthPoints() { return 80.0; }
    
    @Override
    public double getAttackDamage() { return 20.0; // Daño moderado
    } 
}
