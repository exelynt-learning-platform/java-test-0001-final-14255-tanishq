public class Pattern {
    public static void main(String[] args) {

        int n = 5;

        // Upper half
        for (int i = 1; i <= n; i++) {

            // leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            System.out.print("*");

            if (i > 1) {
                // inner spaces
                for (int j = 1; j <= 2 * i - 3; j++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }

            System.out.println();
        }

        // Lower half
        for (int i = n - 1; i >= 1; i--) {

            // leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            System.out.print("*");

            if (i > 1) {
                // inner spaces
                for (int j = 1; j <= 2 * i - 3; j++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
