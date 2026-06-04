package src.com.java_bhavya;
public class stringPalindrome {
    public static void main(String[] args) {
        String name = "lol";
        int n = name.length();
        for(int i=0;i<=n/2;i++){
                char start = name.charAt(i);
                char end = name.charAt(n-1-i);
                if(start!=end){
                    System.out.println("string is not a palindrome");
                    return;
                }
                }
                System.out.println("string is a palindrome");
            }
        }

