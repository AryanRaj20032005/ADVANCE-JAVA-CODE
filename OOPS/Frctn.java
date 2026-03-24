public class Frctn {
    public static Fraction add(Fraction f1, Fraction f2){
        int numerator = f1.num*f2.den + f1.den*f2.num;
        int denominator = f1.den*f2.den;
        Fraction f3 = new Fraction(numerator,denominator);
        return f3;

    }
    public static Fraction multiply(Fraction f1, Fraction f2){
        int numerator = f1.num*f2.num ;
        int denominator = f1.den*f2.den;
        Fraction f4 = new Fraction(numerator,denominator);
        return f4;

    }
    public static Fraction Sub(Fraction f1, Fraction f2){
        int numerator = f1.num*f2.den-f1.den*f2.num;
        int denominator = f1.den*f2.den;
        Fraction f5 = new Fraction(numerator, denominator);
        return f5;
    }
    public static Fraction div(Fraction f1, Fraction f2){
        int numerator = f1.num*f2.den;
        int denominator = f1.den*f2.num;
        Fraction f6 = new Fraction(numerator,denominator);
        return f6;
    }
    public static int gcd(int num, int den){
        int min =Math.min(num,den);
        for(int i=min;i>=1;i--){
            if(num%i==0 && den%i==0){
                return i;
            }
        }
        return min;

    }
    public static class Fraction{
        int num;
        int den;
    
    public Fraction(int num, int den){
        this.num = num;
        this.den = den;
        simplify();
    }    
    
    public void simplify(){
        int hcf = gcd(num,den);
        num = num/hcf;
        den = den/hcf;
    }
}
    public static void main(String[] args){

        Fraction f1 = new Fraction(35,21);
        System.out.println(f1.num+"/"+f1.den);
        System.out.println();

        Fraction f2 = new Fraction(7,3);
        System.out.println(f2.num+"/"+f2.den);
        System.out.println();

        Fraction f3 = add(f1,f2);
        System.out.println(f3.num+"/"+f3.den);
        System.out.println();

        Fraction f4 = multiply(f1,f2);
        System.out.println(f4.num+"/"+f4.den);
        System.out.println();
        
        Fraction f5 = Sub(f1,f2);
        System.out.println(f5.num+"/"+f5.den);
        System.out.println();

        Fraction f6 = div(f1,f2);
        System.out.println(f6.num+"/"+f6.den);
        System.out.println();

    }
}
