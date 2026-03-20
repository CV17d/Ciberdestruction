public class ExoskeletonArmor extends EquipmentDecorator {
    public ExoskeletonArmor(Hero hero) {
        super(hero);
    }
    @Override
    public String getDescription() {
        return hero.getDescription() + " + Armadura de Exoesqueleto Militar";
    }
    @Override
    public double getDefense() {
        return hero.getDefense() + 60.0;
    }
}
