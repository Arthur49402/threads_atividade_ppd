import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa uma lista compartilhada entre threads
 * Esta classe contém REGIÕES CRÍTICAS que devem ser sincronizadas
 */
public class SharedList {
    private List<Integer> list;
    private boolean finished = false;
    
    public SharedList() {
        this.list = new ArrayList<>();
    }
    
    /**
     * REGIÃO CRÍTICA: Método para adicionar valores à lista
     * Múltiplas threads podem tentar modificar a lista simultaneamente
     */
    public synchronized void add(int value) {
        list.add(value);
        System.out.println("Thread " + Thread.currentThread().getName() + 
                          " adicionou: " + value + " (Tamanho da lista: " + list.size() + ")");
        
        // Notifica threads que estão aguardando que um novo item foi adicionado
        notifyAll();
    }
    
    /**
     * REGIÃO CRÍTICA: Método para consumir valores da lista
     * Múltiplas threads podem tentar acessar/modificar a lista simultaneamente
     */
    public synchronized Integer consume() throws InterruptedException {
        // Aguarda enquanto a lista estiver vazia E o produtor não tiver terminado
        while (list.isEmpty() && !finished) {
            wait(); // Libera o lock e aguarda notificação
        }
        
        // Se a lista está vazia e o produtor terminou, retorna null
        if (list.isEmpty() && finished) {
            return null;
        }
        
        // Remove e retorna o primeiro elemento da lista
        Integer value = list.remove(0);
        System.out.println("Thread " + Thread.currentThread().getName() + 
                          " consumiu: " + value + " (Tamanho da lista: " + list.size() + ")");
        return value;
    }
    
    /**
     * REGIÃO CRÍTICA: Método para sinalizar que a produção terminou
     */
    public synchronized void setFinished(boolean finished) {
        this.finished = finished;
        if (finished) {
            // Notifica todas as threads consumidoras que a produção terminou
            notifyAll();
        }
    }
    
    /**
     * REGIÃO CRÍTICA: Método para verificar o tamanho da lista
     */
    public synchronized int size() {
        return list.size();
    }
    
    /**
     * REGIÃO CRÍTICA: Método para verificar se a produção terminou
     */
    public synchronized boolean isFinished() {
        return finished;
    }
}