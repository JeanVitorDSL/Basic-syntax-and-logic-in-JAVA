import java.util.Scanner;

public class Loopcompedido {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        boolean executarNovamente = true;

        do {
            System.out.println("Coloque o numero do loop: ");
            int totalLoops = leitor.nextInt();

            System.out.println("Ok, vamos executar o loop " + totalLoops + " vezes");

            for (int i = 1; i <= totalLoops; i++) {
                System.out.println("i = " + i);
            }

            System.out.println("------------");
            System.out.println("Quer executar novamente?(Sim/Nao): ");

            String reposta = leitor.next();

            switch (reposta.toUpperCase()) {

                case "SIM":
                    System.out.println("Executando novamente...");
                    try {
                        char[] animacao = {'|', '/', '-', '\\'};
                        long startTime = System.currentTimeMillis();
                        int animIndex = 0;

                        while (System.currentTimeMillis() - startTime < 1500) {
                            System.out.print("\rCarregando... " + animacao[animIndex]);
                            Thread.sleep(150);
                            animIndex = (animIndex + 1) % animacao.length;
                        }

                        System.out.print("\r                       \r");

                    } catch (InterruptedException e) {
                        // O try-catch é obrigatório para Thread.sleep
                    }
                    break;

                case "NAO":
                    executarNovamente = false;
                    break;

                default:
                    System.out.println("Você digitou uma tecla errado, por favor digite certo!");
                    executarNovamente = false;
                    break;
            }

        } while (executarNovamente);

        System.out.println("Finalizando programa");
        leitor.close();
    }
}