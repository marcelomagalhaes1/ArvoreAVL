public class ArvoreAVL {

    No raiz;

    private int altura(No no) {
        return no == null ? 0 : no.altura;
    }

    private int fatorBalanceamento(No no) {
        return no == null ? 0 : altura(no.esquerdo) - altura(no.direito);
    }

    private void atualizarAltura(No no) {
        no.altura = 1 + Math.max(altura(no.esquerdo), altura(no.direito));
    }

    private No rotacaoDireita(No y) {
        No x = y.esquerdo;
        No T2 = x.direito;
        x.direito = y;
        y.esquerdo = T2;
        atualizarAltura(y);
        atualizarAltura(x);
        return x;
    }

    private No rotacaoEsquerda(No x) {
        No y = x.direito;
        No T2 = y.esquerdo;
        y.esquerdo = x;
        x.direito = T2;
        atualizarAltura(x);
        atualizarAltura(y);
        return y;
    }

    private No balancear(No no) {
        atualizarAltura(no);
        int fb = fatorBalanceamento(no);

        if (fb > 1 && fatorBalanceamento(no.esquerdo) >= 0)
            return rotacaoDireita(no);

        if (fb > 1 && fatorBalanceamento(no.esquerdo) < 0) {
            no.esquerdo = rotacaoEsquerda(no.esquerdo);
            return rotacaoDireita(no);
        }

        if (fb < -1 && fatorBalanceamento(no.direito) <= 0)
            return rotacaoEsquerda(no);

        if (fb < -1 && fatorBalanceamento(no.direito) > 0) {
            no.direito = rotacaoDireita(no.direito);
            return rotacaoEsquerda(no);
        }

        return no;
    }

    public void inserir(int valor) {
        raiz = inserir(raiz, valor);
    }

    private No inserir(No no, int valor) {
        if (no == null) return new No(valor);
        if (valor < no.valor)      no.esquerdo = inserir(no.esquerdo, valor);
        else if (valor > no.valor) no.direito  = inserir(no.direito, valor);
        else return no;
        return balancear(no);
    }

    public void remover(int valor) {
        raiz = remover(raiz, valor);
    }

    private No menorNo(No no) {
        while (no.esquerdo != null) no = no.esquerdo;
        return no;
    }

    private No remover(No no, int valor) {
        if (no == null) return null;
        if (valor < no.valor)      no.esquerdo = remover(no.esquerdo, valor);
        else if (valor > no.valor) no.direito  = remover(no.direito, valor);
        else {
            if (no.esquerdo == null) return no.direito;
            if (no.direito  == null) return no.esquerdo;
            No sucessor = menorNo(no.direito);
            no.valor  = sucessor.valor;
            no.direito = remover(no.direito, sucessor.valor);
        }
        return balancear(no);
    }

    public boolean ehAVL() {
        return ehAVL(raiz);
    }

    private boolean ehAVL(No no) {
        if (no == null) return true;
        int fb = fatorBalanceamento(no);
        if (fb < -1 || fb > 1) return false;
        return ehAVL(no.esquerdo) && ehAVL(no.direito);
    }

    public void imprimirEmOrdem() {
        imprimirEmOrdem(raiz);
    }

    private void imprimirEmOrdem(No no) {
        if (no == null) return;
        imprimirEmOrdem(no.esquerdo);
        System.out.printf("Valor: %4d  |  FB: %2d%n", no.valor, fatorBalanceamento(no));
        imprimirEmOrdem(no.direito);
    }
}
