
import java.util.Scanner;
public class Principal {
    public static void main(String[] args) {
        FilaImpressao impressora = new FilaImpressao();
        Scanner leitor = new Scanner(System.in);

        // SITUAÇÃO HIPOTÉTICA
        // Uma empresa enviando documentos normais e urgentes para impressão

        System.out.print("\n--- Inserindo documentos na fila ---");
        System.out.print("\n--- Mas, primeiro escolha se o documento deverá ser inserido com urgencia ou não! ---");
        System.out.println("\n--- Digite 1 (Urgente) e 2 (Normal) ---");
        int opcao = leitor.nextInt();

        switch (opcao) {
            case 1:
                impressora.adicionar_documento_urgente();
                while(true){
                    System.out.print("\n--- Continuar inserindo documentos como URGENTES, ou seja, no inicio da lista? ---");
                    System.out.println("\n--- Digite 1 para continuar a inserir documentos como URGENTES! Digite 2 para SAIR! ---");
                    int op = leitor.nextInt();
                    System.out.println();
                    if (op == 1){
                        while(true){
                            impressora.adicionar_documento_urgente();
                            System.out.print("\n--- Continuar inserindo documentos como URGENTES, ou seja, no inicio da lista? ---");
                            System.out.println("\n--- Digite 1 para continuar a inserir documentos como URGENTES! Digite 2 para SAIR! ---");
                            int var = leitor.nextInt();
                            System.out.println();
                            if(var == 2) break;  
                        }    
                    }
                    else{
                        break;
                    }
                    break;
                }

            System.out.println("Deseja inserir documentos como NORMAIS, ou seja, no final da lista?");
            System.out.println("Se sim, digite 1, se não, digite 0");
            int opt = leitor.nextInt();
            if(opt == 0) break;
        
            case 2:
                    impressora.adicionar_documento_normal();
                while(true){
                    System.out.print("\n--- Continuar inserindo documentos como NORMAIS, ou seja, no final da lista? ---");
                    System.out.println("\n--- Digite 1 para continuar a inserir documentos como NORMAIS! Digite 2 para SAIR! ---");
                    int op = leitor.nextInt();
                    if (op == 1){
                        while(true){
                            impressora.adicionar_documento_normal();
                            System.out.print("\n--- Continuar inserindo documentos como NORMAIS, ou seja, no final da lista? ---");
                            System.out.println("\n--- Digite 1 para continuar a inserir documentos como NORMAIS! Digite 2 para SAIR! ---");
                            int var = leitor.nextInt();
                            System.out.println();
                            if(var == 2) break;
                        }
                    }
                    else{
                        break;
                    }
                }
                break;
        }

        System.out.println("\n--- Visualizando fila atual ---");
        impressora.visualizar_fila();

        System.out.println("\nTotal de documentos: " + impressora.total_documentos());
        System.out.println("Total de páginas: " + impressora.total_paginas());

        System.out.println("\n--- Processando documentos (primeiro e último) ---");
        impressora.processar_proximo();
        impressora.processar_ultimo();

        System.out.println("\n--- Fila após processamento ---");
        impressora.visualizar_fila();
        System.out.println("Total de documentos restantes: " + impressora.total_documentos());
        System.out.println("Total de páginas restantes: " + impressora.total_paginas());
    }
}


