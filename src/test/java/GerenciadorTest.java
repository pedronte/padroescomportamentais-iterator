import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GerenciadorTest {
    @Test
    void deveContarProdutosAtivosPedido() {
        Pedido pedido = new Pedido(
                new Produto("Bolo", true),
                new Produto("Biscoito", true),
                new Produto("Café", false),
                new Produto("Chocolate", true)
        );
        assertEquals(3, Gerenciador.contarProdutosAtivosPedido(pedido));
    }

    @Test
    void deveContarTotalAlunosCurso() {
        Pedido pedido = new Pedido(
                new Produto("Bolo", true),
                new Produto("Biscoito", true),
                new Produto("Café", false),
                new Produto("Chocolate", true)
        );
        assertEquals(4, Gerenciador.contarTotalProdutosPedido(pedido));
    }
}
