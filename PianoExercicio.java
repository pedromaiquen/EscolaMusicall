public class PianoExercicio extends InstrumentosMusicais{
    private int numeroTeclas;

    public PianoExercicio(String nome, String material, int numeroTeclas) {
        super(nome, material);
        this.numeroTeclas = numeroTeclas;
    }
    @Override
    public void tocar() {
        System.out.println("Soando uma bela melodia no " + nome + " com " + numeroTeclas + " teclas...");
        System.out.println("Executando uma sonata classica ");
    }
    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a tensao das cordas internas do piano ");
    }
    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Numero de teclas: " + numeroTeclas);
    }
    public int getNumeroTeclas() {
        return numeroTeclas;
    }
}
