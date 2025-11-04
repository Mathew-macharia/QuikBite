public class Student extends User {
    private double mealPlanBalance;

    public Student(String userId, String username, String password, double mealPlanBalance) {
        super(userId, username, password);
        this.mealPlanBalance = mealPlanBalance;
    }

    public double getMealPlanBalance() {
        return mealPlanBalance;
    }

    public void deductBalance(double amount) {
        if (amount <= mealPlanBalance) {
            mealPlanBalance -= amount;
        } else {
            throw new IllegalArgumentException("Insufficient balance!");
        }
    }
}

