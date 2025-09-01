public class ListaDupla<T> {
    private NoListaDupla<T> primeiro;

    // Cria uma lista vazia
    public ListaDupla() {
        this.primeiro = null;
    }

    // Método Getter da variável
    public NoListaDupla<T> getPrimeiro() {
        return primeiro;
    }

    // Armazena o dado fornecido como argumento
    public void inserir(T valor) {
        NoListaDupla<T> novo = new NoListaDupla<>();
        novo.setInfo(valor);
        novo.setProximo(primeiro);
        novo.setAnterior(null);
        if (primeiro != null) {
            primeiro.setAnterior(novo);
        }
        primeiro = novo;
    }

    // Procura na lista se há um nó cujo conteúdo é igual ao argumento
    public NoListaDupla<T> buscar(T valor) {
        NoListaDupla<T> temporario = primeiro;
        while (temporario != null) {
            if (temporario.getInfo().equals(valor)) {
                return temporario;                
            }
            temporario = temporario.getProximo();            
        }
        return null;
    }

    // Retira da lista um nó informado como argumento
    public void retirar(T valor){
    NoListaDupla<T> temp = buscar(valor);
    if (temp != null) {
        if (temp == primeiro) {           
            primeiro = temp.getProximo();
            if (primeiro != null) { 
                primeiro.setAnterior(null);
            }
        } else if (temp.getProximo() == null) {
            // caso seja o último
            temp.getAnterior().setProximo(null);
        } else {
            // caso esteja no meio
            temp.getAnterior().setProximo(temp.getProximo());
            temp.getProximo().setAnterior(temp.getAnterior());
        }
    }
}
    // Mostra a lista na ordem inversa
    public void exibirOrdemInversa() {
        NoListaDupla<T> a = primeiro;
        if (a == null) {
            System.out.println("Lista vazia");
            return;           
        }           
        while (a.getProximo() != null) { 
               a = a.getProximo(); 
        }          
            while (a != null) {
                System.out.println(a.getInfo());
                a = a.getAnterior();                    
                }
            } 
     
    // Limpa toda estrutura de dados
    public void liberar() {
        NoListaDupla<T> atual = primeiro;
        while (atual != null) {
            NoListaDupla<T> prox = atual.getProximo();
            atual.setProximo(null);
            atual.setAnterior(null);
            atual = prox;
        }
        primeiro = null;
    }

     // h) toString
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        NoListaDupla<T> atual = primeiro;
        while (atual != null) {
            sb.append(atual.getInfo());
            if (atual.getProximo() != null) {
                sb.append(", ");
            }
            atual = atual.getProximo();
        }
        return sb.toString();
    }
    
}