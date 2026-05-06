public class Triangle extends Shape{
    int length,height;
    Triangle(int length,int height){
        this.length=length;
        this.height=height;
    }
    @Override
    double area(){
        return 0.5*length*height;
    }
}
