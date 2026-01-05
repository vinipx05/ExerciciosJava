package Classes.Dominio.Atribuicoes;

import Classes.Dominio.Carros;

public class Carro01 {
    static void main() {
        Carros Carro1 = new Carros();

        Carro1.nome="Civic";
        Carro1.ano=2001;
        Carro1.modelo="Sport";

        Carros Carro2=new Carros();
        Carro2.nome="Fiesta";
        Carro2.modelo="Hatch 1.5";
        Carro2.ano=2013;

        System.out.println("Nome do carro: "+Carro1.nome+ ", Ano do carro: "+Carro1.ano+ ", Modelo do carro: "+Carro1.modelo);

        System.out.println("\nNome do carro: "+Carro2.nome +", Ano do carro: "+Carro2.ano+", Modelo do carro: "+Carro2.modelo);
    }
}
