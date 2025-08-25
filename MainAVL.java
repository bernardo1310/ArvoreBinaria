package arevores;

public class MainAVL {

	public static void main(String[] args) {
		ArvoreAVL avl = new ArvoreAVL();
		
		int[] valores = {30,20,40,10,25,22,50,5,35,45,60};
		System.out.println("Inserindo valores:");
		for(int v : valores) {
			System.out.println("\ninseririndo "+ v +"...");
			avl.inserir(v);
			avl.mostrarArvoreComFB();
		}
		
		int[] remov = {40,30,10};
		for(int r: remov) {
			System.out.println("\n>>> Removendo "+r+"...");
			avl.remover(r);;
			avl.mostrarArvoreComFB();
		}
		
	}
}
