package view;

import controller.KillController;
import java.util.Scanner;

import javax.swing.JOptionPane;

public class Main {

	public static void main(String[] args) {
		KillController kc = new KillController();
		Scanner ler = new Scanner(System.in);

		int opc = 0;
		do {
			opc = Integer.parseInt(JOptionPane.showInputDialog("Escolha uma opção: \n" + "1 - Listar Processos  \n"
					+ "2 - Matar por PID \n" + "3 - Matar por Nome\n" + "9 - Finalizar"));

			switch (opc) {
			case 1:
				kc.listaProcessos();
				break;

			case 2:
				System.out.print("Digite o PID: ");
				String pid = ler.next();
				kc.mataPID(pid);
				break;

			case 3:
				System.out.print("Digite o Nome: ");
				String nome = ler.next();
				kc.mataNome(nome);
				break;

			case 9:
				System.out.println("Processo finalizado!");
				break;

			default:
				System.out.println("Inválido!");
			}

		} while (opc != 9);

		ler.close();
	}

}
