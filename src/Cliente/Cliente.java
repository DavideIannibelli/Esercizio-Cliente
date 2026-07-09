package Cliente;

public class Cliente {
	public int codiceID;
	public boolean esistente;
	public float totale;
	
	public void displayInfoCliente() {
		System.out.println("Il Suo Codice cliente è: "+codiceID);
		System.out.println("Cliente preesistente: " + esistente);
		System.out.println("Totale degli acquisti effettuati: "+ totale + " €");
	}
}