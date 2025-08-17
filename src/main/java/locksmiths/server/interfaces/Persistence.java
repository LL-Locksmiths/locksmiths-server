package locksmiths.server.interfaces;


//TODO implementar os métodos que serão inseridos pelas classes
//ex: createRegister() --> Seria implementado pelas classes

//A ideia de interface é uma classe central que permite com que outras classes implementem seus métodos
//dessa forma vou combinar os princípios de ‘interface’ + polimorfismo, de forma que vou instanciar a classe Persistence em vez de instanciar uma classe concreta tipo PostgreSQL ou MySQL, dessa forma consigo mudar sem ter que mexer no código, isso vai com os princípios de abeto/fechado do SOLID também, está abeto para novas features, mas fechado para alterações
//Vou ter que trabalhar com tipos generics porque não quero chumbar código como ex: createRegister(User user), dessa forma a ‘interface’ seria obrigada a trabalhar com apenas a classe ‘User’, dessa forma quando eu for utilizar a class Persistence eu indico qual objeto eu estarei a usar para implementar

public interface Persistence<T> {
    boolean create(T record);
    T findById(Long id);
    boolean update(Long id, T record);
    boolean delete(Long id);
}
