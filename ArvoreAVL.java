package arevores;


public class ArvoreAVL {
	private class Nodo{
		private int valor;
		private Nodo esquerdo,direito;
		private int alturaEsq, alturaDir;
		
		public Nodo(int valor) {
			this.valor = valor;
			esquerdo = direito = null;
			alturaEsq = alturaDir=0;
		}
	}
	
	//Raiz da árvore AVL
	private Nodo raiz;
	
	//Construtor: inicializa uma árvore vazia
	public ArvoreAVL() {
		raiz = null;
	}
	
	public void inserir(int valor) {
		raiz = inserirNodo(raiz,valor);
	}
	
	private Nodo inserirNodo(Nodo atual, int valor) {
		if(atual == null) {
			return new Nodo(valor);
		}
		//Inserção na subárvore esquerda(valores menores)
		if(valor < atual.valor) {
			atual.esquerdo = inserirNodo(atual.esquerdo,valor);
			atual.alturaEsq =  Math.max(atual.esquerdo.alturaEsq, atual.esquerdo.alturaDir)+1;
		}
		//Inserção na subárvore direita(valores maiores)
		if(valor > atual.valor) {
			atual.direito = inserirNodo(atual.direito,valor);
			atual.alturaDir = Math.max(atual.direito.alturaEsq, atual.direito.alturaDir) + 1;
		}
		//Após inserção, verificar se precisa balanceamento
		return balancear(atual);
	}
	
	private Nodo balancear(Nodo atual) {
		int fatorBalanceamento = atual.alturaDir - atual.alturaEsq;
		//Caso de desbalanceamento á direita
		if(fatorBalanceamento ==2) {
			//Se o filho á direita também está desbalceanceado para direita
			//(rotação simples)
			if(atual.direito.alturaDir >= atual.direito.alturaEsq) {
				return rotacaoEsquerda(atual);
			} else {
				//Caso constrário rotação dupla direita-esquerda
				atual.direito = rotacaoDireita(atual.direito);
				return rotacaoEsquerda(atual);
			}
		} else if (fatorBalanceamento == -2){
			//Se o filho á esquerda está desbalanceado a esquerda
			//(rotação simples a direita)
			if(atual.esquerdo.alturaEsq >= atual.esquerdo.alturaDir) {
				return rotacaoDireita(atual);
			} else {
				//Caso contrário, rotação dupla esquerda-direita
				atual.esquerdo = rotacaoEsquerda(atual.esquerdo);
				return rotacaoDireita(atual);
			}
		}
		return atual;
	}
	
	private Nodo rotacaoDireita(Nodo raiz) {
		Nodo novaRaiz = raiz.esquerdo; //filho esquerdo se torna a nova raiz
		raiz.esquerdo = novaRaiz.direito;
		novaRaiz.direito = raiz;
		
		//atualizar alturas
		atualizarAlturas(raiz);
		atualizarAlturas(novaRaiz);
		return novaRaiz;
	}
	
	private Nodo rotacaoEsquerda(Nodo raiz) {
		Nodo novaRaiz = raiz.direito; //filho a direita se torna a nova raiz
		raiz.direito = novaRaiz.esquerdo;
		novaRaiz.esquerdo = raiz;
		
		//atualizar alturas
		atualizarAlturas(raiz);
		atualizarAlturas(novaRaiz);
		return novaRaiz;
	}
	
	private void atualizarAlturas(Nodo nodo) {
		if(nodo !=null) {
			nodo.alturaEsq = (nodo.esquerdo == null)? 0 : Math.max(nodo.esquerdo.alturaEsq,
					nodo.esquerdo.alturaDir)+1;
			nodo.alturaDir = (nodo.direito == null) ? 0 : Math.max(
					nodo.direito.alturaEsq,nodo.direito.alturaDir)+1;		
		}
	}
	
	public void mostrar() {
		mostrar(raiz);
	}
	
	private void mostrar(Nodo raiz) {
		if(raiz != null) {
			mostrar(raiz.esquerdo);
			System.out.println(raiz.valor);
			mostrar(raiz.direito);
		}
	}
	
	public void mostrarArvoreComFB() {
		if(raiz==null) {
			System.out.println("Árvore está vazia");
		} else {
			mostrarArvoreComFB(raiz,"",true);
		}
	}
	
	private void mostrarArvoreComFB(Nodo nodo, String prefixo, 
			boolean isFilhoDireito) {
		if(nodo != null) {
			int fb = nodo.alturaDir - nodo.alturaEsq;
			System.out.println(prefixo + (isFilhoDireito ? "|---" : "|---")+ nodo.valor +
					" (FB="+fb+")");
			
			String novoPrefixo = prefixo + (isFilhoDireito ? "  ":"|  ");
			mostrarArvoreComFB(nodo.direito,novoPrefixo,true);
			mostrarArvoreComFB(nodo.esquerdo,novoPrefixo,false);
		}
	}
	
	
/*
 * 		private int valor;
		private Nodo esquerdo,direito;
		private int alturaEsq, alturaDir;
*/
	private Nodo encontrarSucessor(Nodo nodo) {
		while (nodo.esquerdo != null) {
			nodo = nodo.esquerdo;
		}
		return nodo;
	}
	
	public void remover(int valor) {
		raiz = remover(raiz,valor);
	}

	public Nodo remover(Nodo raiz, int valor) {
		if(raiz == null)
			return null;
		if(valor > raiz.valor ) {
			raiz.esquerdo = remover(raiz.esquerdo,valor);
		} if(valor < raiz.valor) {
			//A chave a ser removida está a esquerda
			raiz.esquerdo = remover(raiz.esquerdo,valor);
		} else if(valor > raiz.valor) {
			//A chave a ser removida está a direita
			raiz.direito = remover(raiz.direito,valor);
		} else {
			//Encontramos o nó a removido
			if(raiz.esquerdo == null ) {
				//Casp em que o nó não possui filho a esquerda
				return raiz.direito;
			} else if(raiz.direito == null) {
				//Caso em que o nó não possui filho a direita
				return raiz.esquerdo;
			} else {
				//Caso em que o nó possui ambos os filhos
				//Buscar o sucessor na subárvore direita
				Nodo sucessor = encontrarSucessor(raiz.direito);
				//Substituimos o valor do nó a ser removido pelo valor do sucessor
				raiz.valor = sucessor.valor;
				//Removemos o nó sucessor da subárvore da direita
				raiz.direito = remover(raiz.direito,sucessor.valor);
			}
		}
		return raiz;
	}
}









