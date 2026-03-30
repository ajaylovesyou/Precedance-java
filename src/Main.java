class OpratorPrecendance{
    public static void main (String[] args)
    {

        int a = 6*5-34/2;
        /*
            : Highest precendence goes to * and / . They are then evaluated on the basis
            of left to right associativity
            = 30-34/2
            = 30-17
            = 13
        */


        int b = 60/5-34*2;

        /*
             :
             = 12 - 34 *2
             = 12 - 68
             = -56
        */
        System.out.println("\nExample 1 Ans :");
        System.out.println(a);

        System.out.println("\nExample 2 Ans :");
        System.out.println(b);

//         Quick Quiz;
        System.out.println("\nExample 3 Ans : ");
        int x=6;
        int y=1;
        int k = x*y/2;
        System.out.println(k);

        System.out.println("Example 4 Ans : ");
        int d = 0;
        int c = 0;
        int h = 10;
        int l = d*d -(4*h*c)/(2*h);
        System.out.println(l);
    }
}