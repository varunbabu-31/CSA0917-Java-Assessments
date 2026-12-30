public class Q7_PolymorphismDemo {
    static class BasePatient {
        String name;
        BasePatient(String name) { this.name = name; }
        int getPriority() { return 4; }
        double calculateFee(double base) { return base; }
    }
    static class EmergencyPatient extends BasePatient {
        EmergencyPatient(String name) { super(name); }
        @Override int getPriority() { return 1; }
        @Override double calculateFee(double base) { return base * 1.25; }
    }
    static class AppointmentPatient extends BasePatient {
        AppointmentPatient(String name) { super(name); }
        @Override int getPriority() { return 3; }
        @Override double calculateFee(double base) { return base; }
    }
    public static void main(String[] args) {
        BasePatient[] queue = {
            new BasePatient("Karthik"),
            new EmergencyPatient("Lakshmi"),
            new AppointmentPatient("Meena")
        };
        for (BasePatient p : queue) {
            System.out.println(p.name + " | Priority: " + p.getPriority() + " | Fee: Rs." + p.calculateFee(400.0));
        }
    }
}
