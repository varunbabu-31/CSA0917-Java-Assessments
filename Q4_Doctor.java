public class Q4_Doctor {
    private final String doctorId;
    private String name;
    private String specialisation;
    private double consultationFee;

    public Q4_Doctor(String doctorId, String name, String specialisation, double fee) {
        if (doctorId == null || doctorId.isBlank()) throw new IllegalArgumentException("Blank ID");
        if (fee < 0) throw new IllegalArgumentException("Fee cannot be negative");
        this.doctorId = doctorId.trim();
        this.name = name.trim();
        this.specialisation = specialisation;
        this.consultationFee = fee;
    }

    public Q4_Doctor(String doctorId, String name, String specialisation) {
        this(doctorId, name, specialisation, 300.0);
    }

    public double getConsultationFee() { return consultationFee; }
    public String getDoctorId() { return doctorId; }
    public String getName() { return name; }
    public String getSpecialisation() { return specialisation; }

    public static void main(String[] args) {
        Q4_Doctor d1 = new Q4_Doctor("D101", "Dr. Rao", "General Medicine", 400.0);
        Q4_Doctor d2 = new Q4_Doctor("D102", "Dr. Meera", "Pediatrics");
        System.out.println(d1.getName() + " - Rs." + d1.getConsultationFee());
        System.out.println(d2.getName() + " - Rs." + d2.getConsultationFee());
    }
}
