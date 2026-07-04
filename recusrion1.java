
//PRINTING 1 TO N USING RECURSION

public class recusrion1 {
    public static void main(String[] args) {
        Print(10);


    }
    static void Print(int input){
        if(input==1){
            System.out.println("1");
            return;
        }
        Print(input-1);
        System.out.println(input);
    }
}