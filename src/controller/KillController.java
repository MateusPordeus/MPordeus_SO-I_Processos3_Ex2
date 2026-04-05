package controller;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class KillController {

	public KillController() {
		super();
	}

	private String os() {
		String sistema = System.getProperty("os.name");
		return sistema;
	}

	public void listaProcessos() {
		
		String sistema = os();
		String proc = ("");
		String norma = ("");

		if (sistema.contains("Windows")) {
			System.out.println(sistema);
			proc = ("TASKLIST /FO TABLE");
			norma = ("CP850");
		} else {
			proc = ("ps -ef");
			norma = ("ISO-8859-1");
		}

		String[] procArr = proc.split(" ");

		try {
			Process p = Runtime.getRuntime().exec(procArr);
			InputStream fluxo = p.getInputStream();
			InputStreamReader leitor = new InputStreamReader(fluxo, norma);
			BufferedReader buffer = new BufferedReader(leitor);
			String linha;
			
			 while ((linha = buffer.readLine()) != null) { 
				 System.out.println(linha);
			 }
			 
			buffer.close();
			leitor.close();
			fluxo.close();
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
		
	}

	public void mataPID(String pid) {
		String sistema = os();
		String proc = ("");
		StringBuffer buffer = new StringBuffer();
		int verifPid = 0;

		if (sistema.contains("Windows")) {
			System.out.println(sistema);
			proc = ("TASKKILL /PID");
		} else {
			proc = ("kill -9 ");
		}
		
		try {
			verifPid = Integer.parseInt(pid);
			buffer.append(proc);
			buffer.append(" ");
			buffer.append(verifPid);
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
			
		String matar = buffer.toString();
		callProcess(matar);
		
	}

	public void mataNome(String nome) {
		
		String sistema = os();
		String proc = ("");
		StringBuffer buffer = new StringBuffer();

		if (sistema.contains("Windows")) {
			System.out.println(sistema);
			proc = ("TASKKILL /IM");
		} else {
			proc = ("pkill -f");
		}
		
		try {
			buffer.append(proc);
			buffer.append(" ");
			buffer.append(nome);
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
			
		String matar = buffer.toString();
		callProcess(matar);
		
	}
	
	public void callProcess(String proc) {
		String[] procArr = proc.split(" ");
		try {
			Runtime.getRuntime().exec(procArr);
		}catch(Exception e) {
			String msg = e.getMessage();
			if(msg.contains("740")) {
				StringBuffer buffer = new StringBuffer();
				buffer.append("cmd /c");
				buffer.append(" ");
				buffer.append(proc);
				try {
					String[] procArrCred = buffer.toString().split(" ");
					Runtime.getRuntime().exec(procArrCred);
				}catch(Exception e1) {
					System.err.println(e1.getMessage());
				}
			} else {
				System.err.println(msg);
			}
		}
	}

}
