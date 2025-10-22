public class Lista<E> {
    Celula <E> primeira;
    Celula <E> ultima;
    int tamanho;
    
    /**
     * Inicializa a lista vazia, apontando primeira e ultima
     * para a mesma célula
    **/
    public Lista (){
      this.primeira = null;
      ultima = primeira;
      tamanho = 0;
    }
    
    /**
    * Retorna true se ambos os ponteiros apontam para o mesmo endereço
    */
    public boolean estaVazia(){
      return (ultima == primeira);  
    }
    
    /**
     * Adiciona o elemento na ultima posição da lista
    */
    public void adicionar(E elemento){
      Celula <E> nova = new Celula<>(elemento);
      
      // Verifica se está vazia
      if(estaVazia()){
        // Adiciona na primeira posição da lista
        primeira = nova;
        ultima = nova;
      } else {
        // Aponta o proximo da ultima posição para a nova celula
        ultima.setProximo(nova);
        // Atualiza o ponteiro de ultima
        ultima = nova;
      }
      // Atualiza o tamanho
      tamanho++;
    }
    
    /**
     * Adiciona o elemento na posição informada
    */
    public void adicionar (E elemento, int posicao){
      // Verifica se a posição informada é válida
      if (posicao < 0 || posicao > tamanho) {
        throw new IndexOutOfBoundsException("Posição inválida!");
      }
      
      Celula<E> nova = new Celula<>(elemento);
      
      if(posicao == 0){
        // Aponta o proximo da ultima posição para a nova celula
        ultima.setProximo(nova);
        // Atualiza o ponteiro de ultima
        ultima = nova;
      } else {
        // Aponta um ponteiro para a primeira posição da lista
        Celula<E> anterior = primeira;
        
        // Caminha com o ponteiro até a posição anterior 
        // a posição informada
        for(int i = 0; i < tamanho - 1; i++){
          anterior = anterior.getProximo();
        }
        
        // Aponta o ponteiro de proximo para a posição posterior
        nova.setProximo(anterior.getProximo());
        // Aponta o ponteiro de anterior para a nova celula, incluindo-a
        // na lista
        anterior.setProximo(nova);
      }
      // Atualiza o tamanho
      tamanho++;
    }
    
    /**
     * Remove o elemento na posição informada
    */
    public void remover(int posicao){
      // Verifica se a posição informada é válida
          if (posicao < 0 || posicao >= tamanho) {
        throw new IndexOutOfBoundsException("Posição inválida!");
    }

    E elementoRemovido;
    // Se a posição informada for o primeiro elemento
    if (posicao == 0) {
        elementoRemovido = primeira.getElemento();
        primeira = primeira.getProximo();
        // Caso a lista só tenha uma célula, ela fica vazia
        if (tamanho == 1) {
            primeira == null;
            ultima = primeiro;
        }
    }
    // Remover um elemento do meio ou do final 
    else {
        Celula<E> anterior = primeira;
        // Caminha da primeira posição até a posição anterior 
        // a informada
        for (int i = 0; i < posicao - 1; i++) {
            anterior = anterior.getProximo();
        }
        // Aponta para a posição informada
        Celula<E> removida = anterior.getProximo();
        
        // Armazena o elemento removido
        elementoRemovido = removida.getElemento();
        
        // Aponta o ponteiro de proximo da posição anterior 
        //para a posição posterior a informada, "pulando" a posição
        anterior.setProximo(removida.getProximo());
        
        // Se a posição for a ultima da lista, apenas atualiza o
        //  ponteiro para apontar para a anterior
        if (removida == ultima) {
            ultima = anterior;
        }
    }
    tamanho--;
    return elementoRemovido;
  }
