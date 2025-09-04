//membros String, cacar, dormir
public class Personagem{
    //4 variaveis de instancia(objeto)
    String nome; //variavel de referencia (como o tipo maiusculo String)
    int energia; //variavel primitiva (com o tipo minusculo int)
    int fome;
    int sono;

    //metodo de efeito colateral (void)
    //metodo de produçao de valor (int, boolean...)
    void cacar(){
        System.out.println("Caçando...");
    }

    void comer(){
        System.out.printf("Comendo...\n");
    }

    void dormir(){
        System.out.println("Dormindo...");
    }
}