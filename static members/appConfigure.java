class config{
    static String appName;
    static double  versionNo;
    static int userSession;
    static{
        appName="Youtube";
        versionNo=2.0;
        userSession=50;
    }
    void display(){
        System.out.println("App Name :"+appName);
        System.out.println("version No :"+versionNo);
        System.out.println("User Session :"+userSession);
    }
    boolean isSupported(double versionNo){
        return (this.versionNo==versionNo);
    }
}

public class appConfigure {
    public static void main(String[] args) {
   config c1=new config();
    c1.display();   
    System.out.println(c1.isSupported(1.0));   
    }

   
}
