public class Principal {
    static Valores valores= new Valores();
    static Novos novos= new Novos();
    static int doubleparaint= (int) valores.getDobro();
    static float floatparadouble=valores.getVirgula();
    static long longparaint= valores.getGrande();
    static long longparachar= valores.getCaracter();
    public static void main(String args[]){
        System.out.println("Vamos converter variaveis em wrappers e testar seus limites.");
        System.out.println(valores.getPrimeiro()+" esse é um valor int.");
        System.out.println(valores.getDobro()+" esse é um valor double.");
        System.out.println(valores.getGrande()+" esse é um valor long.");
        System.out.println(valores.getVirgula()+" esse é um valor float.");
        System.out.println(valores.getBit()+" esse é um valor byte.");
        System.out.println(valores.getCaracter()+" esse é um valor char.");
        System.out.println(valores.getPequeno()+" esse é um valor short.");
        System.out.println(valores.isTeste()+" esse é um valor boolean.");
        System.out.println("Agora iremos converter todos os tipos primitivos em tipos wrapper.");
        System.out.println(novos.getPrimeiro1()+" esse é um valor Integer.");
        System.out.println(novos.getDobro1()+" esse é um valor Double.");
        System.out.println(novos.getGrande1()+" esse é um valor Long.");
        System.out.println(novos.getVirgula1()+" esse é um valor Float.");
        System.out.println(novos.getBit1()+" esse é um valor Byte.");
        System.out.println(novos.getCaracter1()+" esse é um valor Caracter.");
        System.out.println(novos.getPequeno1()+" esse é um valor Short.");
        System.out.println(novos.getTeste1()+" esse é um valor Boolean.");
        System.out.println(doubleparaint+" esse é o valor double para int.");
        System.out.println(floatparadouble+" esse é o float para double.");
        System.out.println(longparaint+" esse é o long para int.");
        System.out.println(longparachar+" esse é o long para char.");
    }
}
