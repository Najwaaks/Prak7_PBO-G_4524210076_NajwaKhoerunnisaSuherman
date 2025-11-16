import java.util.ArrayList;

// class utama ArasesmenLagu
public class AransemenLagu { 
    String judulLagu; // atribut judulLagu
    ArrayList<Instrument> daftarInstrument = new ArrayList<>(); // ArrayList

    public AransemenLagu(String judulLagu) { // constructor
        this.judulLagu = judulLagu;
    }

    // method aturAransemen
    public void aturAransemen() { 

        Instrument piano = new Instrument() {
            @Override
            public void mainkan(String judulLagu) { // anonymous class piano
                System.out.println("Piano memainkan " + judulLagu + " dengan melodi lembut tempo 80 BPM");
            }
        };

        Instrument gitar = new Instrument() {
            @Override
            public void mainkan(String judulLagu) { // anonymous class gitar
                System.out.println("Gitar memainkan " + judulLagu + " dengan ritme cepat tempo 120 BPM");
            }
        };

        Instrument drum = new Instrument() {
            @Override
            public void mainkan(String judulLagu) { // anonymous class drum
                System.out.println("Drum memainkan " + judulLagu + " dengan ketukan dinamis tempo 100 BPM");
            }
        };

        // ArrayList
        daftarInstrument.add(piano);
        daftarInstrument.add(gitar);
        daftarInstrument.add(drum);

        for (Instrument Instrument : daftarInstrument) { // jalankan semua instrument
            Instrument.mainkan(judulLagu);
        }
    }

    public void improvisasi(Instrument InstrumentImprovisasi) { // method improvisasi
        System.out.println("=== Improvisasi ===");
        InstrumentImprovisasi.mainkan(judulLagu); // menjalankan mainkan()
    }
}
