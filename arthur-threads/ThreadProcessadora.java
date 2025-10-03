/**
 * Thread Processadora
 * Responsável por processar e exibir os valores da coleção compartilhada
 */
public class ThreadProcessadora extends Thread {
    private ListaCompartilhada listaCompartilhada;
    
    public ThreadProcessadora(ListaCompartilhada listaCompartilhada) {
        this.listaCompartilhada = listaCompartilhada;
        this.setName("Processadora");
    }
    
    @Override
    public void run() {
        try {
            System.out.println(">>> Thread Processadora iniciou o processamento");
            
            Integer valor;
            
            // Processa valores enquanto houver itens ou enquanto a geração não terminar
            while ((valor = listaCompartilhada.retirar()) != null) {
                // Acesso à seção crítica: Retira valor da coleção compartilhada
                
                System.out.println("    -> Processando valor: " + valor);
                
                // Simula tempo de processamento
                Thread.sleep(250); // 250ms para processar cada item
            }
            
            System.out.println(">>> Thread Processadora finalizou o processamento");
            
        } catch (InterruptedException e) {
            System.err.println("Thread Processadora foi interrompida: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}