/**
 * LeetCode 322: Coin Change
 *
 * Description:
 * You are given an integer array coins representing coins of different denominations and an
 * integer amount representing a total amount of money.
 *
 * Return the fewest number of coins that you need to make up that amount. If that amount of
 * money cannot be made up by any combination of the coins, return -1.
 *
 * You may assume that you have an infinite number of each kind of coin.
 *
 * Example 1:
 * Input: coins = [1,2,5], amount = 11
 * Output: 3
 * Explanation: 11 = 5 + 5 + 1
 *
 * Example 2:
 * Input: coins = [2], amount = 3
 * Output: -1
 */
package org.example;

import java.util.Arrays;

public class CoinChange {

    public static void main(String[] args) {
        int[] coins = {1, 5, 10, 25};
        int amount = 30;
        System.out.println("Expected: 5:" + minCoinChange(coins, amount));
        coins = new int[]{1, 3, 4};
        amount = 6;
        System.out.println("Expected: 2:" + minCoinChange(coins, amount));
    }

    static int minCoinChange(int[] coins, int amount) {
        // define max value
        int max = amount + 1;
        // create the store array
        int[] store = new int[max];
        Arrays.fill(store, max);
        // base case
        store[0] = 0;
        // external loop resolve the problem for each coin
        for (int i = 1; i <= amount; i++) {
            // inner loop, try with each coin
            for(int coin : coins) {
                // if the coin isn't bigger that curren amount (i).
                if (coin <= i) {
                    store[i] = Math.min(store[i], store[i - coin] + 1);
                }
            }
        }
        System.out.println("***** DP Array: " + Arrays.toString(store) + " *****");
        // if store[amount] has =max value then not found a valid value
        return store[amount] > amount ? -1 : store[amount];
    }

    static int coinChange(int[] coins, int amount) {
        // Definimos un valor "infinito" seguro. Nunca usaremos más de 'amount' monedas.
        int max = amount + 1;

        // dp[i] almacenará el mínimo de monedas para el monto 'i'
        int[] dp = new int[max];

        // Inicializamos todo con el valor "infinito"
        Arrays.fill(dp, max);

        // Caso base: 0 monedas para el monto 0
        dp[0] = 0;

        // Bucle exterior: resolvemos el problema para cada monto desde 1 hasta 'amount'
        for (int i = 1; i <= amount; i++) {
            // Bucle interior: probamos cada moneda disponible
            for (int coin : coins) {
                // Si la moneda no es más grande que el monto actual que estamos calculando
                if (coin <= i) {
                    // Actualizamos dp[i] con el mínimo entre lo que ya tenía,
                    // y el costo de usar esta moneda + el costo del resto (dp[i - coin])
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        System.out.println("***** DP Array: " + Arrays.toString(dp) + " *****");
        // Si dp[amount] sigue siendo 'max', significa que no encontramos combinación válida
        return dp[amount] > amount ? -1 : dp[amount];
    }
}
