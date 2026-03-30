public class Main {
    public boolean Palindrone(int n){
        if (n < 0) return false;
        int reversed = 0;
        int original = n;
        while (n != 0){
            int digit = n % 10;
            if (reversed > Integer.MAX_VALUE / 10) {
                return false;
            }
            reversed = reversed * 10 + digit;
            n = n / 10;
        }
        return reversed == original;
    }
    public static void main(String[] arg) {
        Main Pal= new Main();
        System.out.println(Pal.Palindrone(12345));
        System.out.println(Pal.Palindrone(-12345));
        System.out.println(Pal.Palindrone(812345));
        System.out.println(Pal.Palindrone(132345));
        System.out.println(Pal.Palindrone(1233345));
        System.out.println(Pal.Palindrone(131));
    }
}
