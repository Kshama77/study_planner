import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class StudyPlanner {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<String> subjects = new ArrayList<>();
    private static final ArrayList<StudySession> sessions = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("================================");
        System.out.println("        STUDY PLANNER");
        System.out.println("================================");

        while (running) {
            showMenu();
            int choice = readNumber("Choose an option: ");

            switch (choice) {
                case 1: addSubject(); break;
                case 2: viewSubjects(); break;
                case 3: scheduleSession(); break;
                case 4: viewSessions(); break;
                case 5: completeSession(); break;
                case 6: deleteSession(); break;
                case 7: running = false; break;
                default: System.out.println("Please choose a number from 1 to 7.");
            }
        }

        System.out.println("Happy studying. Goodbye!");
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\\n--- Menu ---");
        System.out.println("1. Add a subject");
        System.out.println("2. View subjects");
        System.out.println("3. Schedule a study session");
        System.out.println("4. View study sessions");
        System.out.println("5. Mark a session as completed");
        System.out.println("6. Delete a session");
        System.out.println("7. Exit");
    }

    private static void addSubject() {
        System.out.print("Enter subject name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Subject name cannot be empty.");
        } else if (subjects.contains(name)) {
            System.out.println("That subject is already on your list.");
        } else {
            subjects.add(name);
            System.out.println("Subject added.");
        }
    }

    private static void viewSubjects() {
        if (subjects.isEmpty()) {
            System.out.println("No subjects added yet.");
            return;
        }

        System.out.println("\\nYour subjects:");
        for (int i = 0; i < subjects.size(); i++) {
            System.out.println((i + 1) + ". " + subjects.get(i));
        }
    }

    private static void scheduleSession() {
        if (subjects.isEmpty()) {
            System.out.println("Add a subject before scheduling a session.");
            return;
        }

        viewSubjects();
        int subjectNumber = readNumber("Choose subject number: ");
        if (subjectNumber < 1 || subjectNumber > subjects.size()) {
            System.out.println("Invalid subject number.");
            return;
        }

        System.out.print("Enter session topic: ");
        String topic = scanner.nextLine().trim();
        if (topic.isEmpty()) {
            System.out.println("Topic cannot be empty.");
            return;
        }

        try {
            System.out.print("Enter date (YYYY-MM-DD): ");
            LocalDate date = LocalDate.parse(scanner.nextLine().trim());

            System.out.print("Enter time (HH:MM, 24-hour format): ");
            LocalTime time = LocalTime.parse(scanner.nextLine().trim());

            String subject = subjects.get(subjectNumber - 1);
            sessions.add(new StudySession(subject, topic, date, time));
            System.out.println("Study session scheduled.");
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date or time. Please use the formats shown.");
        }
    }

    private static void viewSessions() {
        if (sessions.isEmpty()) {
            System.out.println("No study sessions scheduled yet.");
            return;
        }

        System.out.println("\\nYour study sessions:");
        for (int i = 0; i < sessions.size(); i++) {
            System.out.println((i + 1) + ". " + sessions.get(i));
        }
    }

    private static void completeSession() {
        viewSessions();
        if (sessions.isEmpty()) return;

        int number = readNumber("Enter session number to mark completed: ");
        if (number < 1 || number > sessions.size()) {
            System.out.println("Invalid session number.");
            return;
        }

        sessions.get(number - 1).markCompleted();
        System.out.println("Session marked as completed.");
    }

    private static void deleteSession() {
        viewSessions();
        if (sessions.isEmpty()) return;

        int number = readNumber("Enter session number to delete: ");
        if (number < 1 || number > sessions.size()) {
            System.out.println("Invalid session number.");
            return;
        }

        sessions.remove(number - 1);
        System.out.println("Session deleted.");
    }

    private static int readNumber(String prompt) {
        System.out.print(prompt);
        try {
            int number = Integer.parseInt(scanner.nextLine().trim());
            return number;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
