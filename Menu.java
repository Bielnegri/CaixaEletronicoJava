import java.io.IOException;
import java.util.Scanner;

public class Menu {
    public Banco b = new Banco();
    public Scanner sc = new Scanner(System.in);

    public void Start() throws IOException{
		int escolha = 0, aux = 0, ctd = 0;
		Estatisticas e = new Estatisticas(b);
        Saque s = new Saque(b, e);
		
		while(escolha != 9) {
			System.out.println("Escolha uma opção: \n 1-Carregar Notas \n 2-Retira Notas \n 3-Estatísticas \n 9-Finaliza");
			escolha = sc.nextInt();
			switch (escolha) {
				case 1:
					if(aux != 1){
						s.CarregaNotas();
						System.out.println("Notas Carregadas!");
						aux = 1;
					}
					else{
						System.out.println("Não é possível carregar novamente!");
					}
					break;
				case 2:
					if(ctd >= 100 || b.valorTotal == 0){
						System.out.println("Não é possível realizar mais saques!");
					}
					else{
						s.RetiraNotas();
						ctd++;
					}
					break;
				case 3:
					e.MostrarEstatisticas();
					break;
				case 9:
					System.out.println("Programa finalizado!");
					break;
				default:
					System.out.println("Valor Inválido!");
					break;
			}
			b.valorTotal = 0;
			for(int i = 0; i < 7; i++){
				b.valorTotal = b.valorTotal + b.caixa[0][i] * b.caixa[1][i];
			}
		}
		sc.close();
	}
}
