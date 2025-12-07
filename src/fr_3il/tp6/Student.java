package fr_3il.tp6;

/**
 * Représente un étudiant avec un nom et un tableau de notes.
 */
public class Student {
    public String name;   // nom de l'étudiant
    public int[] notes;   // tableau de notes

    /**
     * Constructeur de Student.
     * @param n nom de l'étudiant
     * @param notes tableau des notes
     */
    public Student(String n, int[] notes) {
        this.name = n;        // correction : utiliser le paramètre n
        this.notes = notes;
    }
}