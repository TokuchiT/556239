package Generics1.igra;

public class Test {
    public static void main(String[] args) {
        Schooler schooler1 = new Schooler("Ivan", 13);
        Schooler schooler2 = new Schooler("Mariya", 15);

        Student student1 = new Student("Nikolay", 20);
        Student student2 = new Student("Kseniya", 18);

        Employee employee1 = new Employee("Zaur", 32);
        Employee employee2 = new Employee("Mikhail", 47);
        Employee employee3 = new Employee("Gennady", 53);
        Employee employee4 = new Employee("Akexandr", 36);

        Team <Schooler> schoolerTeam = new Team<>("Dragons");
        schoolerTeam.addNewParticipant(schooler1);
        schoolerTeam.addNewParticipant(schooler2);

        Team <Student> studentTeam = new Team<>("danceOCC");
        studentTeam.addNewParticipant(student1);
        studentTeam.addNewParticipant(student2);

        Team <Employee> employeeTeam1 = new Team<>("Rabotyagi");
        employeeTeam1.addNewParticipant(employee1);
        employeeTeam1.addNewParticipant(employee2);

        Team <Employee> employeeTeam2 = new Team<>("Zhiguli");
        employeeTeam2.addNewParticipant(employee3);
        employeeTeam2.addNewParticipant(employee4);

        employeeTeam1.playWith(employeeTeam2);
    }
}
