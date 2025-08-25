package arevores;

public class ArvoreBinaria {
	private int maiorVal;
	
	private class Nodo{
		private int chave;
		private Nodo dir,esq;
		
		public Nodo(int item) {
			this.chave = item;
			dir = esq = null;
		}
	}
	Nodo raiz;
	public ArvoreBinaria() {
		raiz = null;
	}
	
	public void inserir(int chave) {
		raiz = inserirDado(raiz,chave);
	}
	
	private Nodo inserirDado(Nodo raiz, int chave) {
		if(raiz == null) {
			raiz = new Nodo(chave);
			return raiz;
		}
		
		if (chave<raiz.chave) 
			raiz.esq = inserirDado(raiz.esq,chave);
		else if(chave>raiz.chave) 
			raiz.dir = inserirDado(raiz.dir,chave);
		
		return raiz;
	}
	
	//REESCREVER CRESCENTE
	public void mostrarEmOrdemCrescente() {
		mostrarCrescente(raiz);
	}
	
	public void mostrarCrescente(Nodo raiz) {
		if(raiz != null) {
			mostrarCrescente(raiz.esq);
			System.out.println(raiz.chave);
			mostrarCrescente(raiz.dir);
		}
	}
	
	//REESCREVER DECRESCENTE
	public void mostrarEmOrdemDecrescente() {
		mostrarDecrescente(raiz);
	}
	
	public void mostrarDecrescente(Nodo raiz) {
		if(raiz != null) {
			mostrarDecrescente(raiz.dir);
			System.out.println(raiz.chave);
			mostrarDecrescente(raiz.esq);
		}
	}
	
	public boolean buscar(int chave) {
		return buscarChave(raiz,chave);
	}
	
	private boolean buscarChave(Nodo raiz, int chave) {
		if(raiz == null) 
			return false;
		if( chave == raiz.chave) 
			return true;
		if(chave<raiz.chave)
			return buscarChave(raiz.esq,chave);
		else
			return buscarChave(raiz.dir, chave);
	}
	public void remover(int chave) {
		raiz = removerItem(raiz,chave);
	}
	
	public Nodo removerItem(Nodo raiz, int chave) {
		if(raiz == null)
			return null;
		
		if(chave < raiz.chave) {
			//A chave a ser removida está a esquerda
			raiz.esq = removerItem(raiz.esq,chave);
		} else if(chave > raiz.chave) {
			//A chave a ser removida está a direita
			raiz.dir = removerItem(raiz.dir,chave);
		} else {
			//Encontramos o nó a removido
			if(raiz.esq == null ) {
				//Casp em que o nó não possui filho a esquerda
				return raiz.dir;
			} else if(raiz.dir == null) {
				//Caso em que o nó não possui filho a direita
				return raiz.esq;
			} else {
				//Caso em que o nó possui ambos os filhos
				//Buscar o sucessor na subárvore direita
				Nodo sucessor = encontrarSucessor(raiz.dir);
				//Substituimos o valor do nó a ser removido pelo valor do sucessor
				raiz.chave = sucessor.chave;
				//Remmovemos o nó sucessor da subárvore da direita
				raiz.dir = removerItem(raiz.dir,sucessor.chave);
			}
		}
		return raiz;
	}
	
	private Nodo encontrarSucessor(Nodo nodo) {
		while (nodo.esq != null) {
			nodo = nodo.esq;
		}
		return nodo;
	}
	
	private Nodo EncontrarMaiorNodo(Nodo nodo) {
		while(nodo.dir != null) {
			nodo = nodo.dir;
		}
		return raiz;
	}
	
	
}