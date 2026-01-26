import com.arodev.todo.*;
import java.util.Scanner;
import java.util.List;
import java.util.Optional;
import java.util.InputMismatchException;
import java.util.UUID;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        TaskService taskService = new TaskService();
        Task task1 = taskService.createTask("This is my Task 1", "This is a sample task.");
        Task task2 = taskService.createTask("For Task 2", "This is a sample task.");
        Task task3 = taskService.createTask("Only the Task 3", "This is a sample task.");
        Task task4 = taskService.createTask("Just simply Task 4", "This is a sample task.");
        System.out.println("Hello, World!\n Nous sommes en train d'apprendre Java.\n Ce mini projet est un gestionnaire de tâches.");
        boolean isRunning = true;
        while (isRunning) {
            try {
                System.out.print("Que voulez-vous faire ? \n 1) Ajouter une tâche \n 2) Voir toutes les tâches \n 3) Voir une tâche par ID \n 4) Marquer une tâche comme terminée \n 5) Supprimer une tâche \n 6) Rechercher une tâche par mot-clé \n  ------------------ \n 0) Quitter \n Votre choix: ");
                int reponse = scanner.nextInt();
                switch (reponse) {
                    case 1:
                        scanner.nextLine();
                        System.out.println("Ajouter une tâche");
                        System.out.print("Entrez le titre de la tâche: ");
                        String title = scanner.nextLine();
                        System.out.print("Entrez la description de la tâche: ");
                        String description = scanner.nextLine();
                        taskService.createTask(title, description);
                        System.out.println(">>>> la tâche " + title + " a été ajoutée avec succès. \n");
                        break;
                    case 2:
                        scanner.nextLine();
                        System.out.println("Voir toutes les tâches");
                        System.out.println(taskService.getAllTasks());
                        break;
                    
                    case 3:
                        scanner.nextLine();
                        System.out.println("Voir une tâche par ID");
                        System.out.print("Entrez l'ID de la tâche à voir: ");
                        if (scanner.hasNext()) {
                            // int viewTaskId = Integer.parseInt(scanner.next("[0-9]+"));
                            UUID viewTaskId = UUID.fromString(scanner.next());
                            if (viewTaskId != null) {
                                taskService.getTaskById(viewTaskId)
                                        .ifPresentOrElse(
                                                task -> System.out.println("Tâche trouvée: " + task + "\n"),
                                            () -> System.out.println("Aucune tâche trouvée avec l'ID : " + viewTaskId + "\n")
                                    );
                            }
                        } else {
                            System.out.println(">>>> Entrée invalide. Veuillez entrer un nombre correspondant à l'ID de la tâche.\n");
                            scanner.next(); 
                        }
                        break;
                    case 4:
                        scanner.nextLine();
                        System.out.println("## Marquer une tâche comme terminée ##");
                        System.out.print("Entrez l'ID de la tâche à marquer comme terminée: ");
                        // Vérification de l'entrée
                        if (scanner.hasNext()) {
                            UUID completeTaskId = UUID.fromString(scanner.next());
                            if (completeTaskId != null) {
                                taskService.getTaskById(completeTaskId)
                                        .ifPresentOrElse(
                                                task -> {
                                                    taskService.completeTask(completeTaskId);
                                                    System.out.println(">>>> La tâche avec l'ID " + completeTaskId + " a été marquée comme terminée. \n");
                                                },
                                                () -> System.out.println("Aucune tâche trouvée avec l'ID : " + completeTaskId + "\n")
                                        );
                            }
                        } else {
                            System.out.println(">>>> Entrée invalide. Veuillez entrer un nombre correspondant à l'ID de la tâche.\n");
                            scanner.next(); 
                        }
                        break;
                    case 5:
                        scanner.nextLine();
                        System.out.println("## Supprimer une tâche ##");
                        System.out.print("Entrez l'ID de la tâche à supprimer : ");
                        // Vérification de l'entrée
                        if (scanner.hasNext()) {
                            UUID deleteTaskId = UUID.fromString(scanner.next());
                            if (deleteTaskId != null) {
                                Optional<Task> taskToDelete = taskService.getTaskById(deleteTaskId);
                                taskToDelete.ifPresentOrElse(
                                        task -> {
                                            taskService.removeTaskById(deleteTaskId);
                                            System.out.println(">>>> La tâche avec l'ID " + deleteTaskId + " a été supprimée. \n");
                                        },
                                        () -> System.out.println("Aucune tâche trouvée avec l'ID : " + deleteTaskId + "\n")
                                );
                            }
                        } else {
                            System.out.println(">>>> Entrée invalide. Veuillez entrer un nombre correspondant à l'ID de la tâche.\n");
                            scanner.next(); 
                        }
                        break;
                    case 6:
                        scanner.nextLine();
                        System.out.println("Rechercher une tâche par mot-clé");
                        System.out.print("Entrez le mot-clé à rechercher: ");
                        String keyword = scanner.nextLine();
                        List<Task> results = taskService.findByKeywordInTitle(keyword);
                        if (!results.isEmpty()) {
                            System.out.println(">>>> Tâches trouvées : ");
                            results.forEach(System.out::println);
                        } else {
                            System.out.println(">>>> Aucune tâche trouvée avec le mot-clé \"" + keyword + "\"");
                        }
                        break;
                    case 0:
                        isRunning = false;
                        break;
                    default:
                        System.out.println(">>>> Option invalide. Veuillez réessayer en saisissant un nombre correspondant à une option du menu.");
                }

            }catch (InputMismatchException e) {
                System.out.println(">>>> Entrée invalide. Veuillez entrer un nombre correspondant à une option.\n");
                scanner.nextLine(); 
            }
        }
        System.out.println(">>>> Merci d'avoir utilisé le gestionnaire de tâches. Au revoir!");
        scanner.close();
    }
}


