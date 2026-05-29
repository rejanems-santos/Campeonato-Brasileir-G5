import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class LeitorCSV {

    public static List<Map<String, String>> lerCsv(String caminhoArquivo) {
        List<Map<String, String>> dados = new ArrayList<>();

        try {
            // Lê todas as linhas do arquivo
            List<String> linhas = Files.readAllLines(Path.of(caminhoArquivo));

            if (linhas.isEmpty()) return dados;

            // A primeira linha contém os cabeçalhos
            String[] cabecalhos = quebrarLinha(linhas.get(0));

            // Itera a partir da segunda linha (índice 1)
            for (int i = 1; i < linhas.size(); i++) {
                String[] valores = quebrarLinha(linhas.get(i));
                Map<String, String> linhaMap = new HashMap<>();

                for (int j = 0; j < cabecalhos.length && j < valores.length; j++) {
                    // Remove aspas que possam vir do CSV e remove espaços extras
                    String chave = cabecalhos[j].replace("\"", "").trim();
                    String valor = valores[j].replace("\"", "").trim();
                    linhaMap.put(chave, valor);
                }
                dados.add(linhaMap);
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo " + caminhoArquivo + ": " + e.getMessage());
        }

        return dados;
    }

    // Metodo com Regex para ignorar vírgulas que estão dentro de aspas
    private static String[] quebrarLinha(String linha) {
        return linha.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
    }
}
