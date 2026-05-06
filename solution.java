package whileloop2;


public class solution {
    
    /* Q1.
    WAJP to print sum of all natural
    numbers from 1 to 100.
    1+2+3+4+.........+100

    Q2. WAJP to get sum of all natural numbers in
    a range.
    Start=120 end=180
    o/p: sum= 9150
    */

    public static int sumRange(int start, int end){
        int sum=0;
        while(start<=end){
            sum=sum+start;   
            start++;
        }
        return sum;
    }


    /** 
    Q3.WAJP to print sum of all even numbers from 1 to 100.
    2+4+6+8+.........upto 100

    Q4. WAJP to print sum of all Odd numbers from 1 to 100.
    1+3+5+7+.........upto 100 
    */


    public static void evenOddSum(int start, int end){
        int evenSum=0;
        int oddSum=0;
        while (start <= end) {
            if(start%2 == 0){
                evenSum=evenSum+start;
            }
            else{
                oddSum = oddSum+start;
            }
            start++;
        }
        System.out.println("Even sum = " + evenSum);
        System.out.println("Odd Sum " + oddSum);

    }


    /**
    Q5. WAJP to print sum of squares of all
    natural numbers from 1 to 100.

    Q6.WAJP to print sum of cubes of all natural
    numbers from 1 to 100.
    */

    public static void numPower2or3(int start, int end, int power){
        int sum = 0;

        while(start<=end){
            if(power==2){
                sum = sum + start*start;
            }
            else if (power==3) {
                sum = sum + start*start*start;
            }
            start++;            
        }
        if(power == 2){
            System.out.println("sum of squares "+ sum);
        }else if(power == 3 ){
            System.out.println("sum of squares "+ sum);
        }
    }


    /**
     Q7. WAJP to print sum of squares of all even numbers from 1 to 100.
    *Q8. WAJP to print sum of cubes of all even numbers from 1 to 100.
     */

    public static void evenNumPower2Sum(int start, int end ){
        int sum=0;
        while(start<=end){
            if(start%2 == 0){
                sum = sum + start*start; // for sum of squares of even numbers
                // sum = sum + start*start*start; // for sum of cubes of even
            }
            start++;
        }
        System.out.println("Sum of squares of even numbers: " + sum);
    }

    
    /**Q11. WAJP to print the sum of below series:
    * 1 ∗ 2 + 2 ∗ 3 + 3 ∗ 4 ... ... upto 100
    */
    
    public static int sum(int n){
        int i =1;
        int s=0;
        while(i<=n){
            s= s +(i*(i+1));
            i++;        
        }
        return s;
    }


    /*Q12.  WAJP to print the sum of below series:
     pattern : 1*2*2 + 2*3*3 + 3*4*4 + 4*5*5 + .......+ 100*101*101
     */ 

    public static int sumSeries(int n){
        int i =1;
        int sum=0;
        while(i<=n){
            sum = sum +(i*(i+1)*(i+1));
            i++;
        }
        return sum;
    }


    /* Q13. pattern: 1*1*2 + 2*2*3 + 3*3*4 + 4*4*5 + .......+ 100*100*101
    *  sum = sum + ((i)*(i)*(i+1)); 

    * Q14. pattern: 1/1 + 1/2 + 1/3 + 1/4 + .......+ 1/100
    *  sum = sum + (1/i);
    * 
    * Q15. pattern: 1/2+1/4+1/6+1/8+........+1/100
    * sum = sum + (1/i); // where i is even number
    */

    public static double sumSeries2(int n){
        int i =1;
        double sum=0;
        while(i<=n){
           // sum = sum + ((i)*(i)*(i+1)); 
            //sum = sum + (1/i);
            if(i%2 == 0){
                sum = sum + (1/i);
            }
            i++;
        }
        return sum;
    }

    /* Q16. 
    pattern: 1/1+1/3 +1/5 +1/7 + .......+ 1/99
    if(i%2 != 0){
        sum = sum + (1/i); // where i is odd number
    }
    */

    /* Q17.
    pattern: 1/1*1 + 1/2*2 + 1/3*3 + 1/4*4 + .......+ 1/100*100
        sum = sum + (1/(i*i)); 
    */

    /*Q18.
    pattern: 1/1*1*1 + 1/2*2*2 + 1/3*3*3 + 1/4*4*4 + .......+ 1/100*100*100
    sum = sum + (1/(i*i*i));
    */

    /*Q19.
    pattern : 1/1*2 + 1/2*3 + 1/3*4 + ... + 1/99*100
    sum = sum + (1/(i*(i+1))); 
    */

    
    /* Q20. WAJP to accept a input from user and
    print factorial of that number.
    i/p: 6
    o/p: 6!= 720
    */

    public static int factorial(int n){
        int i=1;
        int fact=1;
        if(n<0){
            System.out.println("Factorial is not defined for negative numbers.");
            return -1; // Return -1 to indicate an error
        }
        if(n==0 || n==1){
            return 1; // Factorial of 0 and 1 is 1
        }
        while(i<=n){
            fact=fact*i;
            i++;
        }
        return fact;
    }


    /* Q21. WAJP to accept a input from user and print the power of that number(a to b). 
    i/p: a=6 b=3
    o/p: 6^3 = 216
    */
    public static int power(int base, int exponent){
        int i=1;
        int result=1;
        while(i<=exponent){
            result = result*base;
            i++;
        }
        return result;
    }

    public static void main(String[] args) {
        // int firstQue = sumRange(1, 100);
        // System.out.println(firstQue);
        // int secondQue = sumRange(120, 180);
        // System.out.println(secondQue);
        //evenOddSum(1,100);
        // numPower2or3(1, 100, 2);
        // numPower2or3(1, 100, 3);
        //evenNumPower2Sum(1, 100);
        // System.out.println(sum(100));
        //System.out.println(sumSeries(3));
        //System.out.println(factorial(6));
        System.out.println(power(6, 3));
    }
    
}
