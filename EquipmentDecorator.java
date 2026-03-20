public abstract class EquipmentDecorator implements Hero {
    
    protected Hero hero; // Aquí guardamos al héroe que estamos decorando/equipando
    public EquipmentDecorator(Hero hero) {
        this.hero = hero;
    }
    @Override
    public String getDescription() {
        return hero.getDescription();
    }
    @Override
    public double getAttackDamage() {
        return hero.getAttackDamage();
    }
    @Override
    public double getHealthPoints() {
        return hero.getHealthPoints();
    }
    @Override
    public double getDefense() {
        return hero.getDefense();
    }
    @Override
    public String performAttack() {
        return hero.performAttack();
    }
}
