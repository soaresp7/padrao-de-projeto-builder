public class Aluno {

    private String nome;
    private String cpf;
    private String curso;
    private String cidadeNatal;
    private int idade;
    private Double duracaoCurso;

    protected Aluno() {
    }

    public String getNome(){
        return nome;
    }


    public void setNome(String nome){
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public Double getDuracaoCurso() {
        return duracaoCurso;
    }

    public void setDuracaoCurso(Double duracaoCurso) {
        this.duracaoCurso = duracaoCurso;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCidadeNatal() {
        return cidadeNatal;
    }

    public void setCidadeNatal(String cidadeNatal) {
        this.cidadeNatal = cidadeNatal;
    }



    @Override
    public String toString() {
        return "Aluno{" +
                "Nome='" + nome + '\'' +
                "Cpf='" + cpf + '\'' +
                "Curso='" + curso + '\'' +
                "CidadeNatal='" + cidadeNatal + '\'' +
                "Idade=" + idade +
                "DuracaoCurso=" + duracaoCurso +
                '}';
    }
}
