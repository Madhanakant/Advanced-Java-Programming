
class OnesComplement {
    public static void main(String[] args) {

        int num = -56;
        int result=~num;
        // int n = Math.abs(num);
        // String binary = "";

        // while (n > 0) {
        //     binary = (n % 2) + binary;
        //     n = n / 2;
        // }

        // while (binary.length() < 8) {
        //     binary = "0" + binary;
        // }

        // String ones = "";

        // for (int i = 0; i < binary.length(); i++) {
        //     if (binary.charAt(i) == '0') {
        //         ones += "1";
        //     } else {
        //         ones += "0";
        //     }
        // }

        // int result = 0;

        // for (int i = 1; i < ones.length(); i++) {
        //     result = result * 2 + (ones.charAt(i) - '0');
        // }

        // result = -(128 - result);

        System.out.println("1's Complement in decimal: " + result);
    }
}
