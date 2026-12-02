package nivelIntermediario.aulaEnuns;

public class MainEnuns {
    public static void main(String[] args) {

        Biju biju;

        Missoes missao1 = new Missoes("Caçar insetos", RankDeMissoes.D);
        missao1.detalhesDaMissao();

        Missoes missao2 = new Missoes("matar um jinchuriki",  RankDeMissoes.S, Biju.ISOBU);
        missao2.detalhesDaMissao(Biju.SON_GOKU);
    }
}
