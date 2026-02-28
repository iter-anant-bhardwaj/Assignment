package Task5;

public class SaaSSubscription {
	public double calculateRevenue(String tier, String[] addons, boolean yearly, int referrals) {

        double base = getBasePrice(tier);
        double addonsTotal = 0;

        System.out.println("Base = " + (int) base);

        // Printing Addons in required format
        System.out.print("Addons = ");
        for (int i = 0; i < addons.length; i++) {
            double price = getSingleAddonPrice(addons[i]);
            addonsTotal += price;

            System.out.print((int) price);
            if (i < addons.length - 1) {
                System.out.print(" + ");
            }
        }
        System.out.println(" = " + (int) addonsTotal);

        double subtotal = base + addonsTotal;
        System.out.println("Subtotal = " + (int) subtotal);

        // Yearly Discount
        double discount = 0;
        if (yearly) {
            discount = subtotal * 0.15;
            System.out.println("Yearly discount = " + (int) discount);
            subtotal -= discount;
            System.out.println("After discount = " + (int) subtotal);
        }

        // Referral Bonus
        double referralBonus = referrals * 500;
        System.out.println("Referrals = +" + (int) referralBonus);

        double finalRevenue = subtotal + referralBonus;
        System.out.println("Final Revenue = " + (int) finalRevenue);

        return finalRevenue;
    }

    private double getBasePrice(String tier) {
        switch (tier) {
            case "BASIC": return 3000;
            case "PRO": return 8000;
            case "ENTERPRISE": return 20000;
            default: return 0;
        }
    }

    private double getSingleAddonPrice(String addon) {
        switch (addon) {
            case "STORAGE": return 2000;
            case "SUPPORT": return 5000;
            case "AI-MODULE": return 12000;
            default: return 0;
        }
    }
}
