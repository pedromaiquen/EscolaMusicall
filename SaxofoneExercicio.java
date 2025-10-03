public class SaxofoneExercicio extends InstrumentosMusicais{
    private String tipo;

    public SaxofoneExercicio(String nome, String material, String tipo) {
        super(nome, material);
        this.tipo = tipo;
    }

    @Override
    public void tocar() {
    System.out.println("Tocando jazz suave no" + super.getNome() + " " + tipo + "...");
    System.out.println("Melodia envolvente no saxofone. ");
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a embocadura do saxofone.");
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Tipo: " + tipo);
    }
    public String getTipo() {
        return tipo;
    }
}
