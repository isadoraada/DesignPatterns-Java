package br.dio.gof.facade;

public class TestFacade {

    public static void main(String[] args) {

        Facade facade = new Facade();
        facade.migrateClient("Isadora", "123456789");
    }
}
