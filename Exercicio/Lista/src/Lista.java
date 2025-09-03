public class Lista {

        private Celula cabeca;
        private Celula cauda;
        private int totalElementos = 0;
    
        public void adicionarNoComeco(Object elemento) {
            Celula nova = new Celula(elemento);
            nova.setProximo(cabeca);
    
            if (cabeca != null) {
                cabeca.setAnterior(nova);
            }
    
            cabeca = nova;
    
            if (totalElementos == 0) {
                cauda = cabeca;
            }
    
            totalElementos++;
        }
    
        public void adicionarNoFinal(Object elemento) {
            if (totalElementos == 0) {
                adicionarNoComeco(elemento);
            } else {
                Celula nova = new Celula(elemento);
                nova.setAnterior(cauda);
                cauda.setProximo(nova);
                cauda = nova;
                totalElementos++;
            }
        }
    
        public void adicionarNaPosicao(int posicao, Object elemento) {
            if (posicao < 0 || posicao > totalElementos) {
                throw new IllegalArgumentException("Posição inválida");
            }
    
            if (posicao == 0) {
                adicionarNoComeco(elemento);
            } else if (posicao == totalElementos) {
                adicionarNoFinal(elemento);
            } else {
                Celula atual = cabeca;
                for (int i = 0; i < posicao; i++) {
                    atual = atual.getProximo();
                }
    
                Celula anterior = atual.getAnterior();
                Celula nova = new Celula(elemento);
    
                nova.setProximo(atual);
                nova.setAnterior(anterior);
    
                anterior.setProximo(nova);
                atual.setAnterior(nova);
    
                totalElementos++;
            }
        }
    
        public void listarElementos() {
            Celula atual = cabeca;
            while (atual != null) {
                System.out.print(atual.getElemento());
                atual = atual.getProximo();
                if (atual != null) {
                    System.out.print(" <-> ");
                }
            }
            System.out.println();
        }
    }