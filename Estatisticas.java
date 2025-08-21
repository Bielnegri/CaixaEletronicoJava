import java.io.bufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Estatisticas {
    public Banco B;
    
    public Estatisticas(Banco b){
        this.B = b;
    }

    public void CalcularEstatisticas(int banco, int saque){
		for(int i = 0; i < 4; i++){
			switch (i) {
				case 0:
					if(B.bancos[banco][i] == 0){
						B.bancos[banco][i] = saque;
					}
					else if(saque > B.bancos[banco][i]){
						B.bancos[banco][i] = saque;
					}
					break;
				case 1:
					if(B.bancos[banco][i] == 0){
						B.bancos[banco][i] = saque;
					}
					else if(saque < B.bancos[banco][i]){
						B.bancos[banco][i] = saque;
					}
					break;
				case 3:
					B.bancos[banco][i] = B.bancos[banco][i] + saque;
					break;
			}
		}
		B.bancos[banco][2] = B.bancos[banco][3] / B.bancos[banco][4];
	}

	public void GravarEstatisticas() throws IOException{
		String nomeBancos[] = new String[] {"Banco do Brasil", "Santander", "Itaú", "Caixa"};
		String file = "Resumo.txt";
		BufferedWriter gravador = new BufferedWriter(new FileWriter(file));

		for(int i = 0; i < 4; i++){
			gravador.write(nomeBancos[i]);
			gravador.newLine();
			for(int j = 0; j < 5; j++){
				switch (j) {
					case 0:
						gravador.write("Maior Saque");
						gravador.newLine();
						gravador.write(Integer.toString(B.bancos[i][j]));
						gravador.newLine();
						break;
					case 1:
						gravador.write("Menor Saque");
						gravador.newLine();
						gravador.write(Integer.toString(B.bancos[i][j]));
						gravador.newLine();
						break;
					case 2:
						gravador.write("Média dos Saques");
						gravador.newLine();
						gravador.write(Integer.toString(B.bancos[i][j]));
						gravador.newLine();
						break;
					case 3:
						gravador.write("Total dos Saques");
						gravador.newLine();
						gravador.write(Integer.toString(B.bancos[i][j]));
						gravador.newLine();
						break;
					case 4:
						gravador.write("Quantidade de Saques");
						gravador.newLine();
						gravador.write(Integer.toString(B.bancos[i][j]));
						gravador.newLine();
						break;
				}
			}
		}
		gravador.close();
	}

    public void MostrarEstatisticas() throws IOException{
		String nomeBanco;
		String nomeNotas[] = new String[] {"R$2", "R$5", "R$10", "R$20", "R$50", "R$100", "R$200"};
		GravarEstatisticas();
		String file = "Resumo.txt";
		BufferedReader leitor = new BufferedReader(new FileReader(file));
		
		for(int i = 0; i < 4; i++){
			nomeBanco = leitor.readLine();
			System.out.println(nomeBanco);
			for(int j = 0; j < 5; j++){
				switch (j) {
					case 0:
						System.out.print(leitor.readLine() + ": ");
						B.bancos[i][j] = Integer.parseInt(leitor.readLine());
						System.out.println(B.bancos[i][j]);
						break;
					case 1:
						System.out.print(leitor.readLine() + ": ");
						B.bancos[i][j] = Integer.parseInt(leitor.readLine());
						System.out.println(B.bancos[i][j]);
						break;
					case 2:
						System.out.print(leitor.readLine() + ": ");
						B.bancos[i][j] = Integer.parseInt(leitor.readLine());
						System.out.println(B.bancos[i][j]);
						break;
					case 3:
						System.out.print(leitor.readLine() + ": ");
						B.bancos[i][j] = Integer.parseInt(leitor.readLine());
						System.out.println(B.bancos[i][j]);
						break;
					case 4:
						System.out.print(leitor.readLine() + ": ");
						B.bancos[i][j] = Integer.parseInt(leitor.readLine());
						System.out.println(B.bancos[i][j]);
						break;
				}
			}
			System.out.println("");
		}
		leitor.close();

		System.out.println("Quantidade de notas restantes: ");
		for(int i = 0; i < 7; i++){
			System.out.println(nomeNotas[i] + ": " + B.caixa[0][i]);
		}
	}
}
