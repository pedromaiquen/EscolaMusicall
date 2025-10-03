public class ViolaoExercicio extends InstrumentosMusicais {
    private int numeroCordas;

    public ViolaoExercicio(String nome, String material, int numeroCordas) {
        super(nome, material);
        this.numeroCordas = numeroCordas;
    }

    @Override
    public void tocar() {
        System.out.println("Tocando notas suaves no " + nome + " com " + numeroCordas + "cordas...");
        System.out.println("Dedilhando uma melodia romantica no violao");
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a tensao das " + numeroCordas + " cordas.");
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Numero de cordas: " + numeroCordas);
    }

    public int getNumeroCordas() {
        return numeroCordas;
    }
}
