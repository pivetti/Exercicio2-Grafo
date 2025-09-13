/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atividadegrafo;

/**
 *
 * @author Aluno
 */
public class AtividadeGrafo {

    public static void main(String[] args) {
        Grafo g1 = new Grafo(true, true); // Direcionado e ponderado
        g1.adicionarVertice("A");
        g1.adicionarVertice("B");
        g1.adicionarVertice("C");
        g1.adicionarVertice("D");

        g1.adicionarAresta("A", "B", 5);
        g1.adicionarAresta("B", "C", 2);
        g1.adicionarAresta("A", "D", 7);

        System.out.println("\n>>> Grafo (A) inicial:");
        g1.mostrarGrafo();
        g1.mostrarMatrizAdjacente();
        g1.mostrarListaAdjacente();

        // testes remoção
        System.out.println("\nTentando remover vertice B:");
        g1.removerVertice("B"); 

        System.out.println("\nRemovendo aresta A->B:");
        g1.removerAresta("A", "B");
        g1.removerVertice("B");  

        System.out.println("\nRemovendo aresta B->C:");
        g1.removerAresta("B", "C");
        g1.removerVertice("B"); 

        System.out.println("\n>>> Grafo (A) final:");
        g1.mostrarGrafo();
        g1.mostrarMatrizAdjacente();
        g1.mostrarListaAdjacente();

        // Grafo B: não direcionado e não ponderado
        Grafo g2 = new Grafo(false, false);
        g2.adicionarVertice("Carlos");
        g2.adicionarVertice("Beto");
        g2.adicionarVertice("Daniel");
        g2.adicionarVertice("Ana");
        g2.adicionarVertice("Eduardo");
        g2.adicionarVertice("Felipe");

        g2.adicionarAresta("Carlos", "Daniel", 0);
        g2.adicionarAresta("Carlos", "Eduardo", 0);
        g2.adicionarAresta("Beto", "Ana", 0);
        g2.adicionarAresta("Beto", "Eduardo", 0);
        g2.adicionarAresta("Daniel", "Felipe", 0);
        g2.adicionarAresta("Ana", "Felipe", 0);
        g2.adicionarAresta("Eduardo", "Felipe", 0);

        System.out.println("\n>>> Grafo (B) inicial:");
        g2.mostrarGrafo();
        g2.mostrarMatrizAdjacente();
        g2.mostrarListaAdjacente();

        System.out.println("\nRemovendo aresta Carlos-Daniel:");
        g2.removerAresta("Carlos", "Daniel");

        System.out.println("\nTentando remover Eduardo:");
        g2.removerVertice("Eduardo"); 

        System.out.println("\nRemovendo todas as arestas ligadas a Eduardo...");
        g2.removerAresta("Carlos", "Eduardo");
        g2.removerAresta("Beto", "Eduardo");
        g2.removerAresta("Eduardo", "Felipe");

        g2.removerVertice("Eduardo"); 

        System.out.println("\n>>> Grafo (B) final:");
        g2.mostrarGrafo();
        g2.mostrarMatrizAdjacente();
        g2.mostrarListaAdjacente();
    }
}
