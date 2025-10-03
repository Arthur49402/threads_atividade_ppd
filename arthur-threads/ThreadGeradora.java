/**
 * Thread Geradora
 * Responsável por criar valores inteiros na coleção compartilhada
 */
public class ThreadGeradora extends Thread {
    private ListaCompartilhada listaCompartilhada;
    private int quantidadeMaxima;
    
    public ThreadGeradora(ListaCompartilhada listaCompartilhada, int quantidadeMaxima) {
        this.listaCompartilhada = listaCompartilhada;
        this.quantidadeMaxima = quantidadeMaxima;
        this.setName("Geradora");
    }
    
    @Override
    public void run() {
        try {
            System.out.println(">>> Thread Geradora iniciou a criação de valores");
            
            // Gera valores de 1 até quantidadeMaxima
            for (int i = 1; i <= quantidadeMaxima; i++) {
                // Acesso à seção crítica: Insere valor na coleção compartilhada
                listaCompartilhada.inserir(i);
                
                // Simula tempo de processamento/geração
                Thread.sleep(400); // 400ms entre cada geração
            }
            
            // Acesso à seção crítica: Sinaliza que a geração terminou
            listaCompartilhada.marcarComoFinalizada(true);
            System.out.println(">>> Thread Geradora finalizou a criação de valores");
            
        } catch (InterruptedException e) {
            System.err.println("Thread Geradora foi interrompida: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}