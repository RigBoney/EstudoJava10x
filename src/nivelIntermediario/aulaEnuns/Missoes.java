package nivelIntermediario.aulaEnuns;

public class Missoes {

    Biju biju;
    private String nomeMissao;
    private RankDeMissoes rank;

    //metodo para exibir os detalhes do objeto missao
    public void detalhesDaMissao(){
        System.out.println("Nome do missao: " + this.nomeMissao + " Rank: " + this.rank);
    }

    //metodo sobrecarregado, para que mostre o biju caso a missao passe o parametro Biju
    public void detalhesDaMissao(Biju biju){
        System.out.println("Nome do missao: " + this.nomeMissao + " Rank: " + this.rank + " Alvo: " + biju);
    }
    //construtor do objeto missao com o enum
    public Missoes(String nomeMissao, RankDeMissoes rank){
        this.nomeMissao = nomeMissao;
        this.rank = rank;
    }

    public Missoes(String nomeMissao, RankDeMissoes rank, Biju biju){
        this.nomeMissao = nomeMissao;
        this.rank = rank;
        this.biju = biju;
    }
}
