package br.dio.gof.subsistem2.cep;

public class PostalCodeAPI {

    private static PostalCodeAPI instancia = new PostalCodeAPI();

    private PostalCodeAPI() {
        super();
    }

    public static PostalCodeAPI getInstancia() {
        return instancia;
    }

    public String nameOfCity(String postalCode) {
        return "Recife";
    }

    public String nameOfState(String postalCode) {
        return "Pernambuco";
    }

}
