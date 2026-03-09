package edu.daw.tema2.GIT_ESTUDIAR;

import java.util.Random;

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
	
	public int aleatorio(int numeroMaximo){
		Random r = new Random();
		int aleatorio = r.nextInt(numeroMaximo);
		return aleatorio;
	}
	
	private void addNota(String[] notas, String nota) {
	    if (notas[1] == null || notas[2] == null) {
	        for (int i = 0; i < notas.length; i++) {
	            if (notas[i] == null) {
	                notas[i] = nota;
	                return;
	            }
	        }
	    } else {
	        String aux = notas[1];
	        notas[1] = nota;
	        notas[2] = aux;
	    }
	}
	
	public void addNotaSalida(String nota) {
	    addNota(notasSalida, nota);
	}

	public void addNotaCorazon(String nota) {
	    addNota(notasCorazon, nota);
	}

	public void addNotaBase(String nota) {
	    addNota(notasBase, nota);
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