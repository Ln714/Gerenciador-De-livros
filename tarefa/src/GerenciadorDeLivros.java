import java.util.Scanner;

public class GerenciadorDeLivros {
    //Crud ->
    //C -> Crear > metodos > acoes > retornos
    //R -> READ > leituraas > acoes > retornos
    //U -> UPDATE > Atualizar > metodos > acoes > retornos
    //D -> DELETE > METODO > ACOES > RETORNO
    Scanner sc = new Scanner(System.in);
    String[] livros = new String[10];

    public void CadastrarLivros() {

        System.out.print("Informe o nome do Livro: ");
        String nomeInformado = sc.next();

        livros[0] = nomeInformado;

        System.out.println("Livro cadastrado com sucesso!");

    }

    public void listarLivros() {
        for (String nome : livros) {
            System.out.println(nome);
        }


    }
    public void atualizarLivros (){
        System.out.print("\nQual livro quer atualizar: ");
        int listaDeLivros = sc.nextInt();

        for (int i = 0; i < listaDeLivros; i++) {
            listaDeLivros[i];
        }


    }

    public void removerLivros() {





    }
}
