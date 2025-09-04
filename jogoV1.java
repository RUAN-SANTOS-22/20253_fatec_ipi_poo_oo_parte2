public class jogoV1{
    static public void main(String... args){ //varargs
                        //chamando construtur personagem
        //java 10+  "var"  o compilador inferi o tipo que a variavel é
        var p1 = new Personagem(); //p1 é local de método
        p1.nome = "Charles";
        p1.cacar();
        p1.comer();
        p1.dormir();
    }
}