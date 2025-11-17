import java.util.Scanner;

public class Task {
    private static final Scanner sc = new Scanner(System.in);



    public static void taskA() {
        String input = sc.nextLine();
        String result = input.replace('a', 'b');
        int operationsCount = input.length() - input.replace("a", "").length();

        System.out.println(result);
        System.out.println(operationsCount);
    }









    public static void taskB() {
        String input = sc.nextLine();

        int countA = input.length() - input.replace("a", "").length();
        int countBigA = input.length() - input.replace("A", "").length();
        int operationsCount = countA + countBigA;
        String result = input.replace('a', 'b').replace('A', 'B');

        System.out.println(result);
        System.out.println(result);
        System.out.println(operationsCount);
    }












    public static void taskC(){
        String firstWord = sc.nextLine();
        String result = "";
        int operations = 0;
        for (int i = 0; i < firstWord.length(); i++) {
            if (firstWord.charAt(i) == 'a') {
                result = result + 'b';
                operations = operations + 1;
            } else if (firstWord.charAt(i) == 'A') {
                result = result + 'B';
                operations = operations + 1;
            } else if (firstWord.charAt(i) == 'b') {
                result = result + 'a';
                operations = operations + 1;

            } else if (firstWord.charAt(i) == 'B') {
                result = result + 'A';
                operations = operations + 1;
            } else {
                result = result + firstWord.charAt(i);
            }
        }



        System.out.println(result);
        System.out.println(operations);
    }















    public static void taskD() {
        String s = sc.nextLine();
        System.out.println(s.split(" " )[0]);
    }






    public static void taskE() {
        String s = sc.nextLine().trim();
        System.out.println(s.split(" " )[s.length()]);


    }










    public static void taskF() {
        String[] words = sc.nextLine().trim().split(" ");




        if (words.length == 0 || (words.length == 1 && words[0].isEmpty())) {
            System.out.println("");
            System.out.println(0);
            return;
        }


        String longest = "";
        for (String w : words) {
            if (w.length() > longest.length()) {
                longest = w;
            }
        }

        System.out.println(longest);
        System.out.println(longest.length());
    }





    public static void taskG() {
        String s = sc.nextLine().trim();
        System.out.println(s.split(" ").length);
    }






    public static void taskH() {
        String s = sc.nextLine().toLowerCase();
        boolean isPalindrome = true;


        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }



        System.out.println(isPalindrome ? "y" : "n");
    }




















}
