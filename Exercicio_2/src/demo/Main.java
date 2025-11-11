package demo;

import adapter.LegacyToModernAdapter;
import adapter.ModernToLegacyAdapter;
import legacy.SistemaBancarioLegado;
import legacy.SistemaBancarioLegadoFake;
import modern.ProcessadorTransacoes;
import modern.TransacaoResponse;

import java.util.HashMap;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    private static double parseDouble(String s) {
        return Double.parseDouble(s.trim().replace(",", "."));
    }

    private static String readLine(Scanner sc, String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("==============================================");
        System.out.println("=== Integracao Bancaria: Adapter Bidirecional ===");
        System.out.println("==============================================");
        System.out.println("Escolha o fluxo:");
        System.out.println("1 - Moderna -> Legado");
        System.out.println("2 - Legado  -> Moderna");
        System.out.println("----------------------------------------------");
        System.out.print("Opcao: ");
        String opStr = sc.nextLine().trim();
        System.out.println("----------------------------------------------");

        try {
            int opcao = Integer.parseInt(opStr);

            switch (opcao) {
                case 1: {
                    System.out.println("=== Fluxo: Moderna -> Legado ===");
                    System.out.println("----------------------------------------------");
                    String cartao = readLine(sc, "Cartao (ex: 4111111111111111): ");
                    System.out.println("----------------------------------------------");
                    String valorStr = readLine(sc, "Valor (ex: 150.75 ou 150,75): ");
                    double valor = parseDouble(valorStr);
                    System.out.println("----------------------------------------------");
                    String moeda = readLine(sc, "Moeda (USD/EUR/BRL): ").toUpperCase(Locale.ROOT);

                    SistemaBancarioLegado legado = new SistemaBancarioLegadoFake();
                    ModernToLegacyAdapter proc = new ModernToLegacyAdapter(legado, "ECOM", "PDV-123");

                    System.out.println("----------------------------------------------");
                    TransacaoResponse r = proc.autorizar(cartao, valor, moeda);
                    System.out.println("Resultado:");
                    System.out.println("----------------------------------------------");
                    System.out.println(r.toString());
                    System.out.println("----------------------------------------------");
                    break;
                }

                case 2: {
                    System.out.println("=== Fluxo: Legado -> Moderna ===");
                    System.out.println("----------------------------------------------");
                    String cartao = readLine(sc, "Cartao (ex: 5555444433331111): ");
                    System.out.println("----------------------------------------------");
                    String valorStr = readLine(sc, "Valor (ex: 200.00 ou 200,00): ");
                    double valor = parseDouble(valorStr);
                    System.out.println("----------------------------------------------");
                    String moedaCodStr = readLine(sc, "Moeda (codigo legado: USD=1, EUR=2, BRL=3): ");
                    int moedaCod = Integer.parseInt(moedaCodStr);

                    ProcessadorTransacoes moderno = (c, v, m) ->
                            new TransacaoResponse(!"EUR".equalsIgnoreCase(m), "AUTH999999",
                                    "Processado pelo moderno", m, v);

                    LegacyToModernAdapter legadoChamandoModerno = new LegacyToModernAdapter(moderno);

                    HashMap<String, Object> params = new HashMap<>();
                    params.put("cartao", cartao);
                    params.put("valor", valor);
                    params.put("moedaCod", moedaCod);

                    System.out.println("----------------------------------------------");
                    HashMap<String, Object> resp = legadoChamandoModerno.processarTransacao(params);
                    System.out.println("Resultado:");
                    System.out.println("----------------------------------------------");
                    System.out.println(resp);
                    System.out.println("----------------------------------------------");
                    break;
                }

                default:
                    System.out.println("Opcao invalida.");
            }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
