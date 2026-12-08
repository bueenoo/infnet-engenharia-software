package br.edu.infnet.uanderson.exercicio08;

import br.edu.infnet.uanderson.comum.Endereco;
import br.edu.infnet.uanderson.exercicio07.DestinoInvalidoException;
import br.edu.infnet.uanderson.exercicio07.Pedido;
import br.edu.infnet.uanderson.exercicio07.PedidoExpresso;
import br.edu.infnet.uanderson.exercicio07.PedidoPadrao;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

/*
 * Exercício 8 - Resumo diário gravado em arquivo com try-with-resources.
 *
 * O Writer é declarado nos parênteses do try. Ao sair do bloco, por fim
 * normal OU por exceção, o Java chama close() automaticamente, sem bloco
 * finally manual. Para provar isso, a segunda gravação falha de propósito
 * DEPOIS de o arquivo já ter sido aberto e de algumas linhas terem sido escritas.
 */
public class Exercicio08 {

    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");
    private static final Path PASTA_SAIDA = Path.of("saida");

    public static void main(String[] args) {
        List<Pedido> processados = criarPedidosProcessados();
        String hoje = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);

        // 1) Gravação normal
        Path arquivoOk = PASTA_SAIDA.resolve("resumo_pedidos_" + hoje + ".txt");
        System.out.println("=== 1) GRAVAÇÃO NORMAL ===");
        try {
            gravarResumo(processados, arquivoOk);
            System.out.println("   Resumo gravado em: " + arquivoOk.toAbsolutePath());
            imprimirArquivo(arquivoOk);
        } catch (IOException e) {
            System.out.println("   Erro inesperado ao gravar: " + e.getMessage());
        }

        // 2) Gravação com falha provocada na 3ª linha de pedido
        Path arquivoFalha = PASTA_SAIDA.resolve("resumo_pedidos_" + hoje + "_falha.txt");
        System.out.println("\n=== 2) GRAVAÇÃO COM FALHA INTENCIONAL NO MEIO DA ESCRITA ===");
        try {
            gravarResumo(processados, arquivoFalha, 3);
            System.out.println("   (não deveria chegar aqui)");
        } catch (IOException e) {
            System.out.println("   [catch] Exceção capturada: " + e.getMessage());
            System.out.println("   Repare: a mensagem de close() apareceu ANTES deste catch.");
            imprimirArquivo(arquivoFalha);
        }

        System.out.println("""

                Como o try-with-resources garantiu o fechamento:
                  O Writer foi declarado em try (...). O compilador transforma isso em um bloco que,
                  ao sair do try por QUALQUER motivo (fim normal, return ou exceção), chama close()
                  automaticamente, antes de a exceção chegar ao catch. Por isso o arquivo foi fechado
                  mesmo com a falha na 3ª linha, e as 2 linhas já escritas ficaram salvas (o close()
                  do BufferedWriter descarrega o buffer). Se o próprio close() também falhasse, essa
                  segunda exceção não esconderia a original: ficaria anexada como "suppressed".""");
    }

    /** Grava uma linha de resumo por pedido. */
    public static void gravarResumo(List<? extends Pedido> pedidos, Path arquivo) throws IOException {
        gravarResumo(pedidos, arquivo, -1);
    }

    /**
     * @param falharNaLinha número da linha de pedido (1, 2, 3...) em que uma falha de
     *                      escrita é simulada; -1 para não simular falha.
     */
    static void gravarResumo(List<? extends Pedido> pedidos, Path arquivo, int falharNaLinha)
            throws IOException {
        Files.createDirectories(arquivo.getParent());

        try (BufferedWriterMonitorado writer = new BufferedWriterMonitorado(
                Files.newBufferedWriter(arquivo, StandardCharsets.UTF_8), arquivo.getFileName().toString())) {

            writer.write("RESUMO DIÁRIO DE PEDIDOS - " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            writer.newLine();

            int linha = 0;
            double total = 0;
            for (Pedido pedido : pedidos) {
                linha++;
                if (linha == falharNaLinha) {
                    // Falha simulada DEPOIS de o recurso ter sido aberto e de linhas já terem sido escritas.
                    throw new IOException("Falha simulada ao gravar a linha " + linha
                            + " (ex.: disco cheio / conexão de rede perdida).");
                }
                // Reaproveita a representação textual criada no TP2 (getDescricaoCompleta)
                writer.write(String.format(PT_BR, "%d. %s | Custo: R$ %.2f",
                        linha, pedido.getDescricaoCompleta(), pedido.calcularCustoTotal()));
                writer.newLine();
                System.out.println("   linha " + linha + " escrita (" + pedido.getCodigo() + ")");
                total += pedido.calcularCustoTotal();
            }
            writer.write(String.format(PT_BR, "TOTAL: %d pedidos | R$ %.2f", pedidos.size(), total));
            writer.newLine();
        } // <- close() é chamado aqui automaticamente, com ou sem exceção
    }

    private static void imprimirArquivo(Path arquivo) {
        System.out.println("   Conteúdo de " + arquivo.getFileName() + ":");
        try {
            for (String linha : Files.readAllLines(arquivo, StandardCharsets.UTF_8)) {
                System.out.println("     | " + linha);
            }
        } catch (IOException e) {
            System.out.println("   Não foi possível ler o arquivo: " + e.getMessage());
        }
    }

    private static List<Pedido> criarPedidosProcessados() {
        try {
            return List.of(
                    new PedidoPadrao("PAD0001", 12.5, new Endereco("Rua da Conceição", "45", "Niterói", "RJ")),
                    new PedidoExpresso("EXP0001", 3.2, new Endereco("Av. Paulista", "1578", "São Paulo", "SP"), 45.50),
                    new PedidoPadrao("PAD0002", 60.0, new Endereco("Rua da Bahia", "1148", "Belo Horizonte", "MG")),
                    new PedidoExpresso("EXP0002", 25.75, new Endereco("Rua XV de Novembro", "300", "Curitiba", "PR"), 30.00)
            );
        } catch (DestinoInvalidoException e) {
            System.out.println("Destino inválido na massa de teste: " + e.getMessage());
            return List.of();
        }
    }
}
