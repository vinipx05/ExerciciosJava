public class exercicios_anos_para_dias {
    static void main() {
       int anos=3;
       int dias=15;
       int meses=2;

       int diasAnos=anos*365;
       int diasMeses=meses*30;

       int resultado=diasAnos+diasMeses+dias;

        System.out.println(anos+" Anos, "+meses+" Meses e "+dias+" Dias= "+resultado);

    }
}
