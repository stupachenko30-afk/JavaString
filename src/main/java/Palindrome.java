public class Palindrome {


    public static boolean isPalindrome(String str){
        for (int i = 0, j = str.length()-1; i<j; i++, j-- ){
            char bi = str.charAt(i);
            char bj = str.charAt(j);
            if (bi != bj)
               return false;
        }
        return true;

    }
public static void main(String[] args){
    boolean res = isPalindrome("a roza upala na lapu azora");
    System.out.println(res);



   // System.out.println("a roza upala na lapy azora");

}
   // int count =  ("a roza upala na lapy azora");

}
