class decimaltohex {
    public static void main(String[] args) {
       int num=14;
       String res="";
       while(num>0){
            int dig=num%16;
            char n='0';
            if(dig<=9){
                n=(char)dig;
            }
            else{
                switch(dig){
                    case 10:
                        n='A';
                        break;
                    case 11:
                        n='B';
                        break;
                    case 12:
                        n='C';
                        break;
                    case 13:
                        n='D';
                        break;
                    case 14:
                        n='E';
                        break;
                    case 15:
                        n='F';
                        break;

                }
            }
            res=n+res;
            num=num/16;
       }   
       System.out.println(res);
    }        
}
