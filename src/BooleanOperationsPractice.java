public class BooleanOperationsPractice {
    public static void main(String[] args) {

        //OPERATOR BOOLEAN DASAR
        System.out.println("=== OPERATOR BOOLEAN DASAR ===");

        //Latihan 1: Operator AND
        boolean isLoggedIn = true;
        boolean hasPermission = false;

        boolean canAccessAdmin = isLoggedIn && hasPermission;
        System.out.println("Akses admin panel: " + canAccessAdmin);

        System.out.println("true && true = " + (true && true));
        System.out.println("true && false = " + (true && false));
        System.out.println("false && true = " + (false && true));
        System.out.println("false && false = " + (false && false));

        // Latihan 2: Operator OR
        boolean isWeekend = false;
        boolean isHoliday = true;

        boolean isDayOff = isWeekend || isHoliday;
        System.out.println("Apakah hari libur: " + isDayOff);

        System.out.println("true || true = " + (true || true));
        System.out.println("true || false = " + (true || false));
        System.out.println("false || true = " + (false || true));
        System.out.println("false || false = " + (false || false));

        // Latihan 3: Operator NOT
        boolean isRaining = true;
        boolean isSunny = !isRaining;
        System.out.println("isRaining = " + isRaining);
        System.out.println("isSunny = " + isSunny);

        System.out.println("!!isRaining = " + (!(!isRaining)));
        System.out.println("!(5 > 3) = " + (!(5 > 3))); // hasil false karena 5 > 3 adalah true

        //EKSPRESI BOOLEAN GABUNGAN
        System.out.println("\n=== EKSPRESI BOOLEAN GABUNGAN ===");

        boolean attendanceGood = true;
        boolean gradesHigh = false;
        boolean behaviorGood = true;

        boolean isOutstanding = attendanceGood && gradesHigh && behaviorGood;
        boolean isSatisfactory = attendanceGood && (gradesHigh || behaviorGood);
        boolean needsImprovement = !attendanceGood || !behaviorGood;

        System.out.println("Siswa outstanding: " + isOutstanding);
        System.out.println("Siswa memuaskan: " + isSatisfactory);
        System.out.println("Siswa perlu perbaikan: " + needsImprovement);

        //APLIKASI PRAKTIS
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        //Latihan 5: Sistem kontrol akses
        boolean hasKeyCard = true;
        boolean knowsPassword = false;
        boolean isAuthorizedTime = true;
        boolean isEmergency = false;

        boolean normalAccess = hasKeyCard && knowsPassword && isAuthorizedTime;
        boolean emergencyAccess = isEmergency || (hasKeyCard && isAuthorizedTime);
        boolean accessDenied = !(normalAccess || emergencyAccess);

        System.out.println("Akses normal: " + normalAccess);
        System.out.println("Akses darurat: " + emergencyAccess);
        System.out.println("Akses ditolak: " + accessDenied);

        // Latihan 6: Cuaca
        isRaining = false;
        boolean isSnowing = true;
        int temperature = -5;
        boolean isCloudy = true;

        boolean goodWeather = !isRaining && !isSnowing && (temperature > 0);
        boolean needUmbrella = isRaining || (isCloudy && temperature > 20);
        boolean dangerousRoad = isSnowing || (isRaining && temperature < 5);

        System.out.println("Cuaca bagus untuk outdoor: " + goodWeather);
        System.out.println("Butuh payung: " + needUmbrella);
        System.out.println("Jalan berbahaya: " + dangerousRoad);

        //EVALUASI SHORT-CIRCUIT
        System.out.println("\n=== EVALUASI SHORT-CIRCUIT ===");

        //Latihan 7: Short-circuit dengan AND dan OR
        int a = 5, b = 0;

        boolean safeAnd = (b != 0) && (a / b > 2);
        System.out.println("(b != 0) && (a / b > 2) = " + safeAnd);

        boolean safeOr = (b == 0) || (a / b > 2);
        System.out.println("(b == 0) || (a / b > 2) = " + safeOr);


        // Latihan 8: Short-circuit dengan variabel simulasi
        boolean expensiveCheck1 = false;
        boolean expensiveCheck2 = true;

        boolean resultAnd = expensiveCheck1 && expensiveCheck2;
        System.out.println("expensiveCheck1 && expensiveCheck2 = " + resultAnd);

        boolean resultOr = expensiveCheck2 || expensiveCheck1;
        System.out.println("expensiveCheck2 || expensiveCheck1 = " + resultOr);
    }
}
