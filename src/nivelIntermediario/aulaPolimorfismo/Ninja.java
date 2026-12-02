package nivelIntermediario.aulaPolimorfismo;

public abstract class Ninja {

    String nome;
    int idade;
    String aldeia;

    //metodo geral, usado por todos os ninjas
    public void habilidadeEspecial(){
        System.out.println("Meu nome é " + nome + " e esse é meu ataque especial!");
    }
}
