
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Lab2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Q1: Write a program to find all of the longest word in a give dictionary.
        String[] words = {"cat", "dog", "red", "is", "am"};

        int maxLength = 0;
        for (String word : words) {
            if (maxLength < word.length()) {
                maxLength = word.length();
            }
        }

        System.out.print("The longest words are: ");
        boolean comma = false;
        for (String word : words){
            if (word.length() == maxLength){
                if (comma){
                    System.out.print(", ");
                }
                System.out.print(word);
                comma = true;
            }
        }


        //Q2: Write a program that displays the number of occurrences of an element in the array.
        int[] numbers = {1,1,1,3,3,5};

        System.out.print("Enter a number to check how many occurs in the array (Enter 1234 to exit): ");
        int num = sc.nextInt();
        int count = 0;

        while(num != 1234){
            for (int n : numbers){
                if (n == num){
                    count++;
                }
            }
            if (count > 1) {
                System.out.println(num + " occurs " + count + " times.");
            }else {
                System.out.println(num + " occurs " + count + " time.");
            }
            count = 0;
            System.out.print("Enter another if u want check again (Enter 1234 to exit): ");
            num = sc.nextInt();
        }


        //Q3: 3. Write a program to find the k largest elements in a given array.
        // Elements in the array can be in any order.

        int[] numbers = {1,4,17,7,25,3,100};
        System.out.print("Enter how many largest number u want to find it ( 0 to exit ): ");
        int k = sc.nextInt();

        while (k != 0) {
            while (k > numbers.length || k < 0) {
                System.out.print("Sorry Enter a number between (1-" + numbers.length + ") 0 to exit: ");
                k = sc.nextInt();
            }


            int[] largestNum = new int[k];
            int lNumber = Integer.MIN_VALUE;

            //to set k numbers in list
            for (int i = 0; i < largestNum.length; i++) {

                //to find large number
                for (int num : numbers) {

                    //to deny repeat the large number
                    boolean found = false;
                    for (int n : largestNum) {
                        if (n == num) {
                            found = true;
                            break;
                        }
                    }
                    //to skip the exist number
                    if (found) {
                        continue;
                    }
                    //to check of the largest
                    if (num > lNumber) {
                        lNumber = num;
                    }
                }


                // set a large number on the list
                largestNum[i] = lNumber;
                //reset the variable to smallest integer
                lNumber = Integer.MIN_VALUE;
            }


            for (int n : largestNum) {
                System.out.println(n);
            }
           break;

        }


        //Q4
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(4);
        numbers.add(3);
        numbers.add(2);
        numbers.add(1);
        System.out.println("The original array: " + numbers);

        System.out.print("The reversed array: " + reverse(numbers));


        //Q5: 5. Write a menu-driven Java program with the following options:
        //1. Accept elements of an array
        //2. Display elements of an array
        //3. Search the element within the array
        //4. Sort the array 5.
        // To stop, the size of the array should be entered by the user

        System.out.println("Pls Enter a number to create an array: ");
        int sizeArray = sc.nextInt();
        int[] numbers = new int[sizeArray];
        int choice;
        int serachNum;
        do {
            System.out.println("\nEnter the action u want:\n1. Accept elements\n" +
                    "2. Display elements\n" +
                    "3. Search element\n" +
                    "4. Sort array\n" +
                    "5. Exit");
             choice = sc.nextInt();
             switch (choice){
                 case 1:
                     //method accept element
                     numbers = acceptElements(sizeArray);
                     break;
                 case 2:
                     System.out.print("The display of array: ");
                     displayElements(numbers);
                     break;
                     case 3:
                         System.out.print("Enter the number to search about it: ");
                         serachNum = sc.nextInt();
                         if (searchElement(numbers, serachNum)){
                             System.out.println("The number exists");
                         }else {
                             System.out.println("The number was not found");
                         }
                     break;
                 case 4:
                     sortArray(numbers);
                     System.out.println("The sorted array:");
                     displayElements(numbers);
                     break;
                 case 5:
                     break;

                 default:
                     System.out.println("Invalid choice, try again.");

             }
        }while (choice != 5);




        // Q6: Create a method that generates a random number within a given range.
// Allow the user to specify the range and call the method to display random numbers.
// Hint: Use Random class.

        System.out.print("Enter the minimum value: ");
        int min = sc.nextInt();
        System.out.print("Enter the maximum value: ");
        int max = sc.nextInt();

        while (min > max){
            System.out.print("The max number must be larger than " + min + " try again: ");
            max = sc.nextInt();
        }

        System.out.print("Enter the number of random numbers to generate: ");
        int nGenerate = sc.nextInt();

        while (nGenerate < 0){
            System.out.print("Enter a number larger than 0: ");
            nGenerate = sc.nextInt();
        }

        System.out.print("Random numbers within specified range: ");
        generateRandomNumbers(min, max, nGenerate);




        // Q7: Write a program that checks the strength of a password.
// Create methods that evaluate a password based on length,
// inclusion of special characters, and uppercase/lowercase letters.
        System.out.print("Enter a password: ");
        String password = sc.nextLine();
        int totalScore = checkLength(password) + checkSpecialCharacters(password) + checkUpperCaseLowerCase(password);
        if (totalScore >= 8){
            System.out.println("Password is strong.");
        } else if (totalScore >= 5) {
            System.out.println("Password is moderately strong.");
        }else {
            System.out.println("Password is weak.");
        }


        //Q8
        System.out.print("Enter the number of fibonacci terms to generate: ");
        int num = sc.nextInt();
        while(num <= 0){
            System.out.print("Enter a number above of 0: ");
            num = sc.nextInt();
        }
        fibonacci(num);

    }


    public static void fibonacci(int num){
        int lastN = 0;
        int presentN = 1;
        int temp = 0;
        System.out.println("Fibonacci sequence with " + num + " terms:");
        System.out.print(lastN + " ");
        for (int i = 1; i < num; i++){
            temp = presentN;
            presentN = presentN + lastN;
            lastN = temp;
            System.out.print(lastN + " ");
        }
    }



    public static int checkLength(String password){
        int length = password.length();
        int score;
        if (length >= 0 && length <=5){
            score = 0;
        } else if (length >= 6 && length <=7) {
            score = 2;
        }else {
            score = 3;
        }
        return score;
    }

    public static int checkSpecialCharacters(String password){
        int score = 0;
        for (int i = 0; i < password.length(); i++) {
            if (!Character.isLetterOrDigit(password.charAt(i))) {
                score = 2;
                break;
            }
        }
        return score;
    }

    public static int checkUpperCaseLowerCase(String password){
        int score = 0;
        boolean hasUpperCase = false;
        boolean hasLowerCase = false;
        for (int i = 0; i < password.length(); i++) {
            if (Character.isUpperCase(password.charAt(i))){
               hasUpperCase = true;
            } else if (Character.isLowerCase(password.charAt(i))) {
                hasLowerCase = true;
            }
            if (hasLowerCase && hasUpperCase){
                score = 3;
                break;
            }
        }
        return score;
    }
    public static void generateRandomNumbers(int min, int max, int nGenerate){
        Random r = new Random();
        for (int i = 0; i < nGenerate; i++){
           int number = r.nextInt(max - min + 1) + min;
            System.out.print(number + " ");
        }

    }

        public static ArrayList<Integer> reverse (ArrayList < Integer > numbers) {
            ArrayList<Integer> copyArr = new ArrayList<>(numbers);
            int sizeArr = numbers.size();

            for (int i = 0; i < sizeArr; i++) {
                numbers.add(0, copyArr.get(i));
            }
            for (int j = numbers.size() - 1; j >= sizeArr; j--) {
                numbers.remove(j);
            }
            return numbers;
        }

        public static int[] acceptElements(int size){
        Scanner sc = new Scanner(System.in);
        int[] array = new int[size];
        int num;
        for (int i = 0; i < array.length; i++){
            System.out.print("Enter element: ");
            num = sc.nextInt();
            array[i] = num;
        }
            System.out.println("Elements added.");
            return array;
        }

    public static void displayElements(int[] numbers){
        for (int n : numbers){
            System.out.print(n + " ");
        }
    }

    public static boolean searchElement(int[] numbers, int num){
        for (int n : numbers){
            if (num == n){
                return true;
            }
        }
        return false;
    }

        public static void sortArray(int[] numbers) {
            for (int i = 0; i < numbers.length - 1; i++){
                    for (int j = 0; j < numbers.length - 1 - i; j++){
                        if (numbers[j] > numbers[j + 1] ){
                            int temp = numbers[j + 1];
                            numbers[j + 1] = numbers[j];
                            numbers[j] = temp;
                        }
                }
            }
        }



    }

