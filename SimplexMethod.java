public class SimplexMethod {
    private double[][] tableau;
    private int rows, cols;

    // Constructor to initialize the tableau
    public SimplexMethod(double[][] coefficients, double[] constraints, double[] objective) {
        rows = constraints.length + 1; // +1 for objective function
        cols = coefficients[0].length + constraints.length + 1; // +1 for RHS

        // Initialize tableau
        tableau = new double[rows][cols];

        // Fill the tableau with coefficients
        // Fill constraint coefficients
        for (int i = 0; i < constraints.length; i++) {
            // Fill decision variable coefficients
            for (int j = 0; j < coefficients[i].length; j++) {
                tableau[i][j] = coefficients[i][j];
            }
            // Fill slack variable coefficients (identity matrix)
            tableau[i][coefficients[0].length + i] = 1.0;
            // Fill RHS
            tableau[i][cols - 1] = constraints[i];
        }

        // Fill objective function row (negate for maximization)
        for (int j = 0; j < objective.length; j++) {
            tableau[rows - 1][j] = -objective[j];
        }
    }

    // Method to solve the linear programming problem using Simplex method
    public void solve() {
        System.out.println("Initial Tableau:");
        printTableau();

        // Continue until optimal solution is found
        while (!isOptimal()) {
            // Find pivot column (most negative entry in bottom row)
            int pivotCol = findPivotColumn();

            // Find pivot row (minimum ratio test)
            int pivotRow = findPivotRow(pivotCol);

            // Check for unbounded solution
            if (pivotRow == -1) {
                System.out.println("The problem is unbounded.");
                return;
            }

            // Perform pivot operation
            pivot(pivotRow, pivotCol);

            System.out.println("Pivot element: Row " + pivotRow + ", Column " + pivotCol);
            printTableau();
        }

        // Print optimal solution
        printSolution();
    }

    // Check if the solution is optimal (no negative entries in bottom row)
    private boolean isOptimal() {
        for (int j = 0; j < cols - 1; j++) {
            if (tableau[rows - 1][j] < 0) {
                return false;
            }
        }
        return true;
    }

    // Find pivot column (most negative entry in bottom row)
    private int findPivotColumn() {
        int pivotCol = 0;
        double min = tableau[rows - 1][0];

        for (int j = 1; j < cols - 1; j++) {
            if (tableau[rows - 1][j] < min) {
                min = tableau[rows - 1][j];
                pivotCol = j;
            }
        }
        return pivotCol;
    }

    // Find pivot row (minimum ratio test)
    private int findPivotRow(int pivotCol) {
        int pivotRow = -1;
        double minRatio = Double.POSITIVE_INFINITY;

        for (int i = 0; i < rows - 1; i++) {
            // Only consider positive entries in pivot column
            if (tableau[i][pivotCol] > 0) {
                double ratio = tableau[i][cols - 1] / tableau[i][pivotCol];
                if (ratio < minRatio) {
                    minRatio = ratio;
                    pivotRow = i;
                }
            }
        }
        return pivotRow;
    }

    // Perform pivot operation
    private void pivot(int pivotRow, int pivotCol) {
        double pivotElement = tableau[pivotRow][pivotCol];

        // Normalize pivot row
        for (int j = 0; j < cols; j++) {
            tableau[pivotRow][j] /= pivotElement;
        }

        // Make other entries in pivot column zero
        for (int i = 0; i < rows; i++) {
            if (i != pivotRow) {
                double factor = tableau[i][pivotCol];
                for (int j = 0; j < cols; j++) {
                    tableau[i][j] -= factor * tableau[pivotRow][j];
                }
            }
        }
    }

    // Print current tableau
    private void printTableau() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("%8.2f", tableau[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }

    // Print optimal solution
    private void printSolution() {
        System.out.println("Optimal Solution:");
        double[] solution = new double[cols - rows]; // Number of decision variables

        // Find values for decision variables
        for (int j = 0; j < solution.length; j++) {
            int basicVarRow = -1;

            // Check if column j is a basic variable column
            for (int i = 0; i < rows - 1; i++) {
                if (tableau[i][j] == 1.0) {
                    // Check if this is the only non-zero entry in the column
                    boolean isBasic = true;
                    for (int k = 0; k < rows; k++) {
                        if (k != i && tableau[k][j] != 0) {
                            isBasic = false;
                            break;
                        }
                    }
                    if (isBasic) {
                        basicVarRow = i;
                        break;
                    }
                }
            }

            if (basicVarRow != -1) {
                solution[j] = tableau[basicVarRow][cols - 1];
            } else {
                solution[j] = 0; // Non-basic variable
            }

            System.out.printf("x%d = %.2f\n", j + 1, solution[j]);
        }

        // Print optimal value
        System.out.printf("Optimal value (Z) = %.2f\n", tableau[rows - 1][cols - 1]);
    }

    // Main method to run the program
    public static void main(String[] args) {
        // Example problem:
        // Maximize Z = 3x + 2y
        // Subject to:
        // x + y ≤ 4
        // 2x + y ≤ 6
        // x, y ≥ 0

        // Coefficients of constraints
        double[][] coefficients = {
                { 1, 1 }, // x + y ≤ 4
                { 2, 1 } // 2x + y ≤ 6
        };

        // Right-hand side of constraints
        double[] constraints = { 4, 6 };

        // Coefficients of objective function (to maximize)
        double[] objective = { 3, 2 }; // Maximize 3x + 2y

        // Create SimplexMethod instance and solve
        SimplexMethod simplex = new SimplexMethod(coefficients, constraints, objective);
        simplex.solve();
    }
}
