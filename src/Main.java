public class Main {
    public static void main(String[] args) {
        AransemenLagu lagu = new AransemenLagu("Melodi Hati");

        lagu.aturAransemen();
        
        // Improvisasi Saxophone
        Instrument SaxophoneImprovisasi = new Instrument() {
            @Override
            public void mainkan(String judulLagu) {
                System.out.println("Saxophone memainkan improvisasi " + judulLagu + " dengan nada tinggi dan tempo 110 BPM");
            }
        };
        
        // Menjalankan improvisasi
        lagu.improvisasi(SaxophoneImprovisasi);
    }
}