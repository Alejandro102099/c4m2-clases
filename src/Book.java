import java.time.LocalDate;

public class Book {
    //Atributos 
    private String title; //null
    private String author;
    private Integer pages; //null-> si fuera un tipo basico seria 0, los primitivos todos inicializan con un valor, los objetos no
    // Una variable de tipo objeto, no tiene ni memoria
    //Wrapper Classes: Integer -> int, Character -> char, los demas con mayuscula la letra inicial (Double,Long, Float,Boolean)
    private LocalDate publishDate;
    private String editor;
    private String category;
    
    //Constructor -> Inicializar el objeto = dentro del constructor asignarle valores a los atributos
    //Un objeto es una clase con todos sus atributos llenos, con valores, Atributos= son elementos que hacen que yo pueda diferenciar un objeto de otro
    //entonces si yo inicializo un objeto, es porque ya tengo los valores para estos datos, en este caso,si inicializo el libro vacio
    //Cual es el titulo del libro ¿?... en este caso seria "null"
    public Book(){
        title = "Las aventuras de Alejandro";
        author = "Alejandro Anacona";
        pages = 130;
        publishDate = LocalDate.now();
        editor = "McGrawHill";
        category = "Action";

    }
    //otra opcion, que deberias crear para otra opcion de creacion, otro metodo constructor

    public Book(String title, String author, Integer pages){
        // aqui debemos poner el "this.", para diferenciar entre el atributo de clase y el parametro que viene en la función
        //como tiene el mismo nombre, tenemos problemas, pero si no lo hay no es necesario utilizar el this
        // this.title es de los atributos el siguiente es del parametro, del metodo constructor Book, "String title"
        //this.title es la variable global
        this.title = title;
        this.author = author;
        this.pages = pages;
        publishDate = LocalDate.now();
        editor = "McGrawHill";
        category = "Action";

    }
    public Book(String title, String author, Integer pages, LocalDate publishDate, String editor, String category){

        this.title = title;
        this.author = author;
        this.pages = pages;
        this.publishDate = publishDate;
        this.editor = editor;
        this.category = category;
    }

    //Metodo
    // dameTuTitulo()

    public String giveMeYourTitle(){
        return this.title;
    }

    //Métodos getter -> Obtener los valores de los atributos get<atributo>()
    //cuando sepas hacer los getters da clic derecho, luego utiliza source action y generate setters y listo.
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public Integer getPages() {
        return pages;
    }

    public LocalDate getPublishDate() {
        return publishDate;
    }

    public String getEditor() {
        return editor;
    }

    public String getCategory() {
        return category;
    }
    
    // Setter -> cambiar de manera directa el valor de un atributo -> set<atributo>(TipodeDato parametro);

    /*setter category su unica función como setter es recibir un valor:"String (category)" 
    y asignarselo a la variable  this.category, yo puedo poner aqui un if, si el valor es diferente a vacio
    si el valor es diferente al que tiene actualmente o si x o y motivo
    pero el setter la idea es el valor que yo le doy como parametro y asignarselo al atributo de manera directa 
    los debemos tener en cuenta cuales debemos cambiar y cuales no, si ponemos los setter a todos le estamos dando 
    la posibilidad de que haga lo que le de la gana con su clase
    ejem= que mi libro era programacion en java, cualquier otro objeto va a poder decir, No, ya no se llama asi, se 
    llama de otra manera y ahi ya no tendria mucho sentido, de que otros objetos puedan cambiar el nombre o que otros 
    objetos de manera directa pueda cambiar, la fecha de publicacion, cuando son datos que se crearon en su momento 
    cuando se inicio y son valores que no van a cambiar Le puedo cambiar el autor a un libro? tendria sentido, no
    entonces, no deberiamos de tener un metodo setter para cambiar de manera directa el nombre del autor del libro
    Todo lo que no sea necesario mandar publico, evitemos volverlo publico. En este caso lo que yo hago es aplicar encapsulamiento
    para evitar de que las personas o cualquier otra clase o que mi clase App dentro de la estructura, dentro de las sentencias
    de la clase App, pueda modificar o manipular los valores privados de una clase que no va a tener su información privada.
    */
   /* Si el metodo que vamos a crear es solamente para obtener la información, utilizemos el patron get
   si es para asignarle el valor de manera directa utilizemos el patron set
   */
    public void setCategory(String category) {
        this.category = category;
    }
    //este metodo no recibe nada, pero esto me tiene que devolver una cadena ¿cual es la idea? del toString, es que nosotros creeemos
    //la versión cadena de esta clase, clase Book, ¿que es eso de la versión cadena, como representamos este objeto en forma de cadena? 
    //antes de llamar este toString info en nota,"Libro: titulo: "+title;-> estamos cambiando el comportamiento por defecto que tiene 
    //el metodo toString  otro metodo seria pages + "]"; "Libro[ titulo: " + title + ", autor: " + author + ", paginas: " + pages + "]";, yo puedo crear
    //una estructura o un formato en el que le puedo decir como quiero que se muestre o como quiero que se vea la información de este objeto
    // la plantilla va a decir Libro:("author")esta la cambio por "Libro: titulo=%s, autor=%s, paginas=%d, publicacion=%s, editorial=%s, categoria=%s",
    // getPublishDate() es un metodo y para convertirlo en cadena le ponemos .toString(), y si queremos paginas=%d lo podemos cambiar a cadena
    // y el que es un integer, es decir un objeto, entonces puedo llamar al .toString

    @Override
    public String toString() {
        return String.format("Libro: titulo=%s, autor=%s, paginas=%s, publicacion=%s, editorial=%s, categoria=%s",  
                getTitle(), getAuthor(), 
                getPages().toString(), getPublishDate().toString(), 
                getEditor(), getCategory());
        //return "Libro[ titulo: " + title + ", autor: " + author + ", paginas: " + pages + "]";
    }
        /*NOTA: deprecado = significa que recomiendan utilizarlo de otra manera
        Autoboxing convertir un int en un Integer si yo necesito trabajar con una variable de tipo objeto
        en este caso como pages es un tipo objeto y yo quiero guardar un valor entero como es el 100, es lo que hace 
        es  convertir este casting, esta conversión o esta adaptacion del lenguaje para que no tengamos que decirle 
        new sino que a partir del valor entero el lo que haga es hacer la transicion o la conversión a Integer
        */

        /*  Unboxing = cuando nosotros queremos hacer el caso contrario, tenemos un Integer y quiero convertirlo a un tipo
        basico de dato, tengo dos formas, lo hago de manera explicita pages.intValue(); deme el valor entero y me devuelve
        un tipo basico de datos o le puedo decir simplemente coge pages y multiplicalo por 100, pero las operaciones como +,-,/,*;
        pero las operaciones se hacen con tipos de datos basicos, entonces lo que tiene que hacer el es coger el objeto "pages"
        convertirlo en un tipo basico de datos para hacer la operación, esto es lo que llaman Unboxing, entonces Java sin necesidad
        de que nosostros tengamos que hacerlo, solo con la clase STRING y con las clases Rapper, Integer,Charapter,Byte,Short,Long,Float,Double 
        y Boolean, el haces este proceso,de que yo simplemente le doy el valor y el lo convierte en un objeto " title = "Las aventuras de Alejandro";"
        yo le doy un entero y el me lo convierte en un entero, gracias a el Autoboxing " pages = 130;".
        y cuando necesito hacer operaciones con tipos basicos de datos ahi si no dentra el String.
        tengo clases y necesito hacer una operación aritmetica, tengo que hacer el unboxing, imaginar que es como meterlo en
        una caja y sacarlo de una caja, meterlo en la clase Rapper en una clase envolvente, es lo que llamamos autoboxing
        y si tengo el objeto en una clase y necesito hacer operaciones con ella, entonces el la tiene que sacar de la caja,
        hacer la operacion y si la necesita vuelve y la mete.
        si yo hago "pages *= 100;"100 es entero, pues pages lo convierte a int, hace la multiplicación, hace el 
        autoboxing para convertirlo otra vez en clase, pages no cambia de tipo, pages sigo siendo clase 

        comandos en la terminal "cd src", "java App.java" este es para que no imprima todos los textos raros y ahi puedo ver tambien, donde tengo
        mi error "cd" nos devolvemos y luego "cd bin" en este tengo los archivos .class y ahi si podemos poner "java App", aqui ya no decimos punto
        java porque lo que quiero ejecutar es el archivo punto class ahi mas o menos nos sale Book@6ce253f1
        cuando yo tengo objetos book1,book2,book3= Book@6ce253f1 este codigo es la representacion en cadena 
        del objeto, clase:Book el @ y 6ce253f1 la representacion de los datos que el tiene en  cadena  
        como podemos cambiar esa representación por defecto, utilizando el metodo toString
        */
    
}
