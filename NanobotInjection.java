public class NanobotInjection extends EquipmentDecorator {
    public NanobotInjection(Hero hero) {
        super(hero);
    }
    @Override
    public String getDescription() {
        return hero.getDescription() + " + Buff: Nanobots Regenerativos";
    }
    @Override
    public double getHealthPoints() {
        return hero.getHealthPoints() + 200.0;
    }
    
    @Override
    public String performAttack() {
        return hero.performAttack() + " (Los nanobots aceleran tu metabolismo en pleno combate).";
    }
}
