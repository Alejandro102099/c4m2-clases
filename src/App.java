import java.time.LocalDate;

public class App {
    public static void main(String[] args) throws Exception {
    // Book book1 = new Book();
    // book1.author = "Alejandro Anacona"; // .author al ser privado, no lo puedo llamar en esta clase
       //Book book1 = new Book(); //esta variable es de tipo Book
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

    }   
}
