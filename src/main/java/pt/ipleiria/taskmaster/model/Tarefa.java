package pt.ipleiria.taskmaster.model;

public class Tarefa {

    //--------------------------------------------------------
    // Atributos
    //--------------------------------------------------------
    private int id;
    private String titulo;
    private String descricao;
    private String categoria;
    private Prioridade prioridade;
    private String prazo;   // formato "dd/MM/yyyy"
    private Estado estado;


    //--------------------------------------------------------
    // Construtor
    //--------------------------------------------------------
    public Tarefa(int id, String titulo, String descricao,
                  String categoria, Prioridade prioridade, String prazo) {
        this.id         = id;
        this.titulo     = titulo;
        this.descricao  = descricao;
        this.categoria  = categoria;
        this.prioridade = prioridade;
        this.prazo      = prazo;
        this.estado     = Estado.PENDENTE; // começa sempre como PENDENTE
    }


    //--------------------------------------------------------
    // Getters
    //--------------------------------------------------------
    public int getId()               { return id; }
    public String getTitulo()       { return titulo; }
    public String getDescricao()    { return descricao; }
    public String getCategoria()    { return categoria; }
    public Prioridade getPrioridade() { return prioridade; }
    public String getPrazo()         { return prazo; }
    public Estado getEstado()        { return estado; }


    //--------------------------------------------------------
    // Setters
    //--------------------------------------------------------
    public void setId(int id)                 { this.id         = id; }
    public void setTitulo(String titulo)       { this.titulo     = titulo; }
    public void setDescricao(String descricao) { this.descricao  = descricao; }
    public void setCategoria(String categoria) { this.categoria  = categoria; }
    public void setPrioridade(Prioridade p)   { this.prioridade = p; }
    public void setPrazo(String prazo)         { this.prazo      = prazo; }
    public void setEstado(Estado estado)       { this.estado     = estado; }

}