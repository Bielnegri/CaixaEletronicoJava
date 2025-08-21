import java.util.Scanner;

public class Saque {
    public Banco B;
    public Estatisticas E;
    public Scanner sc = new Scanner(System.in);

    public Saque(Banco b, Estatisticas e){
        this.B = b;
        this.E = e;
    }

    public void CarregaNotas(){
		int novoCaixa[][] = {{100,100,100,100,100,100,100}, {2,5,10,20,50,100,200}};
		B.caixa = novoCaixa;
	}

	public void RetiraNotas(){
		int banco = 0;
		int saque = 0;
		
		banco = EscolhaBanco();
		saque = RealizarSaque();
		E.CalcularEstatisticas(banco, saque);
		saque = EscolherSaque(saque);
		ContabilizarSaque(saque);
		System.out.println("Saque realizado com sucesso!");
	}

	public int EscolhaBanco(){
		int banco = 0;
		int aux = 0;

		while(aux !=1){
			System.out.println("Escolha o banco para saque: \n1-Banco do Brasil \n2-Santander \n3-Itaú \n4-Caixa");
			banco = sc.nextInt();
			if(banco < 1 || banco > 4){
				System.out.println("Valor Inválido");
				aux = 0;
			}
			else{
				banco = banco - 1;
				B.bancos[banco][4]++;
				aux = 1;
			}
		}
		return banco;
	}

	public int RealizarSaque(){
		int saque = 0;
		int aux = 0;
		int restoTeste = 0;
		int saqueTeste = 0;
		int qtdTeste = 0;

		while(aux !=1){
			System.out.println("Insira o valor para saque: ");
			saque = sc.nextInt();
			saqueTeste = saque;
			for(int i = 0; i < 7; i++){
				qtdTeste = saqueTeste / B.caixa[1][6 - i];
				restoTeste = saqueTeste - (qtdTeste * B.caixa[1][6 - i]);
				if(restoTeste == 1 || restoTeste == 3){
					qtdTeste--;
				}
				if(B.caixa[0][6 - i] - qtdTeste < 0){
					qtdTeste = B.caixa[0][6 - i];
				}
				saqueTeste = saqueTeste - (qtdTeste * B.caixa[1][6 - i]);
			}
			if(saque > B.valorTotal){
				System.out.println("Excedeu o limite do caixa!");
				aux = 0;
			}
			else if(saque <= 0){
				System.out.println("O saque deve ser maior do que 0!");
				aux = 0;
			}
			else if(saque == 1 || saque == 3){
				System.out.println("Não é possível sacar esse valor!");
				aux = 0;
			}
			else if(saqueTeste > 0 && saqueTeste != 1 && saqueTeste != 3){
				System.out.println("Não é possível sacar esse valor!");
				aux = 0;
			}
			else{
				aux = 1;
			}
		}
		return saque;
	}

	public int EscolherSaque(int saque){
		int aux = 0;
		int escolha = 0;

		if(saque - 20 != 1 && saque - 20 != 3 && saque - 20 > 0){
			while  (aux !=1){
				System.out.println("Deseja escolher a quantidade de notas? \n1-Sim \n2-Não");
				escolha = sc.nextInt();
				if(escolha < 1 || escolha > 2){
					System.out.println("Valor Inválido!");
						aux = 0;
				}
				else if(escolha == 1){
					while(aux !=1){
						System.out.println("Escolha uma das opções: \n1-1x20 \n2-2x10");
						escolha = sc.nextInt();
						if(escolha == 1){
							B.caixa[0][3] = B.caixa[0][3] - 1;
							aux = 1;
						}
						else if(escolha == 2){
							B.caixa[0][2] = B.caixa[0][2] - 2;
							aux = 1;
						}
						else{
							System.out.println("Valor Inválido!");
							aux = 0;
						}
					}
					saque = saque - 20;
				}
				else{
					aux = 1;
				}
			}
			aux = 0;
		}
		return saque;
	}

	public void ContabilizarSaque(int saque){
		int qtdNotas = 0;
		int resto = 0;

		for(int i = 0; i < 7; i++){
			qtdNotas = saque/B.caixa[1][6 - i];
			resto = saque - (qtdNotas * B.caixa[1][6 - i]);
			if(resto == 1 || resto == 3){
				qtdNotas--;
			}
			if(B.caixa[0][6 - i] - qtdNotas < 0){
				qtdNotas = B.caixa[0][6 - i];
			}
			saque = saque - (qtdNotas * B.caixa[1][6 - i]);
			B.caixa[0][6-i] = B.caixa[0][6-i] - qtdNotas;
		}

	}
}
