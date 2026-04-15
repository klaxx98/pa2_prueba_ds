import com.edu.uce.negocio.Pedido;
import com.edu.uce.negocio.PedidoService;

public class App {
    public static void main(String[] args) throws Exception {
        
        Pedido pedido = new Pedido("David Salazar", "Coca Cola", 10.0, "dasalazari@uce.edu.ec", "0999999999");
        PedidoService ps = new PedidoService();
        ps.registrar(pedido);

        Pedido pedido2 = new Pedido("David Salazar", "Coca Cola", 120.0, "dasalazari@uce.edu.ec", "0999999999");
        ps.registrar(pedido2);

        Pedido pedido3 = new Pedido("David Salazar", "Coca Cola", 70.0, "dasalazari@uce.edu.ec", "0999999999");
        ps.registrar(pedido3);


    }
}
