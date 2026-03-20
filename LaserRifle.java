public class LaserRifle extends EquipmentDecorator {
    public LaserRifle(Hero hero) { super(hero); }
    
    @Override
    public String getDescription() { return hero.getDescription() + " + Rifle Láser"; }
    
    @Override
    public double getAttackDamage() { return hero.getAttackDamage() + 35.0; }
    
    @Override
    public String performAttack() { return hero.performAttack() + " ¡Dispara una ráfaga láser cegadora!"; }
}
