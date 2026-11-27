package calculadora;

public class Suma extends OperacionMatematica{
    public Suma(double num1, double num2) {
        super(num1, num2);
    }

    @Override
    public double ejecutar() {
        return getNum1()+getNum2();
    }



}
