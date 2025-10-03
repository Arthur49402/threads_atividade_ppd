/**
 * Thread T2 - Consumidora
 * Responsável por consumir e imprimir os valores da lista compartilhada
 */
public class ConsumerThread extends Thread {
    private SharedList sharedList;
    
    public ConsumerThread(SharedList sharedList) {
        this.sharedList = sharedList;
        this.setName("T2-Consumer");
    }
    
    @Override
    public void run() {
        try {
            System.out.println("=== Thread Consumidora T2 iniciada ===");
            
            Integer value;
            
            // Consome valores enquanto houver itens ou enquanto a produção não terminar
            while ((value = sharedList.consume()) != null) {
                // ACESSO À REGIÃO CRÍTICA: Consome valor da lista compartilhada
                
                System.out.println(">>> PROCESSANDO valor: " + value + " <<<");
                
                // Simula tempo de processamento/consumo
                Thread.sleep(300); // 300ms para processar cada item
            }
            
            System.out.println("=== Thread Consumidora T2 finalizou o consumo ===");
            
        } catch (InterruptedException e) {
            System.err.println("Thread Consumidora foi interrompida: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}