public class EquipmentFactory {
    // Devuelve el héroe con la nueva capa (decorador) por encima
    public static Hero equipItem(Hero hero, String itemType) {
        switch (itemType) {
            case "plasma": return new PlasmaSword(hero);
            case "laser": return new LaserRifle(hero);
            case "exo": return new ExoskeletonArmor(hero);
            case "shield": return new EnergyShield(hero);
            case "nano": return new NanobotInjection(hero);
            default: return hero;
        }
    }
}
