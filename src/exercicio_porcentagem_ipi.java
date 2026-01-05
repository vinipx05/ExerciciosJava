public class exercicio_porcentagem_ipi {
    static void main() {
        float valor1=100f;
        float valor2=200f;
        int quant1=2;
        int quant2=5;

        float valorPeca1=valor1*quant1;
        float valorPeca2=valor2*quant2;

        float valorSemIpi =valorPeca1+valorPeca2;

        float ipi=10;
        float formulaipi=(valor1*quant1+valor2*quant2)*(ipi/100+1);


        System.out.println("O valor da compra ficou: "+ valorSemIpi +"R$, Com o acrescimo do ipi ficou: "+formulaipi+ "R$.");


    }
}
