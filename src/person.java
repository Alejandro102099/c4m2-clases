public class Person {
    //Atributes 
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;

    //Constructors
    public Person() {
        this("Jhon", "Doe");
    
    }

    public Person(String firstName, String lastName) {
        this(firstName, lastName, "jhon.doe@email.com","5551110000");
        
    }

    public Person(String firstName, String lastName, String email) {
        this(firstName, lastName, email, "555111000");
        
    }

    public Person(String firstName, String lastName, String email, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    //Getter
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    //Setters
    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    @Override
    public String toString() {
        return String.format("Person: fullName=%s %s, email=%s, phone=%s", 
            firstName, lastName, email, phoneNumber );
    }
    
    /*
     NOTA:
     imaginar que este constructor 
      public person(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = "5551110000";
        }
       lo que haga es completar el dato que me falta para llamar este constructor
        public person(String firstName, String lastName, String email, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
       }
      * es decir, es como si yo le dijera, que cuando llamen a person, llame a este otro metodo person y le voy a mandar el 
      firstName, lastName, el email que viene como parametro y por ultimo coloco un numero de telefono por defecto, quedando asi
      Person(firstName, lastName, email,"5551110000")
      y no necesitaria hacer 
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = "5551110000";
        porque, porque lo que yo estoy diciendo es, si llaman este constructor, que tiene estos 3 parametros
        public person(String firstName, String lastName, String email) 
        llame al otro constructor que recibe 4 parametros y en el cuarto parametro colocale este valor "5551110000"
         //Constructors
      public Person() {
        Person("Jhon", "Doe");
     de esa manera reducimos la cantidad de codigo, pero me sale eror al llamar el constructor Person, que sera?
     los constructores se pueden llamar solo con "New" new, pero yo estoy en un constructor, no puedo llamar new porque seria
     crear otro objeto, yo solo lo que quiero es usar otro constructor de la misma clase. Entonces en vez de utilizar el nombre
     del constructor, voy a colocar esta palabra this sin punto= this("Jhon", "Doe");
     que es this como si fuera una funcion, es llamar otro constructor de la misma clase, this como funcion significa
     llamame otro constructor que se encuentra dentro de la misma clase.
     this con punto hace referencia a un atributo o a un metodo dentro de la clase
     */
    
    
}
