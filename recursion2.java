//PRINITNG N TO 1 NATURAL NUMBERS USING RECURSION
public class recursion2 {
    public static void main(String[] args) {
        Print(10);

    }
    static void Print(int input){
        if(input==1){
            System.out.println(1+" ");
            return;
        }
        System.out.println(input+" ");
        Print(input-1);
    }
}