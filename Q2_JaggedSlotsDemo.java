public class Q2_JaggedSlotsDemo {
    public static void main(String[] args) {
        String[][] doctorSlots = new String[3][];
        doctorSlots[0] = new String[]{"09:00", "09:30", "10:00", "10:30"};
        doctorSlots[1] = new String[]{"10:00", "10:30"};
        doctorSlots[2] = new String[]{"09:00", "10:00", "11:00"};

        for (int i = 0; i < doctorSlots.length; i++) {
            System.out.print("Doctor " + (i + 1) + " slots: ");
            for (String s : doctorSlots[i]) {
                System.out.print(s + " ");
            }
            System.out.println();
        }
    }
}
