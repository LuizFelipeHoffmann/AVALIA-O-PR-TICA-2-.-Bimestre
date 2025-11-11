package demo;

import model.NFe;
import pipeline.*;
import validators.*;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static boolean pb(String s) { return Boolean.parseBoolean(s.trim()); }
    private static double pd(String s) { return Double.parseDouble(s.trim().replace(",", ".")); }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("==============================================");
        System.out.println("=== NFe Validation Pipeline  ===");
        System.out.println("==============================================");

        // Build pipeline em ordem: 1 XML, 2 Cert, 4 DB, 3 Fiscal, 5 Sefaz
        ValidationPipeline pipeline = new ValidationPipeline()
                .add(new XmlSchemaValidator())
                .add(new CertValidator())
                .add(new DatabaseDupValidator())
                .add(new FiscalRulesValidator())
                .add(new SefazServiceValidator());

        boolean loop = true;
        while (loop) {
            System.out.println("----------------------------------------------");
            System.out.println("Menu:");
            System.out.println("1 - Validar NFe informando dados");
            System.out.println("2 - Sair");
            System.out.println("----------------------------------------------");
            System.out.print("Opcao: ");
            String op = sc.nextLine().trim();
            System.out.println("----------------------------------------------");

            switch (op) {
                case "1": {
                    System.out.println("=== Entrada de dados da NFe ===");
                    System.out.print("Numero (ex: 123): ");
                    String numero = sc.nextLine().trim();
                    System.out.println("----------------------------------------------");
                    System.out.println("Informe um XML minimo. Exemplo: <NFe></NFe>");
                    System.out.print("XML: ");
                    String xml = sc.nextLine();
                    System.out.println("----------------------------------------------");
                    System.out.print("Certificado expirado? (true/false): ");
                    boolean expirado = pb(sc.nextLine());
                    System.out.println("----------------------------------------------");
                    System.out.print("Certificado revogado? (true/false): ");
                    boolean revogado = pb(sc.nextLine());
                    System.out.println("----------------------------------------------");
                    System.out.print("SEFAZ deve responder OK? (true/false): ");
                    boolean sefazOk = pb(sc.nextLine());
                    System.out.println("----------------------------------------------");

                    NFe doc = new NFe(xml, numero);
                    doc.certExpirado = expirado;
                    doc.certRevogado = revogado;
                    doc.simulateSefazOk = sefazOk;

                    ValidationContext ctx = new ValidationContext(3);
                    List<ValidationResult> results = pipeline.run(doc, ctx);

                    System.out.println("=== Resultados ===");
                    for (ValidationResult r : results) {
                        System.out.println((r.isSuccess() ? "OK  " : "FAIL") + " - " + r.getMessage());
                    }
                    System.out.println("----------------------------------------------");
                    System.out.println("Logs:");
                    for (String l : ctx.logs()) System.out.println("log: " + l);
                    System.out.println("----------------------------------------------");
                    System.out.println("Doc final: " + doc);
                    System.out.println("----------------------------------------------");
                    break;
                }
                case "2":
                    loop = false;
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        }

        sc.close();
        System.out.println("Encerrado.");
    }
}
