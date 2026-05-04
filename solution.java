package whileloop1;

public class solution {


    /*Q4. WAP to print all the numbers from 1 to 100 which are perfect squares 
    * Q5. wap to count the total number of perfect squares from 1 to 100 which are perfect squares.
    */

    public static void perfectSquare(int n){
        int b = 1;
        int count=0;
        while(b*b <= n){
            System.out.println(b*b);
            count++;
            b++;
        }
        System.out.println("Total perfect squares: " + count);
    }


    /* Leetcode Q319. Bulb Switcher
    Q5. There are n bulbs that are initially off. You first turn on all the bulbs, 
    *   then you turn off every second bulb. On the third round, 
    8   you toggle every third bulb (turning on if it's off or turning off if it's on). 
    *   For the ith round, you toggle every i bulb. For the nth round, you only toggle the last bulb.
    *   Return the number of bulbs that are on after n rounds.
    */

    public static int bulbSwitch(int n){
        int count=0;
        int i=1;
        while(i*i <= n){
            count++;
            i++;
        }
        return count;
    }


    /* Q8. WAP to print all the numbers from 1 to 100 which are perfect cubes
    * Q9. wap to count the total number of perfect cubes from 1 to 100 which are perfect cubes.
    */

    public static void perfectCube(int n){
        int i=1;
        int count=0;
        while(i*i*i < n){
            System.out.println(i*i*i);
            i++;
            count++;
        }
        System.out.println("Total perfect cubes: " + count);
    }


    /* Q10. WAP to print all the even numbers from 1 to 100.
    * Q11. WAP to print all the odd numbers from 1 to 100.
    */

    public static void evenOddNumbers(int n, String s){
        int i=1;
        while(i <= n){
            if(i%2 == 0 && s.equals("even")){
                System.out.println(i);
            }
            if(i%2 != 0 && s.equals("odd")){
                System.out.println(i);
            }
            i++;
        }
    }


    /* Q12. WAP to print all the numbers from 1 to 100 which are divisible by 7.
    * Q13. WAP to count the total number of numbers from 1 to 100 which are divisible by 7.
    */

    public static void numDivisibleBy7(int n){
        int i=1;
        int count =0;
        while(i<=n){
            if(i%7 ==0){
                System.out.println(i);
                count++;
            }
        
            i++;
        }
        System.out.println("Total numbers divisible by 7: " + count);
    }


    /*
     * Q14. WAP to print all the numbers from 1 to 100 which are divisible by 7 and end with 7.
     */
    public static void numDivisibleBy7andEndsWith7(int n){
        int i=1;
        int count =0;
        while(i<=n){
            if(i%7 ==0 && i%10 ==7){
                System.out.println(i);
                count++;
            }
        
            i++;
        }
        System.out.println("Total numbers divisible by 7 and ends with 7: " + count);
    }


    /*
     * Q16. WAP to print all the factors of a given number.
     */

    public static void getAllfactors(int n){
        int i =1;
        int c=0;
        while(i<=n){
            if(n%i == 0){
                System.out.println(i);
                c++;
            }
            i++;
        }
        System.out.println("Total Factors are: " + c);
    }



    /*Q19. WAP to print a number is a prime number or not */

    public static void primeNumber(int n){
        int i=1;
        int count=0;
        while(i<=n){
            if(n%i == 0){
                count++;
            }
            i++;
        }
        if(count == 2){
            System.out.println(n + " is a prime number.");
        } else {
            System.out.println(n + " is not a prime number.");
        }
    }


    /* Leetcode Q1492. The Kth Factor 
    * Q21. You are given two positive integers n and k. 
        A factor of an integer n is defined as an integer i where n % i == 0.
        Consider a list of all factors of n sorted in ascending order, 
        return the kth factor in this list or return -1 if n has less than k factors.
    */

    public static int kthFactor(int n, int k){
        int i=1;
        int count=0;
        while(i<=n){
            if(n%i == 0){
                count++;
                if(count == k){
                    return i;
                }
            }
            i++;
        }
        return -1;
    }


    /*Leetcode Q2427. Number of Common Factors
    * Q22. Given two positive integers a and b, return the number of common factors of a and b.
      An integer x is a common factor of a and b if x divides both a and b. 
    */

    public static int commonFactors(int a, int b){
        int i=1;
        int count=0;
        while(i<=a && i<=b){
            if(a%i == 0 && b%i == 0){
                count++;
            }
            i++;
        }
        return count;
    }
        

    public static void main(String[] args) {
        //perfectSquare(100);
        //System.out.println(bulbSwitch(100));
        //perfectCube(100);
        //evenOddNumbers(100, "even");       
        //evenOddNumbers(100, "odd");
        //numDivisibleBy7(100);
        //numDivisibleBy7andEndsWith7(1000);
        //getAllfactors(28);
        //primeNumber(25);
        //System.out.println(kthFactor(12, 3));
        System.out.println(commonFactors(12, 15));


    }
    
}
