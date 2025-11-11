import context.RiskContext;
import engine.*;
import strategy.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("==============================================");
        System.out.println("=== Sistema de Calculo de Risco ===");
        System.out.println("==============================================");
        System.out.println("Escolha o tipo de calculo:");
        System.out.println("1 - Value at Risk (VaR)");
        System.out.println("2 - Expected Shortfall (ES)");
        System.out.println("3 - Stress Testing (STRESS)");
        System.out.println("----------------------------------------------");
        System.out.print("Opcao: ");
        int opcao = 0;
        try {
            opcao = Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Opcao invalida. Encerrando.");
            return;
        }
        System.out.println("----------------------------------------------");

        String portfolioId = UUID.randomUUID().toString().substring(0, 8);
        RiskContext.Builder builder = new RiskContext.Builder().portfolioId(portfolioId);

        switch (opcao) {
            case 1:
                System.out.println("=== Calculo Value at Risk (VaR) ===");
                System.out.print("Digite o nivel de confianca (ex: 0.95 ou 0,99): ");
                double confidence = Double.parseDouble(sc.nextLine().replace(",", "."));
                System.out.print("Digite os valores PnL separados por virgula (ex: -1200,300,-450,100): ");
                String pnlStr = sc.nextLine();
                for (String s : pnlStr.split(",")) {
                    if (!s.trim().isEmpty()) builder.pnl(Double.parseDouble(s.trim()));
                }
                builder.param("confidence", confidence);
                break;

            case 2:
                System.out.println("=== Calculo Expected Shortfall (ES) ===");
                System.out.print("Digite o valor de tail (ex: 0.10 ou 0,10): ");
                double tail = Double.parseDouble(sc.nextLine().replace(",", "."));
                System.out.print("Digite os valores PnL separados por virgula (ex: -1200,300,-450,100): ");
                String pnlStr2 = sc.nextLine();
                for (String s : pnlStr2.split(",")) {
                    if (!s.trim().isEmpty()) builder.pnl(Double.parseDouble(s.trim()));
                }
                builder.param("tail", tail);
                break;

            case 3:
                System.out.println("=== Calculo Stress Testing ===");
                System.out.print("Digite o percentual de choque (ex: 0.15 ou 0,15): ");
                double shock = Double.parseDouble(sc.nextLine().replace(",", "."));
                System.out.print("Digite as exposicoes separadas por virgula (ex: 1000000,500000,200000): ");
                String expStr = sc.nextLine();
                for (String s : expStr.split(",")) {
                    if (!s.trim().isEmpty()) builder.exposure(Double.parseDouble(s.trim()));
                }
                builder.param("stressShock", shock);
                break;

            default:
                System.out.println("Opcao invalida.");
                return;
        }

        System.out.println("----------------------------------------------");
        RiskContext context = builder.build();
        RiskEngine engine = new RiskEngine(null);

        switch (opcao) {
            case 1 -> engine.setStrategy(RiskAlgorithmFactory.of(RiskType.VAR));
            case 2 -> engine.setStrategy(RiskAlgorithmFactory.of(RiskType.ES));
            case 3 -> engine.setStrategy(RiskAlgorithmFactory.of(RiskType.STRESS));
        }

        System.out.println("Resultado do calculo:");
        System.out.println("----------------------------------------------");
        System.out.println(engine.compute(context));
        System.out.println("----------------------------------------------");
        sc.close();
    }
}
