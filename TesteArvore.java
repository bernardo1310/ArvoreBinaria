package arvores;

public class TesteArvore {

	public static void main(String[] args) {
		ArvoreBinaria arvore = new ArvoreBinaria();
		arvore.inserir(10);
		arvore.inserir(6);
		arvore.inserir(20);
		arvore.inserir(15);
		arvore.inserir(25);

		
		arvore.mostrarEmOrdemDecrescente();
		System.out.println("-------------------------------------");
		
		arvore.remover(20);
		arvore.mostrarEmOrdemDecrescente();
	}

}
