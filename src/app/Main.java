package app;

import model.Personagem;

public class Main {

    public static void main(String[] args) {

        // 1. Criar personagem Arthas
        Personagem p1 = new Personagem("Arthas", "Guerreiro", 1000.00);

        // 2. Imprimir dados
        System.out.println(p1);

        // 3. Curar 500
        p1.curar(500.00);
        System.out.println("Após cura de 500: " + p1.getVida());

        // 4. Tentar curar valor inválido
        p1.curar(-100.00);

        // 5. Receber dano
        p1.recDano(200.00);
        System.out.println("Após dano de 200: " + p1.getVida());

        // 6. Tentar dano inválido
        p1.recDano(5000.00);

    }
}