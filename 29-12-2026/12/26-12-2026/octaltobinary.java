
class octaltobinary{
    public static void main(String[] args){
        int oct=22;
        String res="";
        while(oct>0){
            String sub="";
            int digit=oct%10;
            while(digit>0){
                sub=digit%2+sub;
                digit=digit/2;
            }
            while(sub.length()<3){
                sub="0"+sub;
            }
            res=sub+" "+res;
            oct=oct/10;
        }
        System.out.println(res);
    }
}