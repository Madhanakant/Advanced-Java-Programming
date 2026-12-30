
class DecimalToHexadecimal {
    public static void main(String[] args) {
        int n = 254;
        String res = "";
        String hexval = "0123456789ABCDEF";
        while (n > 0) {
            int rem = n % 16;
            res = hexval.charAt(rem) + res;
            n = n / 16;
        }
        System.out.println("Hexadecimal: " + res);
    }
}
