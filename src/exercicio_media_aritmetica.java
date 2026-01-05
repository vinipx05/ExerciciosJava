public class exercicio_media_aritmetica {
    static void main() {

        int mediaLista2=0;
        int mediaLista1=0;
        int somaLista=0;
        int[] lista1=new int[]{8,9,7};
        int[] lista2=new int[]{4,5,6};

        for (int i = 0; i < lista1.length; i++) {
            somaLista=somaLista+lista1[i];
        }
        mediaLista1=somaLista/lista1.length;
        somaLista=0;

        for (int i = 0; i < lista2.length; i++) {
            somaLista=somaLista+lista2[i];
        }
        mediaLista2=somaLista/lista2.length;

        int somaMedia=mediaLista1+mediaLista2;
        float mediaDasMedias=(float)somaMedia/2;

        System.out.println("A media das medias resulta em: "+mediaDasMedias);
    }
}
