import java.util.List;

public class ListaEstados {
    public Estados estado;
    public ListaCidades head;
    public ListaEstados prox;

    public ListaEstados(){

    }

    public ListaEstados(Estados estado, ListaCidades head, ListaEstados prox) {
        this.estado = estado;
        this.head = head;
        this.prox = prox;
    }

    public void addCidade(String nomeEstado, String nomeCidade){

        // Se a lista ainda está vazia (nó cabeça sem estado), inicializa aqui
        if (this.estado == null) {
            this.estado = new Estados(nomeEstado);
            this.head = null;
            this.prox = null;
        }

        ListaEstados noEstado = buscaEstado(nomeEstado);

        if (noEstado == null) {
            this.prox = insereNovoEstado(this.prox, nomeEstado);
            noEstado = buscaEstado(nomeEstado);
        }

        insereCidades(noEstado, nomeCidade);
    }


    public ListaEstados insereNovoEstado(ListaEstados inicio, String nome){

        ListaEstados novoNo = new ListaEstados();
        novoNo.setEstado(new Estados(nome));
        novoNo.setProx(null);

        if(inicio == null){
            return novoNo;
        }

        ListaEstados aux = inicio;
        while(aux.getProx() != null){
            aux = aux.getProx();
        }

        aux.setProx(novoNo);
        return inicio;
    }


    public void insereCidades(ListaEstados estado,String nome){
        ListaCidades novaCidade = new ListaCidades(nome,null);
        if(estado.getHead()==null){
            estado.setHead(novaCidade);
        }
        else{
            ListaCidades aux = estado.getHead();
            while(aux.getProx()!=null)
                aux = aux.getProx();
            aux.setProx(novaCidade);
        }
    }


    /*
        C3
    * C1 - C2
    * */
    public ListaEstados buscaEstado(String nome){
        //boolean flag = false;
        ListaEstados aux = this;

        while(aux != null && !aux.getEstado().getNome().equals(nome)){
//            if(aux.getEstado() != null && aux.getEstado().getNome().equals(nome)){
//                flag = true;
//            }
            aux = aux.getProx();
        }

        return aux;
    }



    public void exibirEstados(){
        ListaEstados aux = this;
        while(aux!=null){
            if (aux.getEstado() != null) {
                System.out.println(aux.getEstado().getNome());
            }
            aux = aux.getProx();
        }
    }

    public void exibirCidades(String nomeEstado){
        ListaEstados estado = buscaEstado(nomeEstado);
        if(estado!=null){
            ListaCidades cidades = new ListaCidades();
            cidades.listarElementos(estado.getHead());
        }

    }

    //Procurar cidade e estado e ve se eles existem, caso contrario manda false de volta
    public boolean exibirListarPares(String nomeEstado, String nomeCidade){
        ListaEstados estado = buscaEstado(nomeEstado);
        if(estado==null)
            return false;

        ListaCidades cidade = new ListaCidades();
        cidade = cidade.buscaCidade(estado.getHead(),nomeCidade);
        if(cidade==null)
            return false;

        return true;
    }

    public void verifica(boolean status){
        if(status)
            System.out.println("Pares");
        else System.out.println("Não é par");
    }

    public int retornaQtdeEstados(ListaEstados estados){
        int tam = 0;
        while(estados!=null){
            tam++;
            estados = estados.getProx();
        }
        return tam;
    }
    //Selecao direta
//    public void selecao_direta()
//    {
//        int menor;
//        No posmenor, aux, aux2;
//        aux = inicio;
//        while(aux != fim)
//        {
//            posmenor = aux;
//            menor = aux.getInfo();
//            aux2 = posmenor.getProx();
//            while(aux2 != null)
//            {
//                if(aux2.getInfo() < menor)
//                {
//                    posmenor = aux2;
//                    menor = aux2.getInfo();
//                }
//                aux2 = aux2.getProx();
//            }
//            posmenor.setInfo(aux.getInfo());
//            aux.setInfo(menor);
//            aux = aux.getProx();
//        }
//    }

    public Estados getEstado() {
        return estado;
    }

    public void setEstado(Estados estado) {
        this.estado = estado;
    }

    public ListaCidades getHead() {
        return head;
    }

    public void setHead(ListaCidades head) {
        this.head = head;
    }

    public ListaEstados getProx() {
        return prox;
    }

    public void setProx(ListaEstados prox) {
        this.prox = prox;
    }
}
