/**
 * Classe principal que demonstra o uso de threads produtora e consumidora
 * trabalhando com uma lista compartilhada
 * 
 * REGIÕES CRÍTICAS IDENTIFICADAS:
 * 1. Acesso simultâneo à lista compartilhada (ArrayList não é thread-safe)
 * 2. Modificação da flag 'finished' 
 * 3. Coordenação entre threads usando wait() e notifyAll()
 */
public class ThreadExample {
    
    public static void main(String[] args) {
        System.out.println("=== EXEMPLO DE THREADS COM LISTA COMPARTILHADA ===\n");
        
        // OBJETO COMPARTILHADO - Potencial região crítica
        SharedList sharedList = new SharedList();
        
        // Criar as threads
        ProducerThread producerThread = new ProducerThread(sharedList, 10); // Produzirá 10 valores
        ConsumerThread consumerThread = new ConsumerThread(sharedList);
        
        System.out.println("Iniciando threads...\n");
        
        // Iniciar as threads - EXECUÇÃO EM PARALELO
        producerThread.start();  // Thread T1 começa a produzir
        consumerThread.start();  // Thread T2 começa a consumir
        
        try {
            // Aguarda ambas as threads terminarem
            producerThread.join();
            consumerThread.join();
            
            System.out.println("\n=== EXECUÇÃO FINALIZADA ===");
            System.out.println("Tamanho final da lista: " + sharedList.size());
            
        } catch (InterruptedException e) {
            System.err.println("Thread principal foi interrompida: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}

/**
 * ANÁLISE DAS REGIÕES CRÍTICAS:
 * 
 * 1. LISTA COMPARTILHADA (ArrayList):
 *    - ArrayList não é thread-safe por padrão
 *    - Acesso simultâneo pode causar corrupção de dados
 *    - Solução: Sincronização com 'synchronized' nos métodos da SharedList
 * 
 * 2. COORDENAÇÃO ENTRE THREADS:
 *    - Consumer precisa aguardar quando lista está vazia
 *    - Producer precisa notificar quando adiciona itens
 *    - Solução: wait() e notifyAll() com sincronização adequada
 * 
 * 3. FLAG DE CONTROLE (finished):
 *    - Indica quando a produção terminou
 *    - Deve ser acessada de forma thread-safe
 *    - Solução: Métodos sincronizados para leitura e escrita
 * 
 * 4. CONDIÇÕES DE CORRIDA EVITADAS:
 *    - Todos os métodos da SharedList são sincronizados
 *    - Uso de wait()/notifyAll() para coordenação eficiente
 *    - Verificação atômica das condições (lista vazia + finished)
 */