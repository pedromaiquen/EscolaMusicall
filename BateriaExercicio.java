public class BateriaExercicio extends InstrumentosMusicais{
    private int numeroPecas;

    public BateriaExercicio(String nome, String material, int numeroPecas) {
        super(nome, material);
        this.numeroPecas = numeroPecas;
    }
    @Override
    public void tocar() {
        System.out.println("Marcando o ritmo na " + nome + " com " + + this.getNumeroPecas() + " pecas");
        System.out.println(" Boom! Tas! Boom! Tas!");
    }
    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a tensao das peles dos tambores.");
    }
    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Numero de pecas " + getNumeroPecas());
    }
    public int getNumeroPecas() {
        return numeroPecas;
    }
}
