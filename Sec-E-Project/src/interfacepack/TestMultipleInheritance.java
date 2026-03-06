package interfacepack;

public class TestMultipleInheritance {
    public static void main(String[] args) {
        Student student = new Student();
        student.teach();
        student.code();
        Coder coder = student; // Upcasting to Coder interface
        coder.code();
        Teacher teacher = student; // Upcasting to Teacher interface
        teacher.teach();
    }
}
