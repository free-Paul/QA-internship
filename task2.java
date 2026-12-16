public class HomeTask {
    public static void main(String[] args) {
//      # 1        
        byte level = 6;
        short armor = 150;
        int gold = 12500;
        long totalExperience = 5000000L;
        float damage = 13.7f;
        double criticalChance = 25.5;
        char heroClass = 'A';
        boolean isAggressive = false;
        
        System.out.println("Уровень: " + level);
        System.out.println("Броня: " + armor);
        System.out.println("Монеты: " + gold);
        System.out.println("Опыт: " + totalExperience);
        System.out.println("Урон: " + damage);
        System.out.println("Шанс крита: " + criticalChance);
        System.out.println("Класс: " + heroClass);
        System.out.println("Опасен: " + isAggressive);
        System.out.println();

//      # 2
        float r = 7.15f;
        final float PI = 3.14f;
        float s = PI * (r * r);
        System.out.println(s);
        System.out.println();
        
//      # 3
        final double PRICE_PER_KG = 250.50; // цена за кг
        final double DISCOUNT = 0.10; // скидка
        final int MIN_KG_FOR_DISCOUNT = 10; // 10кг нужно для скидки
        
        double userKg = 8.2;
        double totalCost = 0;
        
        if (userKg >= MIN_KG_FOR_DISCOUNT) {
            totalCost = userKg * PRICE_PER_KG * (1 - DISCOUNT);
            System.out.println(totalCost);
        } else {
            totalCost = userKg * PRICE_PER_KG;
            System.out.println(totalCost);
        }
    }
}
