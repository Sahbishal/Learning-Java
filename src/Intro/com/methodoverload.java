package Intro.com;

// Method overloading in java ( Note: no operator overloading in java)
    public class methodoverload {
        static void greet() {
            System.out.println(" Good morning");
        }

        static void greet(int a) {
            System.out.println( " Good morning " + a + " bro ");
        }

        static void greet(int a,int b) {
            System.out.println( " Good morning " + a + b  + " bro ");
        }

        public static void main(String[]args) {
            greet();
            greet (30);
            greet (48, 68);

    }
}
