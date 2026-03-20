public class EnergyShield extends EquipmentDecorator {
    public EnergyShield(Hero hero) { super(hero); }
    
    @Override
    public String getDescription() { return hero.getDescription() + " + Escudo de Energía"; }
    
    @Override
    public double getDefense() { return hero.getDefense() + 40.0; }
}
