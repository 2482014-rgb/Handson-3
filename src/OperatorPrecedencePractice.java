public class OperatorPrecedencePractice {
    public static void main(String[] args) {

        System.out.println("=== PRECEDENCE OPERATOR ARITMATIKA ===");
        int a = 10, b = 5, c = 2;

        int result1 = a + b * c;
        System.out.println("a + b * c = " + result1 + " (prediksi: 20)");

        int result2 = (a + b) * c;
        System.out.println("(a + b) * c = " + result2 + " (prediksi: 30)");

        int result3 = a * b + c / 2;
        System.out.println("a * b + c / 2 = " + result3 + " (a*b=50; c/2=1 -> total 51)");

        int result4 = a / b + c * 2;
        System.out.println("a / b + c * 2 = " + result4 + " (a/b=2; c*2=4 -> total 6)");


        System.out.println("\n=== PRECEDENCE PERBANDINGAN DAN ARITMATIKA ===");
        int x = 15, y = 10, z = 20;

        boolean eval1 = x + y > z - 5;
        System.out.println("x + y > z - 5 -> " + eval1 + " (25 > 15)");

        boolean eval2 = x > y + z / 4;
        System.out.println("x > y + z / 4 -> " + eval2 + " (z/4=5; y+5=15; 15 > 15? false)");

        boolean eval3 = (x + y) > (z - 5) && x < z;
        System.out.println("(x + y) > (z - 5) && x < z -> " + eval3);

        boolean eval4 = x * 2 + y > z && y < x + 5;
        System.out.println("x * 2 + y > z && y < x + 5 -> " + eval4 + " (40 > 20 && 10 < 20)");

        System.out.println("\n=== PRECEDENCE OPERATOR LOGIKA ===");
        boolean p = true, q = false, r = true;

        boolean logic1 = p && q || r;
        System.out.println("p && q || r = " + logic1 + "  ( (p && q) || r => false || true => true )");

        boolean logic2 = p || q && r;
        System.out.println("p || q && r = " + logic2 + "  ( p || (q && r) => true || false => true )");

        boolean logic3 = !p && q || r;
        System.out.println("!p && q || r = " + logic3 + " ( !(p) && q || r => false || true => true )");

        boolean logic4 = p && (q || r);
        System.out.println("p && (q || r) = " + logic4 + " ( berbeda grouping tapi hasil = true )");

        System.out.println("\n=== TIPE OPERATOR CAMPURAN ===");
        int num1 = 25, num2 = 15, num3 = 30;

        boolean mix1 = num1 > num2 + 5 && num3 / 2 < num1;
        System.out.println("num1 > num2 + 5 && num3 / 2 < num1 -> " + mix1);

        boolean mix2 = num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10;
        System.out.println("num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10 -> " + mix2);
        System.out.println("  (evaluasi: left=true ; right=(5<10 && 15>10)=true ; true || true = true)");

        boolean mix3 = (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10;
        System.out.println("(num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10 -> " + mix3);

        System.out.println("\n=== UNARY OPERATORS DAN PRECEDENCE ===");
        int value = 8;

        value = 8;
        int preMul = ++value * 2;
        System.out.println("++value * 2 -> " + preMul + " (value setelah ++value = " + value + ")");

        value = 8;
        int postMul = value++ * 2;
        System.out.println("value++ * 2 -> " + postMul + " (value setelah expression = " + value + ")");

        value = 8;
        int twoPre = 2 * ++value;
        System.out.println("2 * ++value -> " + twoPre + " (value setelah ++value = " + value + ")");

        value = 8;
        int unaryNeg = -value + 10;
        System.out.println("-value + 10 -> " + unaryNeg);

        System.out.println("\n=== PRECEDENCE OPERATOR ASSIGNMENT ===");
        int aa = 5, bb = 10;

        aa = 5;
        aa += bb * 2;
        System.out.println("aa += bb * 2 -> aa = " + aa + " (aritmatika sebelum assignment)");

        aa = 5;
        aa *= bb + 3;
        System.out.println("aa *= bb + 3 -> aa = " + aa + " (aritmatika sebelum assignment)");

        aa = bb > 5 ? bb * 2 : bb / 2;
        System.out.println("aa = bb > 5 ? bb * 2 : bb / 2 -> aa = " + aa);
        System.out.println("\n=== TANDA KURUNG DAN OVERRIDE PRECEDENCE ===");
        int a2 = 8, b2 = 4, c2 = 2, d2 = 6;

        int exprA = a2 + b2 * c2 - d2;
        System.out.println("a + b * c - d = " + exprA + " (b*c=8; a+8=16; 16-6=10)");

        int exprB = (a2 + b2) * (c2 - d2);
        System.out.println("(a + b) * (c - d) = " + exprB);

        boolean logicA = a2 > b2 && c2 < d2 || a2 == b2;
        System.out.println("a > b && c < d || a == b -> " + logicA);

        boolean logicB = a2 > b2 && (c2 < d2 || a2 == b2);
        System.out.println("a > b && (c < d || a == b) -> " + logicB);

        boolean nested = ((a2 + b2) * c2) / (d2 - 2) > (a2 - b2);
        System.out.println("((a + b) * c) / (d - 2) > (a - b) -> " + nested + " (6 > 4)");
    }
}


