public class arrays {
    static void main() {
        String[] nomes= new String[3];
        nomes[0]="goku";
        nomes[1]="vegeta";
        nomes[2]="goten";

        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }
        int[]numeros=new int[3];
        int[]numeros2={1,2,3,4,5};
        int[]numeros3=new int[]{1,2,3,4,5};

        for (int i = 0; i < numeros3.length; i++) {
            System.out.println(numeros3[i]);
        }


    }
}
