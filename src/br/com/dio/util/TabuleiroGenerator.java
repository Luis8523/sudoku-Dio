import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class TabuleiroGenerator {

    public static String gerarTabuleiro(int quantidadeNumeros) {
        StringBuilder argumentos = new StringBuilder();
        Random random = new Random();
        Set<String> posicoesUsadas = new HashSet<>();

        int adicionados = 0;
        while (adicionados < quantidadeNumeros) {
            int linha = random.nextInt(9);
            int coluna = random.nextInt(9);
            int valor = random.nextInt(9) + 1;
            boolean fixo = true;

            String posicao = coluna + "," + linha;
            if (!posicoesUsadas.contains(posicao)) {
                posicoesUsadas.add(posicao);
                argumentos.append(String.format("%s;%d,%b ", posicao, valor, fixo));
                adicionados++;
            }
        }

        return argumentos.toString().trim();
    }
}