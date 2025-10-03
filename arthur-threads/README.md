# Projeto: Threads com Coleção Compartilhada

Este projeto demonstra o uso de threads geradora e processadora em Java trabalhando com uma coleção compartilhada.

## Estrutura do Projeto

- `ListaCompartilhada.java` - Classe que gerencia a coleção compartilhada com sincronização
- `ThreadGeradora.java` - Thread que gera valores inteiros
- `ThreadProcessadora.java` - Thread que processa e exibe valores
- `ExemploConcorrencia.java` - Classe principal que executa a demonstração

## Seções Críticas Identificadas

### 1. **Acesso à Coleção Compartilhada**
- **Problema**: ArrayList não é thread-safe
- **Solução**: Métodos sincronizados na classe ListaCompartilhada
- **Localização**: Métodos `inserir()`, `retirar()`, `tamanho()`

### 2. **Coordenação entre Threads**
- **Problema**: Processadora deve aguardar quando coleção está vazia
- **Solução**: Uso de `wait()` e `notifyAll()`
- **Localização**: Método `retirar()` - aguarda itens, método `inserir()` - notifica processadoras

### 3. **Flag de Controle (finalizada)**
- **Problema**: Indicar quando geração terminou
- **Solução**: Métodos sincronizados para acesso à flag
- **Localização**: Métodos `marcarComoFinalizada()` e `estaFinalizada()`

## Como Executar

```bash
# Compilar os arquivos
javac *.java

# Executar a demonstração
java ExemploConcorrencia
```

## Funcionamento

1. **Thread Geradora**: Adiciona valores de 1 a 8 na coleção com intervalo de 400ms
2. **Thread Processadora**: Processa valores da coleção com intervalo de 250ms
3. **Sincronização**: Processadora aguarda quando coleção está vazia até Geradora adicionar mais itens
4. **Finalização**: Quando Geradora termina, sinaliza Processadora que pode finalizar

## Conceitos Demonstrados

- Programação concorrente em Java
- Sincronização com `synchronized`
- Coordenação com `wait()` e `notifyAll()`
- Padrão Gerador-Processador
- Identificação e tratamento de seções críticas