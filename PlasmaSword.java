public class PlasmaSword extends EquipmentDecorator {
    public PlasmaSword(Hero hero) {
        super(hero);
    }
    @Override
    public String getDescription() {
        return hero.getDescription() + " + Espada de Plasma";
    }
    @Override
    public double getAttackDamage() {
        return hero.getAttackDamage() + 45.0;
    }
    @Override
    public String performAttack() {
        return hero.performAttack() + " ¡La espada de plasma corta el aire con un zumbido letal!";
    }
}
