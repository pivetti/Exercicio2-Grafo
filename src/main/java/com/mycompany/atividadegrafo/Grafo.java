/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.atividadegrafo;

import java.util.ArrayList;

/**
 *
 * @author Aluno
 */
public class Grafo {
    private ArrayList<Vertice> vertices;
    private ArrayList<Aresta> arestas;
    private boolean direcionado;
    private boolean ponderado;

    public Grafo(boolean direcionado, boolean ponderado) {
        this.vertices = new ArrayList<>();
        this.arestas = new ArrayList<>();
        this.direcionado = direcionado;
        this.ponderado = ponderado;
    }
    
    public void removerAresta(String origem, String destino) {
        for (int i = 0; i < arestas.size(); i++) {
            Aresta a = arestas.get(i);

            boolean ida = a.getOrigem().getValor().equals(origem) &&
                          a.getDestino().getValor().equals(destino);

            boolean volta = !direcionado &&
                            a.getOrigem().getValor().equals(destino) &&
                            a.getDestino().getValor().equals(origem);

            if (ida || volta) {
                arestas.remove(i);
                i--; // ajusta o índice
            }
        }
    }

    public void removerVertice(String nome) {
        Vertice v = buscarVertice(nome);
        if (v == null) {
            System.out.println("Vertice não encontrado: " + nome);
            return;
        }

        // verifica arestas incidentes
        ArrayList<Aresta> bloqueadoras = new ArrayList<>();
        for (Aresta a : arestas) {
            if (a.getOrigem() == v || a.getDestino() == v) {
                bloqueadoras.add(a);
            }
        }

        if (!bloqueadoras.isEmpty()) {
            System.out.println("Nao foi possivel remover o vertice " + nome + " pois ele esta ligado as arestas:");
            for (Aresta a : bloqueadoras) {
                System.out.println(" - " + a);
            }
            return;
        }

        vertices.remove(v);
        System.out.println("Vertice removido: " + v);
    }
    
    private Vertice buscarVertice(String nome) {
        for (Vertice v : vertices) {
            if (v.getValor().equals(nome)) {
                return v;
            }
        }
        return null;
    }

    public void adicionarVertice(String nome) {
        if (buscarVertice(nome) == null) {
            vertices.add(new Vertice(nome));
        }
    }

    public void adicionarAresta(String origem, String destino, int peso) {
        Vertice v1 = buscarVertice(origem);
        Vertice v2 = buscarVertice(destino);

        if (v1 == null || v2 == null) return;

        int p = ponderado ? peso : 0;
        arestas.add(new Aresta(v1, v2, p));

        if (!direcionado) {
            arestas.add(new Aresta(v2, v1, p));
        }
    }

    public void mostrarVertices() {
        System.out.println("Vertices:");
        for (Vertice v : vertices) {
            System.out.println(" - " + v);
        }
    }

    public void mostrarArestas() {
        System.out.println("Arestas:");
        for (Aresta a : arestas) {
            System.out.println(" - " + a);
        }
    }

    public void mostrarGrafo() {
        System.out.println("---- Grafo ----");
        System.out.println("Direcionado: " + direcionado);
        System.out.println("Ponderado: " + ponderado);
        mostrarVertices();
        mostrarArestas();
        System.out.println("---------------");
    }

    
    public void mostrarMatrizAdjacente() {
        int n = vertices.size();

        int[][] matriz = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = 0;
            }
        }


        for (Aresta a : arestas) {
            int i = vertices.indexOf(a.getOrigem());
            int j = vertices.indexOf(a.getDestino());

            int valor = ponderado ? a.getPeso() : 1;

            matriz[i][j] = valor;
        }

        System.out.println("\nMatriz de Adjacência:");
        System.out.print("   ");
        for (Vertice v : vertices) {
            System.out.print(v + " ");
        }
        System.out.println();

        for (int i = 0; i < n; i++) {
            System.out.print(vertices.get(i) + " ");
            for (int j = 0; j < n; j++) {
                System.out.print(" " + matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    
    public void mostrarListaAdjacente() {
        System.out.println("\nLista de Adjacência:");

        for (Vertice v : vertices) {
            ArrayList<String> adj = new ArrayList<>();

            for (Aresta a : arestas) {
                if (a.getOrigem() == v) {
                    String destino = a.getDestino().getValor();

                    if (ponderado) {
                        destino += "(" + a.getPeso() + ")";
                    }
                    adj.add(destino);
                }
            }

            System.out.println(v + " -> " + adj);
        }
    }
}
