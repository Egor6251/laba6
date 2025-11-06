import java.util.*;
import java.util.Random;

class Graph {
    int n;
    int[][] mat;

    public Graph(int n) {
        this.n = n;
        this.mat = new int[n][n];
    }
}

public class Main {
    private static Random rand = new Random();
    private static Scanner scanner = new Scanner(System.in);

    public static Graph createGraph(int n) {
        return new Graph(n);
    }

    public static void randomGraph(Graph g) {
        for (int i = 0; i < g.n; i++) {
            for (int j = i; j < g.n; j++) {
                g.mat[i][j] = rand.nextInt(2);
                g.mat[j][i] = g.mat[i][j];
            }
        }
    }

    public static void printMatrix(Graph g) {
        System.out.print("   ");
        for (int j = 0; j < g.n; j++) {
            System.out.printf("%2d ", j + 1);
        }
        System.out.println();

        for (int i = 0; i < g.n; i++) {
            System.out.printf("%2d ", i + 1);
            for (int j = 0; j < g.n; j++) {
                System.out.printf("%2d ", g.mat[i][j]);
            }
            System.out.println();
        }
    }

    public static void printAdjList(Graph g) {
        for (int i = 0; i < g.n; i++) {
            System.out.print("Вершина " + (i + 1) + ": ");
            for (int j = 0; j < g.n; j++) {
                if (g.mat[i][j] == 1) {
                    System.out.print((j + 1) + " ");
                }
            }
            System.out.println();
        }
    }

    public static void identifyMatrix(Graph g, int u, int v) {
        u = u - 1;
        v = v - 1;

        if (u == v||  u < 0 || v < 0 || u >= g.n || v >= g.n) {
            System.out.println("Ошибка: неверные вершины");
            return;
        }

        Graph newG = createGraph(g.n - 1);

        int newI = 0;
        for (int i = 0; i < g.n; i++) {
            if (i == v) continue;

            int newJ = 0;
            for (int j = 0; j < g.n; j++) {
                if (j == v) continue;

                if (i == u && j == u) {

                    newG.mat[newI][newJ] = (g.mat[u][u] == 1 || g.mat[v][v] == 1 || g.mat[u][v] == 1) ? 1 : 0;
                } else if (i == u) {
                    newG.mat[newI][newJ] = (g.mat[u][j] == 1  || g.mat[v][j] == 1) ? 1 : 0;
                } else if (j == u) {
                    newG.mat[newI][newJ] = (g.mat[i][u] == 1 || g.mat[i][v] == 1) ? 1 : 0;
                } else {
                    newG.mat[newI][newJ] = g.mat[i][j];
                }
                newJ++;
            }
            newI++;
        }

        System.out.println("Отождествление вершин " + (u + 1) + " и " + (v + 1) + ":");
        printMatrix(newG);
    }

    public static void contractMatrix(Graph g, int u, int v) {
        u = u - 1;
        v = v - 1;

        if (u < 0 || v < 0 || u >= g.n || v >= g.n) {
            System.out.println("Ошибка: неверные вершины");
            return;
        }

        if (g.mat[u][v] == 0) {
            System.out.println("Ребро " + (u + 1) + "-" + (v + 1) + " не существует!");
            return;
        }

        Graph newG = createGraph(g.n - 1);

        int newI = 0;
        for (int i = 0; i < g.n; i++) {
            if (i == v) continue;

            int newJ = 0;
            for (int j = 0; j < g.n; j++) {
                if (j == v) continue;

                if (i == u && j == u) {

                    newG.mat[newI][newJ] = (g.mat[u][u] == 1 ||  g.mat[v][v] == 1) ? 1 : 0;
                } else if (i == u) {

                    newG.mat[newI][newJ] = (g.mat[u][j] == 1 || g.mat[v][j] == 1) ? 1 : 0;
                } else if (j == u) {
                    newG.mat[newI][newJ] = (g.mat[i][u] == 1 || g.mat[i][v] == 1) ? 1 : 0;
                } else {
                    newG.mat[newI][newJ] = g.mat[i][j];
                }
                newJ++;
            }
            newI++;
        }

        System.out.println("Стягивание ребра " + (u + 1) + "-" + (v + 1) + ":");
        printMatrix(newG);
    }

    public static void splitMatrix(Graph g, int v) {
        int original_v = v;
        v = v - 1;

        if (v < 0 ||  v >= g.n) {
            System.out.println("Ошибка: неверная вершина");
            return;
        }

        Graph newG = createGraph(g.n + 1);
        int newV = newG.n - 1;

        for (int i = 0; i < g.n; i++) {
            for (int j = 0; j < g.n; j++) {
                newG.mat[i][j] = g.mat[i][j];
            }
        }

        newG.mat[v][newV] = 1;
        newG.mat[newV][v] = 1;

        for (int i = 0; i < g.n; i++) {
            if (g.mat[v][i] == 1 && i != v) {
                newG.mat[newV][i] = 1;
                newG.mat[i][newV] = 1;
            }
        }

        if (g.mat[v][v] == 1) {
            newG.mat[newV][newV] = 1;
        }

        System.out.println("Расщепление вершины " + original_v + ":");
        System.out.println("Новая вершина: " + (newV + 1));
        printMatrix(newG);
    }

    public static void unionMatrix(Graph g1, Graph g2) {
        int max_n = Math.max(g1.n, g2.n);
        Graph newG = createGraph(max_n);

        for (int i = 0; i < max_n; i++) {
            for (int j = 0; j < max_n; j++) {
                int edge1 = 0, edge2 = 0;

                if (i < g1.n && j < g1.n) {
                    edge1 = g1.mat[i][j];
                }

                if (i < g2.n && j < g2.n) {
                    edge2 = g2.mat[i][j];
                }

                newG.mat[i][j] = (edge1 == 1 || edge2 == 1) ? 1 : 0;
            }
        }

        System.out.println("Объединение графов G1 и G2:");
        System.out.print("Множество вершин: {");
        for (int i = 0; i < max_n; i++) {
            System.out.print(i + 1);
            if (i < max_n - 1) System.out.print(", ");
        }
        System.out.println("}");
        printMatrix(newG);
    }

    public static void intersectMatrix(Graph g1, Graph g2) {
        int min_n = Math.min(g1.n, g2.n);
        Graph newG = createGraph(min_n);

        for (int i = 0; i < min_n; i++) {
            for (int j = 0; j < min_n; j++) {
                newG.mat[i][j] = (g1.mat[i][j] == 1 && g2.mat[i][j] == 1) ? 1 : 0;
            }
        }

        System.out.println("Пересечение графов G1 и G2:");
        System.out.println("Общие вершины: 1-" + min_n);
        printMatrix(newG);
    }

    public static void ringSumMatrix(Graph g1, Graph g2) {
        int max_n = Math.max(g1.n, g2.n);
        Graph newG = createGraph(max_n);

        for (int i = 0; i < max_n; i++) {
            for (int j = 0; j < max_n; j++) {
                int val1 = (i < g1.n && j < g1.n) ? g1.mat[i][j] : 0;
                int val2 = (i < g2.n && j < g2.n) ? g2.mat[i][j] : 0;
                newG.mat[i][j] = val1 ^ val2;
            }
        }

        System.out.println("Кольцевая сумма G1 и G2:");
        System.out.println("Вершины: 1-" + max_n);
        printMatrix(newG);
    }

    public static void cartesianMatrix(Graph g1, Graph g2) {
        int newN = g1.n * g2.n;
        Graph newG = createGraph(newN);

        for (int i1 = 0; i1 < g1.n; i1++) {
            for (int j1 = 0; j1 < g1.n; j1++) {
                for (int i2 = 0; i2 < g2.n; i2++) {
                    for (int j2 = 0; j2 < g2.n; j2++) {
                        int idx1 = i1 * g2.n + i2;
                        int idx2 = j1 * g2.n + j2;

                        if (i1 == j1 && g2.mat[i2][j2] == 1) {
                            newG.mat[idx1][idx2] = g2.mat[i2][j2];
                        }
                        if (i2 == j2 && g1.mat[i1][j1] == 1) {
                            newG.mat[idx1][idx2] = g2.mat[i1][j2];
                        }
                    }
                }
            }
        }

        System.out.println("Декартово произведение G1 и G2:");
        System.out.println("Всего вершин: " + newN + " (пары вида (i,j))");
        printMatrix(newG);
    }

    public static void identifyList(Graph g, int u, int v) {
        System.out.println("Отождествление вершин " + u + " и " + v + " (списки):");
        identifyMatrix(g, u, v);
        System.out.println("Списки смежности для исходного графа:");
        printAdjList(g);
    }

    public static void contractList(Graph g, int u, int v) {
        System.out.println("Стягивание ребра " + u + "-" + v + " (списки):");
        contractMatrix(g, u, v);
        System.out.println("Списки смежности для исходного графа:");
        printAdjList(g);
    }

    public static void splitList(Graph g, int v) {
        System.out.println("Расщепление вершины " + v + " (списки):");
        splitMatrix(g, v);
        System.out.println("Списки смежности для исходного графа:");
        printAdjList(g);
    }

    public static void showAvailableVertices(Graph g) {
        System.out.print("Доступные вершины: ");
        for (int i = 0; i < g.n; i++) {
            System.out.print((i + 1) + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        System.out.print("Введите количество вершин для G1: ");
        int n1 = scanner.nextInt();
        System.out.print("Введите количество вершин для G2: ");
        int n2 = scanner.nextInt();

        Graph g1 = createGraph(n1);
        Graph g2 = createGraph(n2);

        randomGraph(g1);
        randomGraph(g2);

        System.out.println("\nМатрица смежности G1:");
        printMatrix(g1);
        System.out.println("\nМатрица смежности G2:");
        printMatrix(g2);

        System.out.println("\nСписки смежности G1:");
        printAdjList(g1);
        System.out.println("\nСписки смежности G2:");
        printAdjList(g2);

        System.out.println("=== УНАРНЫЕ ОПЕРАЦИИ НАД G1 (МАТРИЦЫ) ===");

        int u, v;

        System.out.println("\n--- Операция отождествления вершин ---");
        showAvailableVertices(g1);
        System.out.print("Введите номера вершин для отождествления (u v): ");
        u = scanner.nextInt();
        v = scanner.nextInt();
        identifyMatrix(g1, u, v);

        System.out.println("\n--- Операция стягивания ребра ---");
        showAvailableVertices(g1);
        System.out.print("Введите номера вершин, соединенных ребром (u v): ");
        u = scanner.nextInt();
        v = scanner.nextInt();
        contractMatrix(g1, u, v);

        System.out.println("\n--- Операция расщепления вершины ---");
        showAvailableVertices(g1);
        System.out.print("Введите номер вершины для расщепления: ");
        v = scanner.nextInt();
        splitMatrix(g1, v);

        System.out.println("=== УНАРНЫЕ ОПЕРАЦИИ НАД G1 (СПИСКИ) ===");

        System.out.println("\n--- Операция отождествления вершин (списки) ---");
        showAvailableVertices(g1);
        System.out.print("Введите номера вершин для отождествления (u v): ");
        u = scanner.nextInt();
        v = scanner.nextInt();
        identifyList(g1, u, v);

        System.out.println("\n--- Операция стягивания ребра (списки) ---");
        showAvailableVertices(g1);
        System.out.print("Введите номера вершин, соединенных ребром (u v): ");
        u = scanner.nextInt();
        v = scanner.nextInt();
        contractList(g1, u, v);

        System.out.println("\n--- Операция расщепления вершины (списки) ---");
        showAvailableVertices(g1);
        System.out.print("Введите номер вершины для расщепления: ");
        v = scanner.nextInt();
        splitList(g1, v);

        System.out.println("=== БИНАРНЫЕ ОПЕРАЦИИ НАД G1 И G2 ===");

        System.out.println("\nМатрица смежности G1:");
        printMatrix(g1);
        System.out.println("\nМатрица смежности G2:");
        printMatrix(g2);
        System.out.println();

        unionMatrix(g1, g2);
        intersectMatrix(g1, g2);
        ringSumMatrix(g1, g2);
        cartesianMatrix(g1, g2);

        System.out.println("ПРОГРАММА ЗАВЕРШЕНА");

        scanner.close();
    }
}