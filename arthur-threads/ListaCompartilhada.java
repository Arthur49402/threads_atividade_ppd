import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa uma coleção compartilhada entre threads
 * Esta classe possui seções críticas que necessitam sincronização
 */
public class ListaCompartilhada {
    private List<Integer> colecao;
    private boolean finalizada = false;
    
    public ListaCompartilhada() {
        this.colecao = new ArrayList<>();
    }
    
    /**
     * Seção crítica: Método para inserir valores na coleção
     * Várias threads podem tentar modificar a lista ao mesmo tempo
     */
    public synchronized void inserir(int valor) {
        colecao.add(valor);
        System.out.println("Thread " + Thread.currentThread().getName() + 
                          " inseriu: " + valor + " (Elementos na coleção: " + colecao.size() + ")");
        
        // Avisa threads aguardando que um novo item foi inserido
        notifyAll();
    }
    
    /**
     * Seção crítica: Método para retirar valores da coleção
     * Múltiplas threads podem tentar acessar/modificar simultaneamente
     */
    public synchronized Integer retirar() throws InterruptedException {
        // Aguarda enquanto a coleção estiver vazia e o gerador não tiver terminado
        while (colecao.isEmpty() && !finalizada) {
            wait(); // Libera o bloqueio e aguarda notificação
        }
        
        // Se a coleção está vazia e o gerador terminou, retorna null
        if (colecao.isEmpty() && finalizada) {
            return null;
        }
        
        // Remove e retorna o primeiro elemento da coleção
        Integer valor = colecao.remove(0);
        System.out.println("Thread " + Thread.currentThread().getName() + 
                          " retirou: " + valor + " (Elementos na coleção: " + colecao.size() + ")");
        return valor;
    }
    
    /**
     * Seção crítica: Método para sinalizar que a geração terminou
     */
    public synchronized void marcarComoFinalizada(boolean finalizada) {
        this.finalizada = finalizada;
        if (finalizada) {
            // Notifica todas as threads processadoras que a geração terminou
            notifyAll();
        }
    }
    
    /**
     * Seção crítica: Método para verificar o tamanho da coleção
     */
    public synchronized int tamanho() {
        return colecao.size();
    }
    
    /**
     * Seção crítica: Método para verificar se a geração terminou
     */
    public synchronized boolean estaFinalizada() {
        return finalizada;
    }
}