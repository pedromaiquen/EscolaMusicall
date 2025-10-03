import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class EscolaMusical {
    public static void main(String[] args) {
        System.out.println(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.out.println("Iniciar a Orquestra");

        InstrumentosMusicais[] banda = new InstrumentosMusicais[4];

        banda[0] = new ViolaoExercicio("Tajima", "Acacia", 6);
        banda[1] = new PianoExercicio("Piano de cauda", "Cristal", 88);
        banda[2] = new BateriaExercicio("Bateria Acustica", "Madeira e metal", 5);
        banda[3] = new SaxofoneExercicio("Saxofone", "Latao", "Alto");

        EscolaMusical escola = new EscolaMusical();

        escola.apresentar(banda);
        escola.contarInstrumentosPorTipo(banda);    }
        public void apresentar(InstrumentosMusicais[] banda){
            System.out.println("=== A ORQUESTRA VAI COMECAR ===\n");

            System.out.println("--- Afinacao dos instrumentos ---");
            for (InstrumentosMusicais instrumento : banda) {
                instrumento.afinar();
            }
            System.out.println();

            System.out.println(" ---- Instrumentos comecaram a tocar ----");
            for (InstrumentosMusicais instrumento : banda) {
                instrumento.tocar();
            }
            System.out.println();

            System.out.println(" ------ Mostrando informacoes dos instrumentos ------ ");
            //Tocando de forma individual e mostrando o metodo de informaçoes.
            for (int i = 0; i < banda.length; i++) {
                System.out.println("Instrumento musical " + (i +1) + " : ");
                banda[i].mostrarInformacoes();
                System.out.println();
            }
        }

        public void contarInstrumentosPorTipo (InstrumentosMusicais[] instrumentos){
            System.out.println("\n=== ESTATISTICAS DA ORQUESTRA ===");

            int violoes = 0, pianos = 0, baterias = 0, saxofones = 0, outros = 0;

            for (InstrumentosMusicais instrumento : instrumentos) {
                if (instrumento instanceof ViolaoExercicio) {
                    violoes++;
                } else if (instrumento instanceof PianoExercicio) {
                    pianos++;
                } else if (instrumento instanceof BateriaExercicio) {
                    baterias++;
                } else if (instrumento instanceof SaxofoneExercicio) {
                    saxofones++;
                } else {
                    outros++;
                }
            }

            System.out.println("Total de instrumentos: " + instrumentos.length);
            System.out.println("Violoes: " + violoes);
            System.out.println("Baterias: " + baterias);
            System.out.println("Saxofones: " + saxofones);
            System.out.println("Outros: " + outros);
        }
}