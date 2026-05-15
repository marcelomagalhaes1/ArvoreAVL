import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        ArvoreAVL arvore = new ArvoreAVL();
        Random rand = new Random();

        List<Integer> numeros = new ArrayList<>();
        while (numeros.size() < 100) {
            int n = rand.nextInt(1001) - 500;
            if (!numeros.contains(n)) numeros.add(n);
        }

        System.out.println("=================================================");
        System.out.println("       ÁRVORE AVL — ESTRUTURA DE DADOS II        ");
        System.out.println("=================================================");

        System.out.println("\nNúmeros sorteados:");
        System.out.println(numeros);

        for (int n : numeros) arvore.inserir(n);

        System.out.println("\n-------------------------------------------------");
        System.out.println("  APÓS INSERÇÃO DE 100 NÚMEROS");
        System.out.println("-------------------------------------------------");
        System.out.println("É uma árvore AVL válida? " + (arvore.ehAVL() ? "SIM" : "NÃO"));
        System.out.println("\nNós em ordem (valor | fator de balanceamento):");
        System.out.println("-------------------------------------------------");
        arvore.imprimirEmOrdem();

        Collections.shuffle(numeros);
        List<Integer> paraRemover = numeros.subList(0, 20);

        System.out.println("\n-------------------------------------------------");
        System.out.println("  REMOVENDO 20 NÚMEROS");
        System.out.println("-------------------------------------------------");
        System.out.println("Números removidos: " + paraRemover);

        for (int n : paraRemover) arvore.remover(n);

        System.out.println("\n-------------------------------------------------");
        System.out.println("  APÓS REMOÇÃO DE 20 NÚMEROS");
        System.out.println("-------------------------------------------------");
        System.out.println("É uma árvore AVL válida? " + (arvore.ehAVL() ? "SIM" : "NÃO"));
        System.out.println("\nNós em ordem (valor | fator de balanceamento):");
        System.out.println("-------------------------------------------------");
        arvore.imprimirEmOrdem();

        System.out.println("\n=================================================");
        System.out.println("                   FIM                           ");
        System.out.println("=================================================");
    }
}
