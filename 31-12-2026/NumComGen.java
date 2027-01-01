public class NumComGen {
    public static void main(String[] args){
        int count=0;
        while (true) { 
            for(int i=1;i<=5;i++){
                for(int j=i;j<=5;j++){
                    if(i==j){
                        continue;
                    }
                    for(int k=1;k<=5;k++){
                        if(k==i || k==j){
                            continue;
                        }
                        System.out.println(i+""+j+""+k);
                        count++;
                        if(count>=5){
                            break;
                        }
                    }                          
                     if(count>=5){
                     break;
                    }
                }
                 if(count>=5){
                     break;
                    }
            }
             if(count>=5){
                     break;
                    }
        }
    }    
}
