public class AllOperatorsDemo{
    public static void main(String[]args){
        
        int a=10,b=5;

        //1.Arithmetic Operators
        System.out.println("Arithmetic Operators:");
        System.out.println("a+b="+(a+b));
        System.out.println("a-b="+(a-b));
        System.out.println("a*b="+(a*b));
        System.out.println("a/b="+(a/b));
        System.out.println("a%b="+(a%b));

        //2.Relational Operators
        System.out.println("\nRelational Operators:");
        System.out.println("a==b:"+(a==b));
        System.out.println("a!=b:"+(a!=b));
        System.out.println("a>b:"+(a>b));
        System.out.println("a<b:"+(a<b));
        System.out.println("a>=b:"+(a>=b));
        System.out.println("a<=b:"+(a<=b));

        //3.Logical Operators
        System.out.println("\nLogical Operators:");
        System.out.println("(a>b)&&(a<20):"+((a>b)&&(a<20)));
        System.out.println("(a>b)||(a>20):"+((a>b)||(a>20)));
        System.out.println("!(a==b):"+(!(a==b)));

        //4.Bitwise Operators
        System.out.println("\nBitwise Operators:");
        System.out.println("a&b="+(a&b));
        System.out.println("a|b="+(a|b));
        System.out.println("a^b="+(a^b));
        System.out.println("~a="+(~a));
        System.out.println("a<<1="+(a<<1));
        System.out.println("a>>1="+(a>>1));

        //5.Assignment Operators
        System.out.println("\nAssignment Operators:");
        int c=a;
        c+=b;
        System.out.println("c+=b:"+c);
        c-=b;
        System.out.println("c-=b:"+c);
        c*=b;
        System.out.println("c*=b:"+c);
        c/=b;
        System.out.println("c/=b:"+c);
        c%=b;
        System.out.println("c%=b:"+c);

        //6.Unary Operators
        System.out.println("\nUnary Operators:");
        int x=10;
        System.out.println("x++:"+(x++));
        System.out.println("After x++:"+x);
        System.out.println("++x:"+(++x));
        System.out.println("x--:"+(x--));
        System.out.println("--x:"+(--x));
        System.out.println("Unary minus(-x):"+(-x));
    }
}
