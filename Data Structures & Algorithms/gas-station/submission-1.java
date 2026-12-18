class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int start = 0;
        int totalGas = 0;
        int gasAvailable = 0;

        for (int i = 0; i < gas.length; i++) {
            int netGas = gas[i] - cost[i];

            totalGas += netGas;
            gasAvailable += netGas;

            if (gasAvailable < 0) {
                start = i + 1;
                gasAvailable = 0;
            }
        }

        return totalGas >= 0 ? start : -1;
    }
}