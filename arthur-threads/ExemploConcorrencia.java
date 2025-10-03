/**
 * Demonstração de threads trabalhando com uma coleção compartilhada
 * 
 * Seções críticas identificadas:
 * • Acesso simultâneo à coleção compartilhada (ArrayList não é thread-safe)
 * • Modificação da flag 'finalizada' 
 * • Coordenação entre threads usando wait() e notifyAll()
 */
public class ExemploConcorrencia {
    
    public static void main(String[] args) {
        System.out.println("=== Demonstração de Threads com Coleção Compartilhada ===\n");
        
        // Objeto compartilhado - potencial seção crítica
        ListaCompartilhada listaCompartilhada = new ListaCompartilhada();
        
        // Criar as threads
        ThreadGeradora threadGeradora = new ThreadGeradora(listaCompartilhada, 8); // Gerará 8 valores
        ThreadProcessadora threadProcessadora = new ThreadProcessadora(listaCompartilhada);
        
        System.out.println("Iniciando execução paralela das threads...\n");
        
        // Iniciar as threads - execução em paralelo
        threadGeradora.start();     // Thread geradora começa a criar valores
        threadProcessadora.start(); // Thread processadora começa a processar
        
        try {
            // Aguarda ambas as threads terminarem
            threadGeradora.join();
            threadProcessadora.join();
            
            System.out.println("\n=== Execução Concluída ===");
            System.out.println("Elementos restantes na coleção: " + listaCompartilhada.tamanho());
            
        } catch (InterruptedException e) {
            System.err.println("Thread principal foi interrompida: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}

/**
 * Análise das seções críticas:
 * 
 * → Coleção compartilhada (ArrayList):
 *   ArrayList não é thread-safe por natureza
 *   Acesso simultâneo pode causar inconsistências
 *   Solução: sincronização com 'synchronized' nos métodos da ListaCompartilhada
 * 
 * → Coordenação entre threads:
 *   Processadora precisa aguardar quando coleção está vazia
 *   Geradora precisa notificar quando adiciona itens
 *   Solução: wait() e notifyAll() com sincronização adequada
 * 
 * → Flag de controle (finalizada):
 *   Indica quando a geração terminou
 *   Deve ser acessada de forma thread-safe
 *   Solução: métodos sincronizados para leitura e escrita
 * 
 * → Condições de corrida evitadas:
 *   Todos os métodos da ListaCompartilhada são sincronizados
 *   Uso de wait()/notifyAll() para coordenação eficiente
 *   Verificação atômica das condições (coleção vazia + finalizada)
 */