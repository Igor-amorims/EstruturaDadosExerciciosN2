package ListaaFilasPilhasDeques;

public class Exerc4Aluno {
    private String matricula;
    private String nome;
    private int idade;
    private Exerc4Aluno proximo;

    public Exerc4Aluno(String matricula, String nome, int idade) {
        this.matricula = matricula;
        this.nome = nome;
        this.idade = idade;
        this.proximo = null;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public Exerc4Aluno getProximo() {
        return proximo;
    }

    // Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setProximo(Exerc4Aluno proximo) {
        this.proximo = proximo;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "matricula='" + matricula + '\'' +
                ", nome='" + nome + '\'' +
                ", idade=" + idade +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Exerc4Aluno aluno = (Exerc4Aluno) obj;
        return matricula != null ? matricula.equals(aluno.matricula) : aluno.matricula == null;
    }

    @Override
    public int hashCode() {
        return matricula != null ? matricula.hashCode() : 0;
    }
}