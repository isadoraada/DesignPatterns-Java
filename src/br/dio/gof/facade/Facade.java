package br.dio.gof.facade;

import br.dio.gof.subsistem1.crm.CrmService;
import br.dio.gof.subsistem2.cep.PostalCodeAPI;


public class Facade {

    public void migrateClient(String name, String postalCode) {

        PostalCodeAPI cepAPI = PostalCodeAPI.getInstancia();

        String city = cepAPI.getInstancia().nameOfCity(postalCode);
        String state = cepAPI.getInstancia().nameOfState(postalCode);

        CrmService.createCustomer(name, postalCode, city, state);
    }

}
