import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        StringBuilder str = new StringBuilder();
        //
        System.out.println("Enter the Digit ");
        int gyv = input.nextInt();
        int reve = 0;
        int reve_changed= reve ;
        while (gyv !=0 && reve_changed >=0)
        {
            reve_changed=gyv % 10;
                        gyv=gyv/10;
            System.out.print(reve_changed);
        }

        System.out.println();




        // large and small number if you want exit -55
        System.out.println("Enter the number");
        int large_user= input.nextInt();
        int updtated_min = large_user; //53
        int updated_max= large_user; // 53


        while( true ){
            System.out.println("Enter the number");
            large_user=input.nextInt();
            if(large_user == -55){
                // 60
                break;
            }
            if(large_user >= updated_max ) {
                 updated_max= large_user;
            }
            else if(large_user < updtated_min){
                updtated_min=large_user;
            }


        }
        System.out.println("the large number : "+updated_max);
        System.out.println("the minmum number : "+updtated_min);

        input.nextLine();
        System.out.println("Detrmine by the user a in java bootcamps ");
        String jvjv = input.nextLine();
        int count =0;
        int updated_cou=count;
        for (int i=0; i < jvjv.length(); i++){
            if(jvjv.charAt(i) =='a'){
                updated_cou++;
            }
        }
        System.out.println("Number of a : "+updated_cou);











        System.out.println("check number");
        int test = input.nextInt();
        if (test>0){
            System.out.println("number is positive");
        }
        else if(test< 0 ){
            System.out.println("number is Negitive");
        }
        else{
            System.out.println("number is Zero");
        }

/*
Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of


two numbers , takes two numbers as input   // 23:59:59
 */
        System.out.println("enter Seconds ");
        double seconds = input.nextInt();
        double second,hours,min;
        double result_min  = seconds/60;
        double seconds_saver=result_min;//117.64829

                        //117.367647    117

        hours=result_min/60;   // 117/60
        double minute_saver = hours;   //1.9969696
        minute_saver =((minute_saver-(int)hours)*60);    //1.593495495 - 1



        seconds_saver = (seconds_saver-((int)result_min))*60;
        System.out.println(((int) hours)+":"+((int) minute_saver)+":"+((int) seconds_saver));






        System.out.println("input first intg");
        int compare_1 = input.nextInt();
        System.out.println("input second intg");
        int compare_2 = input.nextInt();

        if(compare_1==compare_2) {// 25 == 39
            System.out.println(compare_1 + " = " + compare_2);
            System.out.println(compare_1 +" <= "+compare_2);
            System.out.println(compare_1 +" >= "+compare_2);
        }else
        {
         System.out.println(compare_1 +" != "+ compare_2);
        if(compare_1<compare_2){
            System.out.println(compare_1 +" < "+compare_2);
            System.out.println(compare_1 +" <= "+compare_2);
        }else {
            System.out.println(compare_1 +" > "+compare_2);
            System.out.println(compare_1 +" >= "+compare_2);
        }

        }




        System.out.println("enter count of number");
        int count_sets_of = input.nextInt();
        double result_o4= 0;
        for (int i = 0; i < count_sets_of; i++) { // print 5 print 6
            System.out.println("Enter an integeer");
            int num_in = input.nextInt();
            result_o4=result_o4+num_in;
        }
        System.out.println(" The avarge is: "+result_o4 / count_sets_of);




        System.out.println("Enter the first number ");
        int num1 = input.nextInt();

        // 5*25
        System.out.println("Enter the first second ");

        int num2 = input.nextInt();
        // 25
        int additon = num1 + num2;
        int sub = num1 - num2;
        int multy = num1 * num2;
        int div = num1 / num2;
        int mod = num1 % num2;

        System.out.println(num1 + "" + " + " + num2 + " = " + additon);
        System.out.println(num1 + " - " + num2 + " = " + sub);
        System.out.println(num1 + " * " + num2 + "  = " + multy);
        System.out.println(num1 + " / " + num2 + "  = " + div);
        System.out.println(num1 + " mod " + num2 + " = " + mod);



        /*
        2. Write a Java program that takes a number as input and prints its multiplication table up to
        10.
        Test Data:
         */
        System.out.print("takes a number as input");
        int num2_1 = input.nextInt();
        for (int i = 1; i <= num2_1; i++) {
            System.out.println(num2_1 +"*"+ i+" = "+num2_1 * i);
        }


        /*
        3. Write a Java program to print the area and perimeter of a circle.

         */
        System.out.println(" Write a Java program to print the area and perimeter of a rectangle ");   // Area is 5.6 * 8.5 = 47.60
        System.out.println(" Enter Radius");
        double radius = input.nextDouble();
        double area = 3.14 * (radius*radius);
        double parme = 2*3.14*radius;


        System.out.println(" parmeter is " + parme);
        System.out.println(" area is =  " + area);
         //5

// not solved
        //. Write a Java program that accepts three integers as input, adds the first two integers
        //together, and then determines whether the sum is equal to the third integer.

        System.out.println("accepts three integers as input");
        System.out.print("Input the first number");
        int inp5_1 = input.nextInt();
        System.out.print("Input the second  number ");
        int inp5_2 = input.nextInt();
        System.out.print("Input the third number ");
        int inp5_3 = input.nextInt();
        boolean flag = true;
        if (inp5_1 + inp5_2 == inp5_3) {
            System.out.println("The result is : " + flag);

        } else {
            System.out.println("The result is : " + !flag);
        }


// Write a Java program to reverse a word
        input.nextLine();
        System.out.print("Input a word: ");
        String before_reversed = input.nextLine();
        str.append(before_reversed);
        System.out.println("Input a word:  " + before_reversed);
        System.out.println(" Reverse word " + str.reverse());


        // - Java program to check whether the given number is even or odd
        System.out.println("Java program to check whether the given number is even or odd ");
        int num_7_1 = input.nextInt();
        if (num_7_1 % 2 == 0) {
            System.out.println("The number is Even ");
        } else {
            System.out.println("The number is odd ");
        }


        // - Java program to convert the temperature in Centigrade to Fahrenheit
        //4
        //Enter temperature in Centigrade:
        System.out.println("Enter temperature in Centigrade");
        double degree = input.nextInt();
        double feh = degree * 1.8 + 32;
        System.out.println("Temperature in Fahrenheit is: " + feh);


        //9.Write a Java program that takes a string and a number from the user,then prints the
        //character in the given index
        // System.out.println("takes a string");
        //  String str_9 = input.nextLine();
        // System.out.println("takes a number");
        // int num_9_1 = input.nextInt();
/*   Not solved
        for (int i = 1; i <= num_9_1; i++) { //1
            for (int j=1; j<=num_9_1; j++)
            {
                if(j==num_9_1){
                    System.out.println(str_9);
                    break;
                }

            }
        }*/


        /*
        Write a Java program to print the area and perimeter of a rectangle.
         */



        /*
            Write a Java program to compare two numbers.   Not solved
         */
        /*
        System.out.println("Write a Java program to compare two numbers");
        System.out.println("Input first integer:");  // 25
        int num_11_1 = input.nextInt();
        System.out.println("Input second integer:"); // 39
        int num_11_2 = input.nextInt();   //
        boolean flag1 = true;
        for(int i=1; i<=3; i++){
            if(num_11_1!= num_11_2 ){
                System.out.println(flag1);
            }
            else if (num_11_1 < num_11_2){
                System.out.println(flag1);
            }

            else if (num_11_1 <= num_11_2){
                System.out.println(flag1);
            }


        }*/

/*
2. Write a Java program to convert seconds to hours, minutes and seconds.
Sample Output:
Input seconds: 86399    // total in a day 86400
23:59:59
 */
        /*System.out.println("Input seconds:");
        int inp_12_1 = input.nextInt() ;  ///// Input seconds: 86399

                    // 86399  Not solved
        for (int i =1; i >=2; i++ ){
            for(int j =242460; j<=0; j++ ){
                System.out.println();
            }

        }

         */

        /*. Write a Java program that accepts four integers from the user and prints equal if all
            four are equal, and not equal otherwise.
*/
        System.out.println("write Java program that accepts four integers from the user");
        System.out.println("Input first number: ");
        int promp1 = input.nextInt();
        System.out.println("Input second number: ");
        int promp2 = input.nextInt();
        System.out.println("Input thired number: ");
        int promp3 = input.nextInt();
        System.out.println("Input forth number: ");
        int promp4 = input.nextInt();
        if(promp1 == promp2 && promp2==promp3 && promp3 == promp4){
            System .out.println("Numbers are  equal! ");
        }
        else{
            System .out.println("Numbers are not equal! ");
        }


        /*
        Write a Java program that reads an integer and check whether it is negative, zero, or
        positive.
         */
        // 3 cases pos neg zeros
        int checker_neg = -1;
        int count_pos=0;
        int count_neg =0;
        int count_of_zeros =0;

        System.out.println("Enter 10  number");
        int checker_ussr = input.nextInt();
        for (int i=1; i <= 10; i++){
            checker_ussr= input.nextInt();
            if(checker_ussr == checker_neg){
                System.out.println(checker_ussr);
                break;
            }
            else if(checker_ussr == 0 ){
                System.out.println(checker_ussr);
                count_of_zeros++;
            }
            else if(checker_ussr > 0 ){
                System.out.println(checker_ussr);
                count_pos++;
            }
            else if(checker_ussr < 0 ){
                System.out.println(checker_ussr);
                count_neg++;

            }

        }
        System.out.println(count_pos+" positives");
        System.out.println(count_of_zeros+" zero ");
        System.out.println(count_neg+" negatives");


        // Using char At
        System.out.println("Enter a string");
        String userString = input.next();
        System.out.println("enter a num");
        int userInt = input.nextInt();
        System.out.println(userString.charAt(userInt));

    }
    //    Write a program to enter the numbers till the user wants and at the end the
    //      program should display the largest and smallest numbers entered.
}



