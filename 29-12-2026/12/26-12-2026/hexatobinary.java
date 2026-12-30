class hexatobinary {
    public static void main(String[] args) {
        String num = "2F";
        String res = "";
        for (int i = 0; i < num.length(); i++) {
            char dig = num.charAt(i);
            int n = 0;
            if (dig >= '0' && dig <= '9') {
                n = dig - '0';
            }
            else {
                n = dig - 'A' + 10;
            }
            String bin = "";
            while (n > 0) {
                int rem = n % 2;
                bin = rem + bin;
                n = n / 2;
            }
            while (bin.length() < 4) {
                bin = "0" + bin;
            }
            res = res + bin;
        }
        System.out.println(res);
    }
}
