class Assignment1 {
    static int rfibonacci(int n) {
        if (n <= 1)
            return n; // Base case
        return rfibonacci(n - 1) + rfibonacci(n - 2); // Recursive call
    }
    static void nRfibonacci(int n) {
        int a = 0, b = 1, c;
        System.out.println("Fibonacci series using iteration:");
        for (int i = 0; i <= n; i++) {
            System.out.print(a + " ");
            c = a + b;
            a = b;
            b = c;
        }
         System.out.println(b + " ");
    }


    public static void main(String[] args) {
        int n = 10;
        System.out.println("Fibonacci series using recursion:");
        for (int i = 0; i <= n; i++) {
            System.out.println(rfibonacci(i) + " ");
        }

        nRfibonacci( n);
    }
}
