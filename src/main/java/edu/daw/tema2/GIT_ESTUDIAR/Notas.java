package edu.daw.tema2.GIT_ESTUDIAR;

public class Notas {

	private String[] notasSalida;
	private String[] notasCorazon;
	private String[] notasBase;
	
	public Notas (String notaSalida, String notaCorazon, String notaBase) {
		notasSalida = new String[3];
		notasCorazon = new String[3];
		notasBase = new String[3];
		notasSalida[0] = notaSalida;
		notasCorazon[0] = notaCorazon;
		notasBase[0] = notaBase;
	}

	public String[] getNotasSalida() {
		return notasSalida;
	}

	public void setNotasSalida(String[] notasSalida) {
		this.notasSalida = notasSalida;
	}

	public String[] getNotasCorazon() {
		return notasCorazon;
	}

	public void setNotasCorazon(String[] notasCorazon) {
		this.notasCorazon = notasCorazon;
	}

	public String[] getNotasBase() {
		return notasBase;
	}

	public void setNotasBase(String[] notasBase) {
		this.notasBase = notasBase;
	}
	
	public void addNotaSalida(String notaSalida) {
		if (notasSalida[1] == null || notasSalida[2] == null) {			
			for (int i = 0; i < notasSalida.length; i++) {
				if(notasSalida[i] == null) {
					notasSalida[i] = notaSalida;
				}
			}
		} else {
			String aux = notasSalida[1];
			notasSalida[1] = notaSalida;
			notasSalida[2] = aux;
		}
	}
	
	public void addNotaCorazon(String notaCorazon) {
		if (notasCorazon[1] == null || notasCorazon[2] == null) {			
			for (int i = 0; i < notasCorazon.length; i++) {
				if(notasCorazon[i] == null) {
					notasCorazon[i] = notaCorazon;
				}
			}
		} else {
			String aux = notasCorazon[1];
			notasCorazon[1] = notaCorazon;
			notasCorazon[2] = aux;
		}
	}
	
	public void addNotaBase(String notaBase) {
		if (notasBase[1] == null || notasBase[2] == null) {			
			for (int i = 0; i < notasBase.length; i++) {
				if(notasBase[i] == null) {
					notasBase[i] = notaBase;
				}
			}
		} else {
			String aux = notasBase[1];
			notasBase[1] = notaBase;
			notasBase[2] = aux;
		}
	}
	
	@Override
	public String toString() {
		StringBuilder notas = new StringBuilder("");
		for (int i = 0; i < notasSalida.length; i++) {
			if(i == 0) {
				notas.append("Notas dela Salida: ");
			}
			notas.append(notasSalida[i] + " ");
		}
		notas.append("\n");
		
		for (int i = 0; i < notasCorazon.length; i++) {
			if(i == 0) {
				notas.append("Notas del Corazón: ");
			}
			notas.append(notasCorazon[i] + " ");
		}
		
		notas.append("\n");
		
		for (int i = 0; i < notasBase.length; i++) {
			if(i == 0) {
				notas.append("Notas de la Base: ");
			}
			notas.append(notasBase[i] + " ");
		}
		
		return notas.toString();
	}
	
	
}