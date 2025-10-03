/**
 * Thread T1 - Produtora
 * Responsável por popular valores inteiros na lista compartilhada
 */
public class ProducerThread extends Thread {
    private SharedList sharedList;
    private int maxValues;
    
    public ProducerThread(SharedList sharedList, int maxValues) {
        this.sharedList = sharedList;
        this.maxValues = maxValues;
        this.setName("T1-Producer");
    }
    
    @Override
    public void run() {
        try {
            System.out.println("=== Thread Produtora T1 iniciada ===");
            
            // Produz valores de 1 até maxValues
            for (int i = 1; i <= maxValues; i++) {
                // ACESSO À REGIÃO CRÍTICA: Adiciona valor à lista compartilhada
                sharedList.add(i);
                
                // Simula tempo de processamento/produção
                Thread.sleep(500); // 500ms entre cada produção
            }
            
            // ACESSO À REGIÃO CRÍTICA: Sinaliza que a produção terminou
            sharedList.setFinished(true);
            System.out.println("=== Thread Produtora T1 finalizou a produção ===");
            
        } catch (InterruptedException e) {
            System.err.println("Thread Produtora foi interrompida: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}