package br.dio.gof.subsistem1.crm;

public class CrmService {

    private CrmService() {
        super();
    }

    public static void createCustomer(String name, String postalCode, String state, String city) {
        System.out.println("Cliente salvo no sistema de CRM");
    }

}
