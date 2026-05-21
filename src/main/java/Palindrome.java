public class Palindrome {


    public static boolean isPalindrome(String str){
        for (int i = 0, j = str.length()-1; i<j; i++, j-- ){

            if (str.charAt(i) == ' ' ) {
                i++;

            }
                if (str.charAt(j) == ' ' ){
                    j--;

            }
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
/*
              01234    str.lenth() = 5    -> индексы в Java начинается с 0, но не с 1, поэтому последний индекс б
                                              5-1= 4( j =4)
              level
         i =0=l       j=4=l
         i=1 =e       j=3=e
         i=2= v       j=2=v = ->
         i=3 =e       j=1=e
 */
