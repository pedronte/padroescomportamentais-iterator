import java.util.Iterator;

public class Gerenciador {
    public static Integer contarProdutosAtivosPedido(Pedido pedido) {
        int quantidade = 0;
        for (Produto produto : pedido) {
            if (produto.isAtivo()) {
                quantidade++;
            }
        }
        return quantidade;
    }

    public static Integer contarTotalProdutosPedido(Pedido pedido) {
        int quantidade = 0;
        for (Iterator a = pedido.iterator(); a.hasNext(); ) {
            quantidade++;
            a.next();
        }
        return quantidade;
    }
}
