package br.com.alura.screenmatch.calculos;
import br.com.alura.screenmatch.modelos.Filme;
import br.com.alura.screenmatch.modelos.Serie;
import br.com.alura.screenmatch.modelos.Titulo;

public class CalculadoraDeTempo {
        private int tempoTotal;

    public int getTempoTotal() {
        return tempoTotal;
    }

//    public void inclui(Filme f){
//        tempoTotal += f.getDuracaoEmMinutos();
//    }
//
//    public void inclui(Serie s){
//        tempoTotal += s.getDuracaoEmMinutos();
//    }

    /* Os 2 metoda acima foram substituídos pelo debaixo, afim de evitar rescrita de código.
     O metodo abaixo utiliza sobrecarga, pois ele pega a duraçao em minutos do filme que herda o metodo da superclasse,
     ja  a duração em minutos da serie é um metodo da propría classe filha usando sobrescrita e polimorfismo.
     */

    public void inclui(Titulo titulo){
        System.out.println("Adicionando duração em minutos de:" + titulo);
        this.tempoTotal += titulo.getDuracaoEmMinutos();

    }
}
