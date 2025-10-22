public class Celula <E>{
    private E elemento;
    private Celula<E> proximo;

    public Celula(E elemento) {
        this.elemento = elemento;
        this.proximo = null;
    }

    public E getElemento() {
        return elemento;
    }

    public void setElemento(E elemento) {
        this.elemento = elemento;
    }

    public Celula<E> getProximo() {
        return proximo;
    }

    public void setProximo(Celula<E> proximo) {
        this.proximo = proximo;
    }
  }
