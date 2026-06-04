public class Aluno extends pessoa{

    private String matricula;

    public Aluno(String nome, String CPF, String matricula){
        super(nome, CPF);
        this.matricula = matricula;

    }
    public String getMatricula(){
        return matricula;

    }
    public void setMatricula(String novaMatricula){
        matricula = novaMatricula;
    }
    @override
    public String toString(){
        return "Aluno: " + getNome() + ", CPF: " + getCPF() + ", matricula: " +
        matricula;

    
    }
    @override
    public void ExibirMensagem(){
        System.out.printnln("Bem vindo, aluno " + getNome() + "!");
    }
