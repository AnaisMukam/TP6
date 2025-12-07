package fr_3il.tp6;

/**
 * Gère une liste d'étudiants et fournit des méthodes de calcul.
 */
public class StudentManager {
    public Student[] students;

    public StudentManager() {
        students = new Student[3];
        students[0] = new Student("Alice", new int[]{12, 15, 9});
        students[1] = new Student("Bob", new int[]{8, 10});
        students[2] = new Student("Charlie", new int[]{14, 14, 13});
    }

    /** Calcule la moyenne de toutes les notes de la classe
     * @return la moyenne
     *  */
    public double classAverage() {
        double sum = 0;
        int count = 0;
        for (Student student : students) {
            for (int grade : student.notes) {
                sum += grade;
                count++;
            }
        }
        return (count == 0) ? 0 : sum / count;
    }

    /** Calcule la meilleure moyenne parmi les étudiants */
    public double bestAverage() {
        double best = 0;
        for (Student student : students) {
            double avg = computeAverage(student.notes);
            if (avg > best) {
                best = avg;
            }
        }
        return best;
    }

    /** Affiche les étudiants, leurs notes et leur moyenne */
    public void printStudents() {
        System.out.println("Liste des étudiants :");
        for (Student student : students) {
            System.out.println("- " + student.name);
            System.out.println("Notes :");
            for (int grade : student.notes) {
                System.out.println(grade);
            }
            System.out.println("Moyenne : " + computeAverage(student.notes));
            System.out.println("----------------");
        }
    }

    /** Méthode pour calculer la moyenne d'un tableau de notes */
    private double computeAverage(int[] grades) {
        if (grades.length == 0) return 0;
        double sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return sum / grades.length;
    }
}