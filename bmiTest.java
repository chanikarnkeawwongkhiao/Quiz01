import org.junit.Test;

public class bmiTest {
    public static void main(String[] args) {
        double weight = 20.0 - 300.0;
        double height = 100.0 - 250.0;
        double bmi = weight / (height * height);
        System.out.println("BMI: " + bmi);
    }
    @Test
    public void testBMITC01() {
        double weight = 0;
        double height = 0;
        double bmi = weight / (height * height);
        System.out.println("IllegalArgumentException: Height and weight must be greater than 0");
        // Add assertions here
    }
}
