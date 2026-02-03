package workfromhome.Modules;

import java.util.Random;

public class A02RandomNumber {
    public static void main(String[] args) {

        // MATH.class RANDOM NUMBER
        //NOTE -->Math.random(), generates--> 0.0≤Math.random()<1.0
        // when casting to int, values after .87897 gets truncated

        int x = (int)(Math.random()*10)+1;

        System.out.println((int)(Math.random() * 1000) + 1); // Random number
        System.out.println("using the math class "+x);

        // RANDOM.class Random Number
        // we need to create an instance of the Random class
        Random random = new Random();
        int y = random.nextInt(10)+1;  // with limit 10, it gives 0 to 9 we added 1 to make it 10./
        System.out.println("using the random class "+y);

    }
}
