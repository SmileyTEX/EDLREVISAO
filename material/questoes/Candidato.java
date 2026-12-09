package main.java.br.com.edl20262.aplicacoes.Q1;

public class Candidato implements Comparable<Candidato> {
    private final int id;
    private final int nota;

    public Candidato(int id, int nota) {
        this.id = id;
        this.nota = nota;
    }

    public int getId() { return id; }
    public int getNota() { return nota; }

    // Ordem "pior primeiro": menor nota sai antes; empate -> MAIOR id sai antes.
    // Assim, ao remover K elementos do heap, sobram os K melhores (maior nota, menor id).
    @Override
    public int compareTo(Candidato outro) {
        if (this.nota != outro.nota) {
            return Integer.compare(this.nota, outro.nota);
        }
        return Integer.compare(outro.id, this.id);
    }
}
