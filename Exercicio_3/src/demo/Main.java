package demo;

import plant.*;
import plant.ReactorStateType;

import java.util.Scanner;

public class Main {

    private static double pd(String s) { return Double.parseDouble(s.trim().replace(",", ".")); }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PlantContext ctx = new PlantContext();
        StateMachine sm = new StateMachine();

        System.out.println("==============================================");
        System.out.println("=== State Machine Usina Nuclear  ===");
        System.out.println("==============================================");

        boolean loop = true;
        while (loop) {
            System.out.println("----------------------------------------------");
            System.out.println("Estado atual: " + sm.state());
            System.out.println("Menu:");
            System.out.println("1 - Tick sensores");
            System.out.println("2 - Solicitar transicao de estado");
            System.out.println("3 - Ativar manutencao");
            System.out.println("4 - Desativar manutencao");
            System.out.println("5 - Sair");
            System.out.println("----------------------------------------------");
            System.out.print("Opcao: ");
            String op = sc.nextLine().trim();
            System.out.println("----------------------------------------------");
            try {
                switch (op) {
                    case "1": {
                        System.out.println("=== Atualizar sensores e avancar tempo ===");
                        System.out.print("Temperatura C: ");
                        double t = pd(sc.nextLine());
                        System.out.println("----------------------------------------------");
                        System.out.print("Pressao bar: ");
                        double p = pd(sc.nextLine());
                        System.out.println("----------------------------------------------");
                        System.out.print("Radiacao Sv: ");
                        double r = pd(sc.nextLine());
                        System.out.println("----------------------------------------------");
                        System.out.print("Falha resfriamento? (true/false): ");
                        boolean falha = Boolean.parseBoolean(sc.nextLine().trim());
                        System.out.println("----------------------------------------------");
                        System.out.print("Avanco de tempo (ms) ex: 1000 = 1s: ");
                        long ms = Long.parseLong(sc.nextLine().trim());
                        ctx.tick(ms, new Sensors(t, p, r, falha));
                        System.out.println("OK. nowMs=" + ctx.nowMs());
                        break;
                    }
                    case "2": {
                        System.out.println("=== Solicitar transicao ===");
                        System.out.println("0=DESLIGADA 1=OPERACAO_NORMAL 2=ALERTA_AMARELO 3=ALERTA_VERMELHO 4=EMERGENCIA 5=MANUTENCAO");
                        System.out.print("Destino: ");
                        int i = Integer.parseInt(sc.nextLine().trim());
                        ReactorStateType target = ReactorStateType.values()[i];
                        sm.request(target, ctx);
                        System.out.println("Transicao solicitada. Novo estado: " + sm.state());
                        break;
                    }
                    case "3":
                        sm.enableManutencao(ctx);
                        System.out.println("Manutencao ativada. Estado: " + sm.state());
                        break;
                    case "4":
                        sm.disableManutencao(ctx);
                        System.out.println("Manutencao desativada. Estado: " + sm.state());
                        break;
                    case "5":
                        loop = false;
                        break;
                    default:
                        System.out.println("Opcao invalida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
        sc.close();
        System.out.println("Encerrado.");
    }
}
