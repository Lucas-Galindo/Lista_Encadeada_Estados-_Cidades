public class ListaCidades {
    public Cidades cidade;
    public ListaCidades prox;

    public ListaCidades(){

    }
    public ListaCidades(String nomeCidade, ListaCidades prox) {
        this.prox = prox;
        this.cidade = new Cidades(nomeCidade);
    }

    public void listarElementos(ListaCidades inicio){
        ListaCidades cidades = inicio;
        while(cidades!=null){
            System.out.println(cidades.getCidade().getNome());
            cidades = cidades.getProx();
        }
    }

    public ListaCidades buscaCidade(ListaCidades inicio,String nome){
        ListaCidades cidades = inicio;
        while(cidades!=null && !cidades.getCidade().getNome().equals(nome)){
            cidades = cidades.getProx();
        }
        return cidades;
    }
    public Cidades getCidade() {
        return cidade;
    }

    public void setCidade(Cidades cidade) {
        this.cidade = cidade;
    }

    public ListaCidades getProx() {
        return prox;
    }

    public void setProx(ListaCidades prox) {
        this.prox = prox;
    }
}
