public class Principal {

    public static void main(String[] args) {

        System.out.println("Olá Mundo!");
        String nome = "Ariel";

        System.out.println(nome);

        nome = "Genoveva";
        System.out.println(nome);

        int idade = 19;
        System.out.println(idade);

        Double salario = 1000.00;
        System.out.println(salario);

        boolean ativo = true;
        ativo = false;
        System.out.println(ativo);

        // comentario de uma linha

        /*
        comentario de
        multiplas
        linhas
         */


        /*
        decisão
	- if
	    if (CONDICAO LOGICA){
	    }
	    <
	    >
	    <=
	    >=
	    ==  IGUAL
	    !=  DIFERENTE
	    !   NEGAÇÃO
	    equals() IGUALDADE EM VARIAVEIS DO TIPO STRING

	    if (idade < 18){
	        menor
	    } else if (idade == 24) {
	        decisão
	    } else {
	        adulto
	    }

	- switch case
	    switch (idade){
	        case 0:
	            RN
	            break;
	        case 1 :
	            1 ano
	            break;
	        default:
	            outros
	            break;
	    }
	*/
//        if (nome == "Genoveva") --- NAO PODE SER ASSIM
        if (nome.equals("Genoveva")) {
            System.out.println("é a genoveva");
        }



        /*
repetição
	- for
	- while
	- do while
	*/

        for (int i = 1; i <= 300; i++){
            /*                + adicao
                - subtracao
                * multiplicacao
                / divisao
                % resto da divisao             */
            if (i % 4 == 0){
                System.out.println("pim");
            } else {
                System.out.println(i);
            }

            if (i % 2 == 0){
                System.out.println("par");
            } else {
                System.out.println("impare");
            }
        }
        /*
variáveis
	- int
	- float
	- String
	- boolean
	* array

subrotinas
	- function (tipo)
	- procedure (sem retorno) void

caseSensiteve
Void  <>  void


         */
    }
}