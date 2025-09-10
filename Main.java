import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static List<Process> runningProcesses = new ArrayList<>();
    private static List<String> processNames = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("\n ✧Process Management✧");
        System.out.println("⣿⣿⣿⣻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿ " +
                "\n⣿⣿⣿⣵⣿⣿⣿⠿⡟⣛⣧⣿⣯⣿⣝⡻⢿⣿⣿⣿⣿⣿⣿⣿ " +
                "\n⣿⣿⣿⣿⣿⠋⠁⣴⣶⣿⣿⣿⣿⣿⣿⣿⣦⣍⢿⣿⣿⣿⣿⣿ " +
                "\n⣿⣿⣿⣿⢷⠄⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣏⢼⣿⣿⣿⣿ " +
                "\n⢹⣿⣿⢻⠎⠔⣛⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣿⣿⣿ " +
                "\n⢸⣿⣿⠇⡶⠄⣿⣿⠿⠟⡛⠛⠻⣿⡿⠿⠿⣿⣗⢣⣿⣿⣿⣿ " +
                "\n⠐⣿⣿⡿⣷⣾⣿⣿⣿⣾⣶⣶⣶⣿⣁⣔⣤⣀⣼⢲⣿⣿⣿⣿ " +
                "\n⠄⣿⣿⣿⣿⣾⣟⣿⣿⣿⣿⣿⣿⣿⡿⣿⣿⣿⢟⣾⣿⣿⣿⣿ " +
                "\n⠄⣟⣿⣿⣿⡷⣿⣿⣿⣿⣿⣮⣽⠛⢻⣽⣿⡇⣾⣿⣿⣿⣿⣿ " +
                "\n⠄⢻⣿⣿⣿⡷⠻⢻⡻⣯⣝⢿⣟⣛⣛⣛⠝⢻⣿⣿⣿⣿⣿⣿ " +
                "\n⠄⠸⣿⣿⡟⣹⣦⠄⠋⠻⢿⣶⣶⣶⡾⠃⡂⢾⣿⣿⣿⣿⣿⣿ " +
                "\n⠄⠄⠟⠋⠄⢻⣿⣧⣲⡀⡀⠄⠉⠱⣠⣾⡇⠄⠉⠛⢿⣿⣿⣿ " +
                "\n⠄⠄⠄⠄⠄⠈⣿⣿⣿⣷⣿⣿⢾⣾⣿⣿⣇⠄⠄⠄⠄⠄⠉⠉ " +
                "\n⠄⠄⠄⠄⠄⠄⠸⣿⣿⠟⠃⠄⠄⢈⣻⣿⣿⠄⠄⠄⠄⠄⠄⠄");
        
        for (int i = 0; i < 3; i++) {
            System.out.print("✧Введите имя процесса для запуска: ");
            String processName = scanner.nextLine();
            startProcess(processName);
        }

        System.out.println("\n✧Запущенные процессы:");
        displayProcessInfo();

        System.out.println("\n✧Завершение процессов");
        for (int i = 0; i < runningProcesses.size(); i++) {
            System.out.print("✧Завершить процесс " + processNames.get(i) + " (PID: " + getProcessId(runningProcesses.get(i)) + ") да или нет: ");
            try {
                String answer = reader.readLine().toLowerCase();
                if (answer.equals("да")) {
                    terminateProcess(i);
                    i--;
                }
            } catch (IOException e) {
                System.out.println("✧Ошибка чтения ввода");
            }
        }

        scanner.close();
        System.out.println("✧Программа завершена.");
    }

    private static void startProcess(String processName) {
        try {
            ProcessBuilder processBuilder = new ProcessBuilder(processName);
            Process process = processBuilder.start();
            runningProcesses.add(process);
            processNames.add(processName);

            long pid = getProcessId(process);
            System.out.println("✧Процесс " + processName + " запущен (PID: " + pid + ")");

        } catch (IOException e) {
            System.out.println("✧Ошибка при запуске процесса '" + processName + "'");
        }
    }

    private static long getProcessId(Process process) {
        try {
            return process.pid();
        } catch (Exception e) {
            return -1;
        }
    }


    private static void displayProcessInfo() {
        if (runningProcesses.isEmpty()) {
            System.out.println("✧Нет запущенных процессов.");
            return;
        }

        for (int i = 0; i < runningProcesses.size(); i++) {
            Process process = runningProcesses.get(i);
            String name = processNames.get(i);
            long pid = getProcessId(process);

            String pidInfo = (pid != -1) ? "PID: " + pid : "PID: неизвестен";
            System.out.println((i + 1) + ". " + name + " (" + pidInfo + ", запущен: " + process.isAlive() + ")");
        }
    }


    private static void terminateProcess(int index) {
        if (index < 0 || index >= runningProcesses.size()) {
            return;
        }

        Process process = runningProcesses.get(index);
        String name = processNames.get(index);
        long pid = getProcessId(process);

        process.destroy();

        runningProcesses.remove(index);
        processNames.remove(index);

        String pidInfo = (pid != -1) ? " (PID: " + pid + ")" : "";
        System.out.println("✧Процесс " + name + pidInfo + " завершен");

    }
}