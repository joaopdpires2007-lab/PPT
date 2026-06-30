import java.util.Random;
import java.util.Scanner;

public class PPT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Bem-vindo ao Pedra, Papel ou Tesoura. \nComo gostavas de jogar:\n 1 - partida rápida;\n 2 - melhor de três;\n 3 - melhor de cinco;");
        int answer = sc.nextInt();
        while (!isValid(answer, 1, 3)) {
            System.out.println("Tens de escolher entre 1 e 3.");
            answer = sc.nextInt();
        }
        playGame(answer, sc);
    }

    public static Tipo generate() {
        Random r = new Random();
        return Tipo.values()[r.nextInt(2)];
    }

    public static boolean isValid(int input, int first, int end) {
        return (input >= first && input <= end);
    }

    public static void playGame(int mode, Scanner sc) {
        switch (mode) {
            case 1:
                jogo(sc);
                break;
            case 2: 
                int countPl = 0;
                int countCpu = 0;
                while (countPl < 2 || countCpu < 2) {
                    int game = jogo(sc);
                    if (game == 1) countPl++;
                    if (game == -1) countCpu++;
                }
                System.out.println("Resultado do jogo:\nPlayer " + countPl + " - " + countCpu + " CPU");
                break;
            case 3:
                int pointsPl = 0;
                int pointsCpu = 0;
                while (pointsPl < 3 || pointsCpu < 3) {
                    int game = jogo(sc);
                    if (game == 1) pointsPl++;
                    if (game == -1) pointsCpu++;
                }
                System.out.println("Resultado do jogo:\nPlayer " + pointsPl + " - " + pointsCpu + " CPU");
                break;
            default:
                System.out.println("Impossível.");
        }
    }

    /**
     * Se o jogador vencer, escreve "venceste". Senão, "perdeste". Se empatar, "empatado!"
     * Com certeza há uma melhor maneira de fazer isto sem esta lista infinita de if's.
     */
    public static int whoWin(Tipo pl, Tipo cpu) {
        if (pl == Tipo.PEDRA && cpu == Tipo.PAPEL) {
            System.out.println("Perdeste!");
            return -1;
        }
        if (pl == Tipo.PEDRA && cpu == Tipo.TESOURA) {
            System.out.println("Venceste!");
            return 1;
        }
        if (pl == Tipo.PAPEL && cpu == Tipo.PEDRA) {
            System.out.println("Venceste!");
            return 1;
        }
        if (pl == Tipo.PAPEL && cpu == Tipo.TESOURA) {
            System.out.println("Perdeste!");
            return -1;
        }
        if (pl == Tipo.TESOURA && cpu == Tipo.PAPEL) {
            System.out.println("Venceste!");
            return 1;    
        }
        if (pl == Tipo.TESOURA && cpu == Tipo.PEDRA) {
            System.out.println("Perdeste!");
            return -1;
        }
        return 0;
    }

    public static int jogo(Scanner sc) {
        System.out.println("Pedra, papel ou tesoura...\nJogada: (1-Pedra; 2-Papel; 3-Tesoura) ");
        int opcao = sc.nextInt();
        while (!isValid(opcao, 1, 3)) {
            System.out.println("Tens de escolher entre 1 e 3: ");
            opcao = sc.nextInt();
        }
        Tipo jogada = Tipo.values()[opcao-1];
        Tipo cpu = generate();
        System.out.println("Player: " + jogada + "\nCPU: " + cpu);
        return whoWin(jogada, cpu);
    }
}