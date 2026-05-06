public class rabbit implements prey,preditor{
    @Override
    public void flee(){
        System.out.println("The rabbit will flee fromt he hawk");
    }
    @Override
    public void hunt(){
        System.out.println("The rabbit will hunt down grass");
    }
}
