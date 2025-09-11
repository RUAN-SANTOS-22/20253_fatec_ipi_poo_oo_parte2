//membros String, cacar, dormir
public class Personagem{
    //4 variaveis de instancia(objeto) o valor inicial é zero, mas torne explicito
    //o personagem nasce em um estado consistente, ou seja, energia nao passa do proposto 10
    String nome; //variavel de referencia (programador) (como o tipo maiusculo String)
    private int energia; //variavel primitiva (compilador) (com o tipo minusculo int)
    private int fome; //energia, fome, sono sao variaveis de estado (de uma pessoa seria saude)
    private int sono; // private impossibilita um super personagem como Cleython = energia 10000000

    Personagem(String nome, int energia, int fome, int sono){
        this(energia, fome, sono);
        this.nome = nome;
        // argurmentos e nao parametros
    }

    Personagem(String nome){
        this();
        this.nome = nome;
    }

    //sobrecarga de construtores (overload)
    //construtor padrao (tem o mesmo nome da classe) ele é inferido pelo compilador
    Personagem(){
        energia = 10;
        fome = 0;
        sono = 0;
    }
    //e chamado  toda vez que fala new
    // este bloco entra em execuçao sempre que new
    //construtores nao sao metodos
    //objetivo de criar um personagem caracterizado
    Personagem(int energia, int fome, int sono){
        //System.out.println("Objeto construido...")
        //aqui o this é necessario pois this.energia refere-se a energia do parametro, e energia refere-se a energia = 10
        
        if (energia >= 0 && energia <= 10){
        this.energia = energia;
        }
        if (fome >= 0 && fome <= 10){
        this.fome = fome;
        }
        if (sono >= 0 && sono <= 10){
        this.sono = sono;
        }
    }

    //metodo de efeito colateral (void)
    //metodo de produçao de valor (int, boolean...)
    void cacar(){
        if (energia >= 2){
            System.out.println(nome + " Cacando...");
            energia -= 2; //energia = energia - 2;
        }
        else{
            System.out.println(nome + " sem energia para cacar...");
        }
        fome = Math.min(fome + 1, 10);
        sono = Math.min(sono + 1, 10);   
    }


    void comer(){
        if (fome >= 1){
            System.out.printf("%s Comendo...\n", nome);
            --fome;
            energia = energia < 10 ? energia + 1 : energia;
        }
        else{
            System.out.printf("%s sem fome...\n", nome);
        }
    }
// metodo de instancia pois opera sobre uma instancia
    void dormir(){
        if (sono >= 1){
            System.out.println(nome + " Dormindo...");
            sono -= 1;
            if (energia < 10) {
                energia++;
            }
            else {
                System.out.println(nome + " sem sono...");
            }
        }
    }

    //anotou o metodo, ele verifica se a sobrescrita esta valida
    @Override
    public String toString(){ //poderia colocar this.energia, mas siga o padrao do code
        return String.format("e: %d, f: %d, s: %d", energia, fome, sono);
    }
}