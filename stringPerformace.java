package src.com.java_bhavya;
public class stringPerformace {
    public static void main(String[] args) {
        String series =" ";
        for(int i=0;i<26;i++){
            char ch = (char)('a'+i);
            series = series + ch;
        }
        System.out.println(series);
        System.out.println("a"+'b');//output will be ---- ab (if one of the data type is a string then the output will also be string)
    }
}