public class MainStringTasks {

    public static void main(String[] args) {
        printSentenceReverse("Hello course QA");


    }

    public static void printSentenceReverse(String s) {
        String[] ar = s.split(" ");
        for (int i = ar.length - 1; i >= 0; i--) {
            System.out.print(ar[i] + " ");
        }
        System.out.println();
    }
   /*
    s-> "Hello course QA"
    output
    "QA course Hello"
    */

    }
/*1
public static void printSentenceReverse1(String sentence)
sentence -> "Hello course QA 84"
84
QA
course
Hello

2
public static void printSentenceReverse2(String sentence)
sentence -> "Hello course QA 84"
48
AQ
esruoc
olleH


3
public static boolean isPalindrome(String str)
str -> "Level"


4
public static boolean isPalindrome(String str)
str -> "Name now one man"

 */