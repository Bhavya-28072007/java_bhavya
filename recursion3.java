//PRINITNG FACTORIAL OF A NUMBER USING RECURSION
public class recursion3 {
    public static void main(String[] args) {
        System.out.println(Print(3));

    }
    static int Print(int input){
        if(input==1){
            return 1;
        }
        return input*Print(input-1);
    }
}