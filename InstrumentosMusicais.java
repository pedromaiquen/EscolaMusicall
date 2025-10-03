public abstract class InstrumentosMusicais {
    protected String nome;
    protected String material;

    public InstrumentosMusicais(String nome, String material) {
        this.nome = nome;
        this.material = material;
    }

    //Metodo abstrato que deve ser implementado pela subclasse
    public abstract void tocar();

    //Dois metodos concretos que podem ser usados pelas subclasses
    public void afinar() {
        System.out.println("Afinando o " + nome + "...");
    }

    public void mostrarInformacoes() {
        System.out.println("Instrumento: " + nome);
        System.out.println("Material: " + material);
    }

    //Getters
    public String getNome() {
        return nome;
    }
    public String getMaterial() {
        return material;
    }
}