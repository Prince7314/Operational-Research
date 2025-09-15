+import java.util.*;

//Assignment Model Maximization Program


public class Assignment_max {
    private int[][] profitMatrix;
    private int n;
    private int[] assignment;
    private int maxProfit;

    public Assignment_max(int[][] profitMatrix) {
        this.profitMatrix = profitMatrix;
        this.n = profitMatrix.length;
        this.assignment = new int[n];
        this.maxProfit = 0;
    }


    public int solveAssignment() {
        int[] perm = new int[n];
        for (int i = 0; i < n; i++) {
            perm[i] = i;
        }

        maxProfit = Integer.MIN_VALUE;
        int[] bestAssignment = new int[n];

        List<int[]> permutations = generatePermutations(perm);

        for (int[] p : permutations) {
            int currentProfit = 0;
            for (int i = 0; i < n; i++) {
                currentProfit += profitMatrix[i][p[i]];
            }
            if (currentProfit > maxProfit) {
                maxProfit = currentProfit;
                bestAssignment = p.clone();
            }
        }

        assignment = bestAssignment;
        return maxProfit;
    }



    private List<int[]> generatePermutations(int[] arr) {
        List<int[]> result = new ArrayList<>();
        permuteHelper(arr, 0, result);
        return result;
    }

    private void permuteHelper(int[] arr, int index, List<int[]> result) {
        if (index == arr.length - 1) {
            result.add(arr.clone());
            return;
        }

        for (int i = index; i < arr.length; i++) {
            swap(arr, index, i);
            permuteHelper(arr, index + 1, result);
            swap(arr, index, i);
        }
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }



    public void printSolution() {
        System.out.println("=== Assignment Problem Maximization Solution ===");
        System.out.println("Profit Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%5d", profitMatrix[i][j]);
            }
            System.out.println();
        }

        System.out.println("\nOptimal Assignment:");
        for (int i = 0; i < n; i++) {
            System.out.printf("Worker %d -> Job %d (Profit: %d)\n",
                    i + 1, assignment[i] + 1, profitMatrix[i][assignment[i]]);
        }

        System.out.printf("\nMaximum Total Profit: %d\n", maxProfit);
    }


    public static void main(String[] args) {
        System.out.println("\n" + "=".repeat(50));
        int[][] profitMatrix = {
                { 240, 300, 225, 300 },
                { 360, 450, 250, 300 },
                { 144, 180, 150, 200 },
                { 240, 300, 225, 180 }
        };

        Assignment_max solver = new Assignment_max(profitMatrix);
        int maxProfit = solver.solveAssignment();
        solver.printSolution();
    }
}
