package estructuras;

public class Pila {
	
	private String[] array; //Array que sustenta la pila.
	private int tamanioInicial; //Tamaño inicial del array.
	private int fin;
	private final String[] malsonantes= {"CULO","CACA","PEDO","PIS","PIS "};
	
	/**
	 * Constructor de una Pila
	 * @param tamanioInicial Espacio que tendrá inicialmente el array que usaremos. Cuando la pila
	 * esté a punto de llenarse se añadirán "tamanioInicial" posicionex extra al array.
	 * Cuando decrezca se redimensionará el array a "tamañoInicial" posiciones menos.
	 */
	
	public Pila(int tamanioInicial) {
		this.tamanioInicial = tamanioInicial;
		array = new String[tamanioInicial];
		fin = 0; // Al crear una pila, está vacía, y su fin es = 0.
	}
	
	/**
	 * Inserta en la pila un String
	 * @param s String a introducir.
	 * @throws Exception 
	 */
	
	public void push(String s) throws Exception {
		if(esMalsonante(s))
			throw new Exception("No se admiten palabras malsonantes.");
		if(!estaLlena()) {
			array[fin] = s;
			fin++; //Se incrementa el valor del puntero al final de la cola.
			Depurador.imprimirTraza("Pila con espacio disponible");
			Depurador.imprimirTraza("Se mete " + s + " en la pila.");
			Depurador.imprimirTraza("Estado de la pila: "+this.toString());
			Depurador.imprimirTraza("Valor del puntero " + fin);
			
		}
		else {
			Depurador.imprimirTraza("Pila llena. Se amplía su tamaño.");
			String[] arrayMayor=new String[array.length+tamanioInicial];
			clonar(array,arrayMayor);
			array=arrayMayor;
			Depurador.imprimirTraza("Se mete "+s+" en la pila.");
			array[fin]=s;
			Depurador.imprimirTraza("Estado de la cola: "+this.toString());
		}
	}
	
	public String pop() throws Exception {
		
		if (fin == 0) {
			Exception e=new Exception("Se está intentando desenpilar de una pila vacía.");
			throw e;
		}
		else {
			fin--; //Se disminuye el valor del puntero al final de la cola.
			Depurador.imprimirTraza("Valor del puntero fin " + fin);
			Depurador.imprimirTraza("Se saca un elemento de la pila");
			
			String resultado = array[fin];
			Depurador.imprimirTraza("Se comprime el array");
			for (int i = 0; i < array.length - 1; i++)
				array[i] = array[i + 1];
			if (fin < array.length - tamanioInicial) {
				Depurador.imprimirTraza("Se libera espacio en memoria");
				String[] arrayMenor = new String[array.length - tamanioInicial];
				arrayMenor = clonar(array, arrayMenor);
				array = arrayMenor;
			}
			Depurador.imprimirTraza("Estado de la cola " + this.toString());
			array[fin] = null;
			return resultado;
		} 
	}
	
	public String toString() {
		String cadena="{";
		for(int i=0;i<array.length;i++) {
			cadena+=array[i];
			if(i<array.length-1)
				cadena+=",";
		}
		cadena+="}";
		return cadena;
	}
	
	private boolean estaLlena() {
		if(fin ==this.tamanioInicial)
			return true;
		else
			return false;			
	}
	
	private String[] clonar(String[] origen,String[] destino) {
		Depurador.imprimirTraza("Se clona origen (ID del objeto='"+origen+"') en destino (ID del objeto='"+destino+"'");
		int menorTamanio;
		if(origen.length<destino.length)
			menorTamanio=origen.length;
		else
			menorTamanio=destino.length;
		//Suponemos que el origen es más pequeño que el destino
		for(int i=0;i<menorTamanio;i++)
			destino[i]=origen[i];
		return destino;
	}
	
	private boolean esMalsonante(String palabra) {
		boolean esMalsonante=false;
		for(int i=0;i<this.malsonantes.length;i++)
			if(palabra.toUpperCase().equals(malsonantes[i])) {
				//No puedo usar == para comparar Strings.
				esMalsonante=true;
				break;
			}
		return esMalsonante;
	}
}
