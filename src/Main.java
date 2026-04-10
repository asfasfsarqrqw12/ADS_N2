import java.util.*;

public class Main {

    public static String task1(Scanner sc) {
        int n = sc.nextInt();
        ArrayList<ArrayList<Integer>> lines = new ArrayList<>();
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int d = sc.nextInt();
            ArrayList<Integer> row = new ArrayList<>();

            for (int j = 0; j < d; j++) {
                row.add(sc.nextInt());
            }

            lines.add(row);
        }

        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();

            if (x >= 1 && x <= lines.size() && y >= 1 && y <= lines.get(x - 1).size()) {
                out.append(lines.get(x - 1).get(y - 1)).append("\n");
            } else {
                out.append("ERROR!").append("\n");
            }
        }

        return out.toString().trim();
    }

    public static String task2(Scanner sc) {
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {
            String cmd = sc.next();

            if (cmd.equals("Insert")) {
                int index = sc.nextInt();
                int value = sc.nextInt();
                list.add(index, value);
            } else if (cmd.equals("Delete")) {
                int index = sc.nextInt();
                list.remove(index);
            }
        }

        for (int i = 0; i < list.size(); i++) {
            out.append(list.get(i));
            if (i != list.size() - 1) {
                out.append(" ");
            }
        }

        return out.toString();
    }

    public static String task3(Scanner sc) {
        int n = sc.nextInt();
        LinkedList<Integer> shelf = new LinkedList<>();
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int type = sc.nextInt();

            if (type == 1) {
                int disk = sc.nextInt();
                shelf.addFirst(disk);
            } else if (type == 2) {
                int disk = sc.nextInt();
                shelf.addLast(disk);
            } else if (type == 3) {
                out.append(shelf.removeFirst()).append(" ");
            } else if (type == 4) {
                out.append(shelf.removeLast()).append(" ");
            }
        }

        return out.toString().trim();
    }

    public static String task4(Scanner sc) {
        sc.nextLine();
        String line = sc.nextLine().trim();

        while (line.isEmpty()) {
            line = sc.nextLine().trim();
        }

        String[] parts = line.split("\\s+");
        Stack<Integer> st = new Stack<>();

        for (int i = parts.length - 1; i >= 0; i--) {
            st.push(Integer.parseInt(parts[i]));
        }

        reverseStack(st);

        StringBuilder out = new StringBuilder();
        collectStack(st, out);

        return out.toString().trim();
    }

    public static void reverseStack(Stack<Integer> st) {
        if (st.isEmpty()) {
            return;
        }

        int top = st.pop();
        reverseStack(st);
        insertBottom(st, top);
    }

    public static void insertBottom(Stack<Integer> st, int value) {
        if (st.isEmpty()) {
            st.push(value);
            return;
        }

        int top = st.pop();
        insertBottom(st, value);
        st.push(top);
    }

    public static void collectStack(Stack<Integer> st, StringBuilder out) {
        if (st.isEmpty()) {
            return;
        }

        int top = st.pop();
        out.append(top).append(" ");
        collectStack(st, out);
    }

    public static String task5(Scanner sc) {
        int n = sc.nextInt();

        Queue<Integer> students = new LinkedList<>();
        int[] samsas = new int[n];

        for (int i = 0; i < n; i++) {
            students.add(sc.nextInt());
        }

        for (int i = 0; i < n; i++) {
            samsas[i] = sc.nextInt();
        }

        int top = 0;
        int count = 0;

        while (!students.isEmpty() && count < students.size()) {
            if (students.peek() == samsas[top]) {
                students.poll();
                top++;
                count = 0;
            } else {
                students.add(students.poll());
                count++;
            }
        }

        return String.valueOf(students.size());
    }

    public static void heapify(int[] arr, int n, int i) {
        int biggest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[biggest]) {
            biggest = left;
        }

        if (right < n && arr[right] > arr[biggest]) {
            biggest = right;
        }

        if (biggest != i) {
            int temp = arr[i];
            arr[i] = arr[biggest];
            arr[biggest] = temp;
            heapify(arr, n, biggest);
        }
    }

    public static String task6(Scanner sc) {
        int n = sc.nextInt();
        int[] arr = new int[n];
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        for (int i = 0; i < n; i++) {
            out.append(arr[i]);
            if (i != n - 1) {
                out.append(" ");
            }
        }

        return out.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("TASK 1");
        System.out.println(task1(sc));

        System.out.println("TASK 2");
        System.out.println(task2(sc));

        System.out.println("TASK 3");
        System.out.println(task3(sc));

        System.out.println("TASK 4");
        System.out.println(task4(sc));

        System.out.println("TASK 5");
        System.out.println(task5(sc));

        System.out.println("TASK 6");
        System.out.println(task6(sc));
    }
}
