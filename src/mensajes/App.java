package mensajes;

public class App {
	
	public static void main(String[] args) {
		mostrarMensaje();
		despedirse();
	}
	static void mostrarMensaje() {
		System.out.println("Sistema listo para operar - modo depuración activo");
	}
	static void despedirse() {
		System.out.println("Hasta pronto");
	}
}
