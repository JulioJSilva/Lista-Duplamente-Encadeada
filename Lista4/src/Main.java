public class Main {
    public static void main(String[] args) {
        ListaDupla<Integer> lista = new ListaDupla<>();

        // Caso 1: Inclusão
        lista.inserir(8);
        lista.inserir(30);
        lista.inserir(55);
        lista.inserir(100);
        System.out.println("Lista direta: " + lista); 
        lista.exibirOrdemInversa(); 

        // Caso 2: Buscar início
        System.out.println("Buscar 100: " + lista.buscar(100).getInfo());

        // Caso 3: Buscar meio
        System.out.println("Buscar 30: " + lista.buscar(30).getInfo());

        // Caso 4: Remover início
        lista.retirar(100);
        System.out.println("Após remover 8: " + lista); 

        // Caso 5: Remover meio
        lista.retirar(30);
        System.out.println("Após remover 30: " + lista); 

        // Caso 6: Remover fim
        lista.retirar(8);
        System.out.println("Após remover 8: " + lista); 

        // Caso 7: Liberar
        lista.liberar();
        System.out.println("Após liberar: " + lista); 
    }
}
