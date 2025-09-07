public class LabraV1 {
    // Tehtävä - 1 Tarkista luvun parillisuus ja palauta boolean. Ohje: Tee metodi boolean isEven(int n), joka palauttaa true jos n%2==0, muuten false.
    // Vihje: n % 2 == 0
    static boolean isEven(int n) {
        if (n % 2 == 0) return true;
        else return false;
    }

    // Tehtävä 2 - Palauta luvun merkki merkkijonona. Ohje: Tee metodi String sign(int n), joka palauttaa "positiivinen", "negatiivinen" tai "nolla".
    static String sign(int n) {
        if (n == 0) return "nolla";
        else if (n > 0 ) return "positiivinen";
        else return "negatiivinen";
    }

    // Tehtävä 3 - Tavoite: Yhdistä merkin kuvaus ja parillisuus. Tee String describe(int n) → "positiivinen/negatiivinen" + "parillinen/pariton" tai "nolla".
    static String describe(int n) {
        if (n == 0) return "nolla";
        else if (n > 0 && n % 2 == 0) return "positiivnen parillinen";
        else if (n < 0 && n % 2 == 0) return "negatiivinen parillinen";
        else if (n > 0 && n % 2 != 0) return "positiivnen pariton";
        else return "negatiivinen pariton";
    }


    // Tehtävä 4 -  Kahden luvun järjestys. Muodosta nouseva esitys kahdesta luvusta.Tee String order2(int a, int b) → "pienempi,suurempi". Voi käyttää Math.min/Math.max.
    static String order2(int a,int b) {
        // Math.min and Math.max are built in functions in Java.
        // Math.min returns the smaller of two values
        // Math.max returns the larger of two values

        int smaller = Math.min(a, b);
        int larger = Math.max(a, b);
        return smaller + "," + larger;
    }

    // Tehtävä 5 - Kolmen luvun järjestys (ilman Arrays.sort). Löydä min, max, mid. Tee String order3(int a,int b,int c) → "a,b,c" nousevasti. Vinkki: mid = (a+b+c)-min-max.
    static String order3(int a,int b,int c) {
        // Example: a = 5, b = 7 and c = 3 --> Math.min(b,c) = 3
        // int min = Math.min(5, 3) --> int min = 3 
        int min = Math.min(a, Math.min(b,c));
        int max = Math.max(a, Math.max(b,c));
        int mid = (a + b + c) - min - max;
        return min + "," + mid + "," + max;
    }

    // Tehtävä 6 - Kertotaulun rivi. Muotoile rivi täsmälleen testin vaatimalla tavalla. Tee String line(int n,int i) → "n x i = tulos\n".
    static String line(int n,int i){
        return n + " x " + i + " = " + (n * i) + "\n"; // Return the formatted string directly
    }

    // Tehtävä 7 -  Kertotaulu 1..10 - Rakenna 10 riviä StringBuilderilla. Tee String table10(int n), joka kutsuu line(n,i) silmukassa 1..10.
        // StringBuilder is a java class used to build strings efficiently, with it we append to the same object without creating new strings every time
            // You have a blank page (new StringBuilder()).
            // Each time you append, you write on the same page --> append is a method of StringBuilder that adds text to it
            // You never throw away the previous content.
            // At the end, you can turn the notebook into a String using toString().
    static String table10(int n){
        StringBuilder sb = new StringBuilder(); // Empty string 
        for (int i = 1; i <= 10; i++) {
            sb.append(line(n, i)); // Kutsu line(n,i)
        }
        return sb.toString();
    }

    // Tehtävä 8 - Salasanan tarkistus (yksi syöte). Harjoittele merkkijonon vertailua. Tee boolean check(String s) → true jos s on täsmälleen "java123".
    // Käytä "java123".equals(s) — älä käytä == .
    // In Java a String is an object, and == checks if two references point to the same object, not if their contents are the same.
    // The equals() method compares the actual content of the strings. 
    // "==" is about memory addresses, while equals() is about values.
    static boolean check(String s){
        if ("java123".equals(s)) return true;
        else return false;
    }

    // Tehtävä 9 - Salasanayritykset (kolme yritystä). Yhdistä taulukko + silmukka + ehto. Tee String login(String[] tries) joka tarkistaa enintään kolme ensimmäistä yritystä.
    // Muista: int m = Math.min(3, tries.length); vertaa: "java123".equals(tries[i])
    static String login(String[] tries){
        // Math.min(a, b) returns the smaller of two values
        // tries.length is the number of attempts the user made 
        int m = Math.min(3, tries.length); // Math.min(3, tries.length) returns the smaller of the two values: 3 or the length of the tries array
        // this line makes sure that the foor loop never looks at more tries than exist in the array 
        // without it, if tries.length = 2, and loop goes to 3, it will crash with ArrayIndexOutOfBoundsException
        for (int i = 0; i < m; i++) {
            if ("java123".equals(tries[i])) return "ok";
        }
        return "error";
    }

    // Tehtävä 10 - Taulukon tilastot. Iteroi läpi ja käsittele reunatapaukset. Tee double average(int[] a) ja int max(int[] a). Tyhjä: 0.0 ja Integer.MIN_VALUE.
    static double average(int[] a){ // Calculate the average of numbers in the array --> Add up all the numbers and divide by the length of the array
        if (a.length == 0) return 0.0; // If the array is empty, return 0.0

        int sum = 0;
        for (int i = 0; i < a.length; i++) {
        sum += a[i]; // Sum all the numbers in the array
        }
        return (double) sum / a.length; // Return the average
    }
    static int max(int[] a){ // Find the largest number in the array 
        if (a.length == 0) return Integer.MIN_VALUE; // empty case

        int biggest = a[0]; // Assume the first number is the biggest
        for (int i =1; i < a.length; i++){
            if (a[i] > biggest) biggest = a[i]; // If we find a bigger number, update biggest
        }
        return biggest; // Return the biggest number found
    }

    // Main method to test the functions
    public static void main(String[] args) {
    System.out.println("Test isEven");
    System.out.println(isEven(4)); // true
    System.out.println(isEven(5)); // false
    
    System.out.println("\nTest sign");
    System.out.println(sign(4)); // "positiivinen"
    System.out.println(sign(-5)); // "negatiivinen"
    System.out.println(sign(0)); // "nolla"

    System.out.println("\nTest describe");
    System.out.println(describe(4)); // "positiivinen parillinen"
    System.out.println(describe(-4)); // "negatiivinen parillinen"
    System.out.println(describe(5)); // "positiivinen pariton"
    System.out.println(describe(-5)); // "negatiivinen pariton"
    System.out.println(describe(0)); // "nolla"

    System.out.println("\nTest order2");
    System.out.println(order2(1, 2)); // "1,2"
    System.out.println(order2(2, 1)); // "1,2"

    System.out.println("\nTest order3");
    System.out.println(order3(1, 2, 3)); // "1,2,3"
    System.out.println(order3(3, 2, 1)); // "1,2,3"
    System.out.println(order3(2, 3, 1)); // "1,2,3"

    System.out.println("\nTest line");
    System.out.println(line(3, 5)); // Tabla del 3 hasta 5

    System.out.println("\nTest table10");
    System.out.println(table10(3)); // Tabla del 3 hasta 10

    System.out.println("\nTest check");
    System.out.println(check("java123")); // true
    System.out.println(check("Java123")); // false
    System.out.println(check("java")); // false

    System.out.println("\nTest login");
    String[] tries1 = {"java", "java123", "123java"};
    System.out.println(login(tries1)); // "ok"
    String[] tries2 = {"java", "123java", "jav123"};
    System.out.println(login(tries2)); // "error"

    System.out.println("\nTest average");
    int[] arr1 = {1, 2, 3, 4, 5};
    System.out.println(average(arr1)); // 3.0
    int[] arr2 = {};
    System.out.println(average(arr2)); // 0.0
    int[] arr3 = {10, 20, 30};
    System.out.println(average(arr3)); // 20.0
    System.out.println("\nTest max");
    System.out.println(max(arr1)); // 5 
    System.out.println(max(arr2)); // Integer.MIN_VALUE
    System.out.println(max(arr3)); // 30
    
    }
}




