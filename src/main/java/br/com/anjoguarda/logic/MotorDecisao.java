package br.com.anjoguarda.logic;

public class MotorDecisao {

    public static void main(String[] args) {
        System.out.println("--- MONITORAMENTO ANJO DA GUARDA INICIADO ---");

        // Simulação 1: Idoso com apoio (Cenário Ideal)
        verificarStatus("Sr. José", "QUEDA DETECTADA", true);

        System.out.println("\n-------------------------------------------");

        // Simulação 2: Idoso Vulnerável (Onde o seu projeto atua)
        verificarStatus("Dona Maria", "PEDIDO DE SOCORRO", false);
    }

    public static void verificarStatus(String nome, String evento, boolean temSuporteFamiliar) {
        System.out.println("\n[EVENTO]: " + evento + " - Idoso: " + nome);

        if (temSuporteFamiliar) {
            System.out.println(">> Ação: Notificando família via celular...");
            System.out.println(">> Status: Aguardando resposta da rede privada.");
        } else {
            System.out.println(">> Ação: Alerta de Abandono/Vulnerabilidade!");
            acionarProtocoloPublico(nome);
        }
    }

    public static void acionarProtocoloPublico(String nome) {
        System.out.println(">> [ESTADO]: Acionando Assistência Social e Emergência.");
        System.out.println(">> [ADM]: Registrando log de omissão para o Ministério Público.");
    }
}
