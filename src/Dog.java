public class Dog extends Animal {
    private String bread;

    public Dog(String name, Integer age, String bread){
        super(name, age);
        this.bread = bread;
    }
    
    public String getBread() {
        return bread;
    }

    public void eat(String food){
        System.out.println(getName() + " come "+food);
    }

    public void bark(){
        makeNoice();
    }
    
    // escribo makeNoice al iniciar la linea de codigo o solo make y me sale para hacerlo como metodo
    //el mismo tambien se da cuenta que va con el @Override
    @Override
    public void makeNoice() {
        System.out.println("Guau Guau");
    }

   
  

    
}
