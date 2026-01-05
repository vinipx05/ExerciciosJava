public class EstruturaRepeticaoExercBreak {
    static void main() {
        int valorCarro=30000;
        int countParcela=1;
        int valorParcelas =0;

        while(true){
            countParcela=countParcela+1;
            valorParcelas =valorCarro/countParcela;


            System.out.println("VOCÊ PODE DIVIDIR EM "+ countParcela + " VEZES DE, "+ valorParcelas);

            if(valorParcelas ==1000){

                break;
            }


        }
    }
}
