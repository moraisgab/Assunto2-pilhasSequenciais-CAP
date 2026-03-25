package teste;
import pilhas.Pilhas;

public class MainTeste {
    public static void main(String[] args) {
        Pilhas pilha = new Pilhas ();
        pilha.init();
        pilha.push(11);
        pilha.push(22);
        pilha.push(33);
        pilha.push(44);
        pilha.push(55);
        pilha.push(66);
        pilha.push(77);
        pilha.push(88);
        pilha.push(99);

        if (pilha.isEmpty()){
            System.out.println("Stack is empty");
        } else {
            System.out.println("Valor retirdado: " + pilha.pop());
        }
        if (pilha.isEmpty()){
            System.out.println("Stack is empty");
        } else {
            System.out.println("Valor retirdado: " + pilha.pop());
        }


        pilha.push(10);
        if (pilha.isEmpty()){
            System.out.println("Stack is empty");
        } else {
            System.out.println("Valor do dado que está no topo da pilha: " + pilha.top());
        }

        pilha.esvazia();

    }
}
