public class ExpressionPractice {
    public static void main(String[] args) {
        System.out.println("====== EXPRESSIONS ======");
        int a = 10;
        int b = 5;

        int sum = a + b;
        int product = a * b;
        boolean isAGreaterThanB = a > b;
        String greeting = "Hello" + " " + "World";
        double powResult = Math.pow(2, 3);

        System.out.println("sum (a + b) = " + sum);
        System.out.println("product (a * b) = " + product);
        System.out.println("is a > b? = " + isAGreaterThanB);
        System.out.println("greeting = " + greeting);
        System.out.println("Math.pow(2, 3) = " + powResult);

        System.out.println("\n=== STATEMENTS ===");
        int score;
        score = 85;

        if (score >= 60) {
            System.out.println("Score = " + score + " -> Pass");
        } else {
            System.out.println("Score = " + score + " -> Fail");
        }

        System.out.println("Loop 1 sampai 3:");
        for (int i = 1; i <= 3; i++) {
            System.out.println(i);
        }

        System.out.println("\n====== BLOCKS ======");
        int x = 15;

        if (x > 10) {
            String category = "High"; // hanya valid di dalam block ini
            System.out.println("x = " + x + ", category = " + category);
        }

        System.out.println("For-loop block (3 iterasi) dengan variable 'iteration' di dalam block:");
        for (int i = 1; i <= 3; i++) {
            int iteration = i; // variable lokal block
            System.out.println("Iteration number: " + iteration);
        }

        System.out.println("\n====== SCOPE DEMONSTRATION ======");
        int outerVariable = 100;
        System.out.println("outerVariable before block = " + outerVariable);

        {
            int innerVariable = 50; // hanya visible di dalam block ini
            System.out.println("Inside block -> outerVariable = " + outerVariable + ", innerVariable = " + innerVariable);

            outerVariable += 25;
            System.out.println("Inside block after modification -> outerVariable = " + outerVariable);
        }

        System.out.println("outerVariable after block = " + outerVariable);

        System.out.println("\nSelesai. Penjelasan singkat:");
        System.out.println("- Expression: menghasilkan nilai (contoh: a + b, Math.pow(...)).");
        System.out.println("- Statement: melakukan aksi (contoh: deklarasi, assignment, if, for, method call).");
        System.out.println("- Block: mengelompokkan statements dan menciptakan scope lokal untuk variabel.");
    }
}
