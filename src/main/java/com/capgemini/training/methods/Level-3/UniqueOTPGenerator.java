import java.util.Arrays;

public class UniqueOTPGenerator {

    static int generateOTP() {
        return (int) (Math.random() * 900000) + 100000;
    }

    static boolean areUnique(int[] otps) {
        for (int i = 0; i < otps.length; i++) {
            for (int j = i + 1; j < otps.length; j++) {
                if (otps[i] == otps[j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] otps = new int[10];

        for (int i = 0; i < otps.length; i++) {
            int newOTP;

            do {
                newOTP = generateOTP();
            } while (containsOTP(otps, i, newOTP));

            otps[i] = newOTP;
        }

        System.out.println("Generated OTPs:");
        System.out.println(Arrays.toString(otps));
        System.out.println("All OTPs are unique: " + areUnique(otps));
    }

    static boolean containsOTP(int[] otps, int length, int value) {
        for (int i = 0; i < length; i++) {
            if (otps[i] == value) {
                return true;
            }
        }
        return false;
    }
}