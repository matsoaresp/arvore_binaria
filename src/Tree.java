public class Tree {
    public Node root;

    public Tree() {
        this.root = null;
    }

    public void inserir(int v) {
        Node novo = new Node(v);
        if (root == null) {
            root = novo;
            return;
        }
        Node atual = root;
        Node anterior = null;
        while (atual != null) {
            anterior = atual;
            if (v < atual.value) {
                atual = atual.left;
            } else if (v > atual.value) {
                atual = atual.right;
            } else {
                System.out.println("Erro: O valor " + v + " já existe na árvore.");
                return;
            }
        }
        if (v < anterior.value) {
            anterior.left = novo;
        } else {
            anterior.right = novo;
        }
        novo.parent = anterior;
    }

    public Node buscar(int v) {
        Node atual = root;
        while (atual != null) {
            if (v == atual.value) {
                return atual;
            } else if (v < atual.value) {
                atual = atual.left;
            } else {
                atual = atual.right;
            }
        }
        return null;
    }


    public int getAltura(Node no) {
        if (no == null) {
            return -1;
        }
        int alturaEsquerda = getAltura(no.left);
        int alturaDireita = getAltura(no.right);
        return 1 + Math.max(alturaEsquerda, alturaDireita);
    }


    public int getNivel(Node no) {
        if (no == null) {
            return -1;
        }
        int nivel = 0;
        Node atual = no;
        while (atual.parent != null) {
            atual = atual.parent;
            nivel++;
        }
        return nivel;
    }

    public int getGrau(Node no) {
        if (no == null) {
            return -1;
        }
        int grau = 0;
        if (no.left != null) {
            grau++;
        }
        if (no.right != null) {
            grau++;
        }
        return grau;
    }

    public int getGrauMaximo() {
        return getGrauMaximoRecursivo(this.root);
    }

    private int getGrauMaximoRecursivo(Node no) {
        if (no == null) {
            return 0;
        }
        int grauNo = getGrau(no);
        int maxGrauEsquerda = getGrauMaximoRecursivo(no.left);
        int maxGrauDireita = getGrauMaximoRecursivo(no.right);
        return Math.max(grauNo, Math.max(maxGrauEsquerda, maxGrauDireita));
    }

    public Tree getSubArvore(Node no) {
        if (no == null) {
            return null;
        }
        Tree subarvore = new Tree();
        subarvore.root = no;

        no.parent = null;
        return subarvore;
    }

    public boolean isEstritamenteBinaria() {
        return isEstritamenteBinariaRecursivo(this.root);
    }

    private boolean isEstritamenteBinariaRecursivo(Node no) {

        if (no == null || (no.left == null && no.right == null)) {
            return true;
        }

        if (no.left != null && no.right != null) {
            return isEstritamenteBinariaRecursivo(no.left) && isEstritamenteBinariaRecursivo(no.right);
        }

        return false;
    }
}