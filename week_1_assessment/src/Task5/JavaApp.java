package Task5;

public class JavaApp {
	public static void execution() {
		SaaSSubscription subscription = new SaaSSubscription();

        String tier = "PRO";
        String[] addons = {"STORAGE", "AI-MODULE"};
        boolean yearly = true;
        int referrals = 4;

        subscription.calculateRevenue(tier, addons, yearly, referrals);
	}
}
