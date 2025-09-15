public class P1 {
    public static void main(String[] args) {
        int temp;
        int max=0;
        for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){
                if(i+j<=4){
                    temp = 3*i + 2*j;
                    System.out.println("----------------------------------------");
                    System.out.println("X1 : "+i);
                    System.out.println("X2 : "+j);
                    System.out.println("temp : "+temp);

                    System.out.println("----------------------------------------");
                    System.out.println("");
                    System.out.println("");
                    System.out.println("");
                    System.out.println("");

                    if(temp > max){
                        max = temp;
                    }
                }
              
            }
        }
        System.out.println("----------------------------------------");
        System.out.println("max : "+max);
        System.out.println("----------------------------------------");
    }
}
