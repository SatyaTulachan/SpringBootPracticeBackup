public class Rectangle implements Resizable{
    private int width;
    private int height;
    private int x;
    private int y;
    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }
    public void beforeCallingResize(){
        System.out.println("Height="+height);
        System.out.println("Width="+width);
    }
    public void resizeWidth(int width) {
        this.width = width;
    }
    public void resizeHeight(int height) {
        this.height = height;
    }
    public void afterCallingResize(){
        System.out.println("Height="+height);
        System.out.println("Width="+width);
    }

}
