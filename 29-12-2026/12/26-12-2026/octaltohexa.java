class octaltohexa { 
    public static void main(String[] args) {
        int num = 27;
        String binary = "";
        String hexa = "";
        while (num > 0) {
            int dig = num % 10;
            String temp = "";
            while (dig > 0) {
                temp = (dig % 2) + temp;
                dig = dig / 2;
            }
            while (temp.length() < 3) {
                temp = "0" + temp;
            }
            binary = temp + binary;
            num = num / 10;
        }
        System.out.println("Binary: " + binary);
        while (binary.length() % 4 != 0) {
            binary = "0" + binary;
        }
        for (int i = 0; i < binary.length(); i += 4) {
            int value = 0;
            for (int j = i; j < i + 4; j++) {
                value = value * 2 + (binary.charAt(j) - '0');
            }       
            if (value <= 9) {
                hexa = hexa + value;
            } else {
                hexa = hexa + (char)(value + 55);
            }
        }
        System.out.println("Hexadecimal: " + hexa);
    }
}
