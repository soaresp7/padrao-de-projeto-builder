public class AlunoBuilder {

    private Aluno aluno;

    private AlunoBuilder(){
        aluno = new Aluno();
    }



    public  static  AlunoBuilder buider(){
        return  new AlunoBuilder();
    }


    public AlunoBuilder cpf(String cpf){
       this.aluno.setCpf(cpf);

       return this;
    }


    public AlunoBuilder curso(String curso){
        this.aluno.setCurso(curso);

        return this;
    }


    public AlunoBuilder cidadeNatal(String cidadeNatal){
        this.aluno.setCidadeNatal(cidadeNatal);

        return this;
    }


    public AlunoBuilder nome(String nome){
        this.aluno.setNome(nome);

        return this;
    }


    public void printarObj(){
        System.out.println(this.aluno);
    }



    public AlunoBuilder idade(int idade){
        this.aluno.setIdade(idade);

        return this;
    }

    public AlunoBuilder nome(Double duracaoCurso){
        this.aluno.setDuracaoCurso(duracaoCurso);

        return this;
    }















}
