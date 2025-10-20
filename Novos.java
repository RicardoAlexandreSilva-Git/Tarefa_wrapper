public class Novos {
    static Valores valores= new Valores();

    private Integer primeiro1;
    private Double dobro1;
    private Float virgula1;
    private Long grande1;
    private Boolean teste1;
    private Character caracter1;
    private Byte bit1;
    private Short pequeno1;

    public Integer getPrimeiro1() {
        return primeiro1= valores.getPrimeiro();
    }

    public void setPrimeiro1(Integer primeiro1) {
        this.primeiro1 = valores.getPrimeiro();
    }

    public Double getDobro1() {
        return dobro1 = valores.getDobro();
    }

    public void setDobro1(Double dobro1) {
        this.dobro1 = dobro1;
    }

    public Float getVirgula1() {
        return virgula1= valores.getVirgula();
    }

    public void setVirgula1(Float virgula1) {
        this.virgula1 = virgula1;
    }

    public Long getGrande1() {
        return grande1= valores.getGrande();
    }

    public void setGrande1(Long grande1) {
        this.grande1 = grande1;
    }

    public Boolean getTeste1() {
        return teste1=valores.isTeste();
    }

    public void setTeste1(Boolean teste1) {
        this.teste1 = teste1;
    }

    public Character getCaracter1() {
        return caracter1=valores.getCaracter();
    }

    public void setCaracter1(Character caracter1) {
        this.caracter1 = caracter1;
    }

    public Byte getBit1() {
        return bit1= valores.getBit();
    }

    public void setBit1(Byte bit1) {
        this.bit1 = bit1;
    }

    public Short getPequeno1() {
        return pequeno1= valores.getPequeno();
    }

    public void setPequeno1(Short pequeno1) {
        this.pequeno1 = pequeno1;
    }
}
