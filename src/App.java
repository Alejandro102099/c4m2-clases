import java.time.LocalDate;

public class App {
    public static void main(String[] args) throws Exception {
    // Book book1 = new Book();
    // book1.author = "Alejandro Anacona"; // .author al ser privado, no lo puedo llamar en esta clase
       //Book book1 = new Book(); //esta variable es de tipo Book

       // oldMethod(); //este es mi metodo viejo y lo voy a ignorar

    /* 
    Nota: va a tener los objetos de tipo libro, book1 en esta variable guardo un objeto de tipo libro Book
    si quiero crear un libro que tengo que hacer? inicializarlo, como llamo al constructor, con New y el nombre del constructor
    La palabra "New" para los objetos,es la que hace la tarea de decirle o de ir y recervar la memoria, dejarle el espacio ya disponible para 
    crear el objeto,llama al metodo constructor, se supone que el constructor deberia inicializar las variables de la clase Book y despues que las tiene 
    inicializadas, las guarda en memoria y ahora si creo una variable "book1" que me guarda todo ese paquete completo, el objeto completo
    new LocalDate(2015, 10, 21), al dar ctrl + click en LocalDate vemos que este constructor es de tipo privado
      private LocalDate(int year, int month, int dayOfMonth) {
        this.year = year;
        this.month = (short) month;
        this.day = (short) dayOfMonth;
    }
    esto es porque no quieren que creemos objetos con este mecanismo, entonces lo cambiamos por 
    LocalDate.of y llenamos los parametros  LocalDate.of(2015, 10, 21), esto se utiliza para una fecha especifica
     publishDate = LocalDate.now(); con el metodo .now() me devuelve la fecha del sistemal
    */
    animalSample();

    }
    /*
    Nota:  Animal animal1 = new Dog("Buddy", 3, "Labrador");
    este error se suele cometer, en este caso la variable animal es de tipo Animal, que metodos y atributos tiene
    tiene el gateAge(),getName(),makeNoice(),Sleep() y los metodos de Object
    que paso con los metodos del perro? la clase padre (Animal) no sabe que define los hijos (Dog)
    como hago para que a partir de un objeto padre, se pueda convertir en un hijo, con el Casting, el casting se hace
    con unos () antes de la variable o antes del valor, entre ()coloco el tipo de dato al que lo quiero convertir, en 
    este caso que lo convierta a Dog, (Dog) animal1 .eat("Concentrado"); y esto (Dog) animal1 vuelve algo que deberia 
    ser un perro, pero como no lo tengo en una variable lo voy a meter dentro de (), ((Dog)) animal1
    y simplemente le digo que este objeto, llame al metodo eat: ((Dog) animal1).eat("Concentrado");
    y a este objeto, esta conversion de objeto llamen el metodo bark:
        ((Dog) animal1).eat("Concentrado");
        ((Dog) animal1).bark();
    ejecutamos, ya el encuentra, en la parte perro de ese objeto la parte eat y tambien el bark
    es recomendable utilizar Dog, si utilizo Animal es porque no me interesan los atributos y metodos especificos,
    quiero llamar los metodos y atributos del padre.
    makeNoice() esta llamando la verdsion animal del perro, la implementación del animal o la implementación de perro?
    Es la del perro porque hace Gua Gua, porque pasa esto?
    1. porque el perro hizo sobreescritura
    2. del perro, porque es un perro, a pesar de que solamente estoy mirando la version animal del perro, el objeto 
    que es ? un perro, entonces cuando yo llamo la funcion, no voy a llamar la funcion del papá, voy a llamar la del perro
    y cuando yo le digo Sleep? que metodo llama, la del papa o la del perro? la del perro, pero como el perro no la 
    sobreescribio, realmente estoy llamando la de quien, la del papa.

    RECORDAR = Cuando yo tengo un objeto o cuando creo un objeto, todos los atributos y metodos que voy a trabajar, son los
    de, el objeto. Pero cuando ese objeto hereda de otro, los metodos y atributos publicos, que tiene ese objeto, va a ser 
    parte ahora del objeto hijo o en este caso del perro. Tanto el metodo makeNoice como Sllep se convierten en metodos 
    del perro, de la clase hijo, pero la clase hijo cambio el comportamiento, modifico el comportamiento de makeNoice
    entonces, de la parte animal del perro le digo haga ruido, el no va a utilizar la implementación de animal, el
    va a decir "ey señor perro, usted que es un animal, haga ruido" y el como animal, dijo que sobreescribio la forma de 
    hacer ruido y entonces va a utilizar su propia implementación.

    Este tipo de casting no es recomendado y tratar de no hacerlo nunca.

     */
    private static void animalSample(){
        
        Dog animal1 = new Dog("Buddy", 3, "Labrador");
        System.out.println("Nombre: "+animal1.getName());
        animal1.makeNoice();
        animal1.eat("Concentrado");
        animal1.bark();
        animal1.sleep();

        Cat animal2 = new Cat("Garfiel", 10);
        System.out.println("Nombre: "+animal2.getName());
        animal2.makeNoice();
        animal2.eat("Ratones");
        animal2.scrath();
        animal2.sleep();


    }

    private static void oldMethod() {
        var book1 = new Book();
        var book2 = new Book("Programacion en java", "Pedro Martinez", 900);
        var book3 = new Book("Learn English", "Jhon Doe", 500,
                LocalDate.of(2015, 10, 21),
                "English School", "Aprendizaje");

       //System.out.println(book1.dameTuTitulo());
        System.out.println(book1);
        System.out.println(book2);
        System.out.println(book3);

        var person1 = new Person("Alejandro", "Anacona");
        System.out.println(person1);
    }   
}
