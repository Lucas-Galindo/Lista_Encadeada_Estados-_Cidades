
//Sera que ta certo?
//public void verifica(boolean status){
//    if(status)
//        System.out.println("Pares");
//    else System.out.println("Não é par");
//}
void main() {
    ListaEstados listaestados = new ListaEstados();

    listaestados.addCidade("São Paulo","Presidente Prudente");
    listaestados.addCidade("São Paulo","Pirapozinho");
    listaestados.addCidade("São Paulo","Martinopolis");
    listaestados.addCidade("São Paulo","Osvaldo Cruz");
    listaestados.addCidade("Paraná","Umuarama");
    listaestados.addCidade("Paraná","Maringá");

    System.out.println("-------------------------");
    System.out.println("Estados:");
    System.out.println("-------------------------");
    listaestados.exibirEstados();
    System.out.println("-------------------------");
    System.out.println("Cidades: ");
    System.out.println("-------------------------");
    System.out.println("Estado: SP");
    listaestados.exibirCidades("São Paulo");
    System.out.println("-------------------------");
    System.out.println("Estado: Parana");
    listaestados.exibirCidades("Paraná");
    System.out.println("-------------------------");
    System.out.println("Verifica Par São Paulo e Pirapozinho:");
    listaestados.verifica(listaestados.exibirListarPares("São Paulo","Pirapozinho"));
    listaestados.verifica(listaestados.exibirListarPares("São Paulo","Santo Anastacio"));
    System.out.println("-------------------------");
    System.out.println("Ordenação de Estados");
    System.out.println("-------------------------");
    //listaestados.ordenarEstado();





}
