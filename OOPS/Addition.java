public class Addition {
    public static Fraction add(Fraction f1, Fraction f2){
        int numerator = f1.num*f2.den+f1.den*f2.num;
        int denominator = f1.den*f2.den;
        Fraction result = new Fraction(numerator, denominator);
        return result;
        
    }
    public static int gcd(int num, int den){
        int min = Math.min(num,den);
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
         public void simplify(){
        int hcf = gcd(num,den);
        num = num/hcf;
        den = den/hcf;
    }

    public Fraction(int num, int den){
        this.num = num;
        this.den = den;
        simplify();
    }
    } 
    public static void main(String[] args){
        Fraction f1 = new Fraction(35,21);
        System.out.println(f1.num+"/"+f1.den);
        System.out.println();
        Fraction f2 = new Fraction(7,3);
        System.out.println(f2.num+"/"+f2.den);
        System.out.println();

        f1 = add(f1,f2);
        System.out.println(f1.num+"/"+f1.den);
        System.out.println();

    }
}
