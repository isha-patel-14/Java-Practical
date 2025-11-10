class FactorsSum {
    public static void main(String[] args) {
        int num = 12; // predefined number
        int sum = 0;

        System.out.print("Factors of " + num + ": ");
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                System.out.print(i + " ");
                sum += i;
            }
        }

        System.out.println("\nSum of factors = " + sum);
    }
}
