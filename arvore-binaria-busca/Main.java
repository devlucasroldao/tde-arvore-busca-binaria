public class Main {
    public static void main(String[] args) {
        ArvoreBinariaBusca arvore = new ArvoreBinariaBusca();

        int[] valores = {50, 30, 70, 20, 40, 60, 80, 35, 45};
        for (int v : valores) {
            arvore.inserir(v);
        }

        System.out.print("Em ordem: ");
        arvore.imprimirEmOrdem();
        System.out.print("Pre-ordem: ");
        arvore.imprimirPreOrdem();
        System.out.print("Pos-ordem: ");
        arvore.imprimirPosOrdem();

        System.out.println("Altura: " + arvore.altura());
        System.out.println("Total de nos: " + arvore.contarNos());
        System.out.println("Total de folhas: " + arvore.contarFolhas());

        System.out.println("Buscar 40: " + arvore.buscar(40));
        System.out.println("Buscar 99: " + arvore.buscar(99));
        System.out.println("Profundidade do 45: " + arvore.profundidadeNo(45));
        System.out.println("Profundidade do 99: " + arvore.profundidadeNo(99));

        System.out.println();
        System.out.println("Removendo 20 (folha)");
        arvore.remover(20);
        System.out.println("Removendo 30 (um filho)");
        arvore.remover(30);
        System.out.println("Removendo 70 (dois filhos)");
        arvore.remover(70);
        System.out.println("Removendo 50 (raiz)");
        arvore.remover(50);

        System.out.print("Em ordem: ");
        arvore.imprimirEmOrdem();
        System.out.print("Pre-ordem: ");
        arvore.imprimirPreOrdem();
        System.out.print("Pos-ordem: ");
        arvore.imprimirPosOrdem();

        System.out.println("Altura: " + arvore.altura());
        System.out.println("Total de nos: " + arvore.contarNos());
        System.out.println("Total de folhas: " + arvore.contarFolhas());
        System.out.println("Buscar 30: " + arvore.buscar(30));
    }
}
