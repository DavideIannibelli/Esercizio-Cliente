package Cliente;

public class ClienteTest {

	public static void main(String[] args) {

		Cliente mioCliente = new Cliente(); //assegno un nome all'oggetto di tipo cliente
		// inizializzazione dei campi dell'istanza
		mioCliente.codiceID=123;
		mioCliente.esistente=false;
		mioCliente.totale=12.50F;
		System.out.println("== Benvenuto in VestinJava ==");
		mioCliente.displayInfoCliente();
	}
}