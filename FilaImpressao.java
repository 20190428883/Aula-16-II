import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class FilaImpressao {
    Deque<SistemImpressao> fila = new ArrayDeque<>();
    Random random = new Random();
    Set<Integer> idsUsados = new HashSet<>();

    final String[] tiposDocumentos = {"PDF", "TXT", "JPG", "PNG", "DOCX", "XLSX"};

    public int gerarID() {
        int id;
        do {
            id = random.nextInt(1000) + 1;
        } while (idsUsados.contains(id));
        idsUsados.add(id);
        return id;
    }

    public String gerarTipo() {
        return tiposDocumentos[random.nextInt(tiposDocumentos.length)];
    }

    public int gerarPaginas() {
        return random.nextInt(100) + 1;
    }

    public void adicionar_documento_normal() {
        SistemImpressao doc = new SistemImpressao(gerarID(), gerarTipo(), gerarPaginas());
        fila.addLast(doc);
        System.out.println("Documento NORMAL adicionado: " + doc);
    }

    public void adicionar_documento_urgente() {
        SistemImpressao doc = new SistemImpressao(gerarID(), gerarTipo(), gerarPaginas());
        fila.addFirst(doc);
        System.out.println("\nDocumento URGENTE adicionado: " + doc);
    }

    // Remove e retorna o primeiro documento
    public SistemImpressao processar_proximo() {
        if (fila.isEmpty()) {
            System.out.println("Fila vazia!");
            return null;
        }
        SistemImpressao doc = fila.removeFirst();
        System.out.println("Processando PRIMEIRO: " + doc);
        return doc;
    }

    // Remove e retorna o último documento
    public SistemImpressao processar_ultimo() {
        if (fila.isEmpty()) {
            System.out.println("Fila vazia!");
            return null;
        }
        SistemImpressao doc = fila.removeLast();
        System.out.println("Processando ÚLTIMO: " + doc);
        return doc;
    }

    // Visualiza toda a fila
    public void visualizar_fila() {
        if (fila.isEmpty()) {
            System.out.println("Fila vazia!");
            return;
        }
        System.out.println("---- FILA DE IMPRESSÃO ----");
        for (SistemImpressao d : fila) {
            System.out.println(d);
        }
        System.out.println("---------------------------");
    }

    public boolean fila_vazia() {
        return fila.isEmpty();
    }

    public int total_documentos() {
        return fila.size();
    }

    public int total_paginas() {
        int total = 0;
        for (SistemImpressao d : fila) {
            total += d.paginas;
        }
        return total;
    }
}


