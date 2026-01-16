package projetopizzaria;
import java.lang.Thread;
public class teste {

	public static void main(String[] args) throws InterruptedException {
		bdados bd = new bdados();
		while(true) {

		bd.conectar();
		if(bd.estaConectado()) {
			System.out.println("Ok");
		}else {
			System.out.println("Banco está com problema");
		}
		Thread.sleep(4000);
	}
	}
}