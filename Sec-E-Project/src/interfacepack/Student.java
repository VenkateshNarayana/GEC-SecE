package interfacepack;

public class Student implements Teacher, Coder {
    @Override
    public void teach() {
        System.out.printf("\nStudent is teaching datstructures...");
    }

    @Override
    public void code() {
        System.out.printf("\nStudent is coding java...");
    }

}
