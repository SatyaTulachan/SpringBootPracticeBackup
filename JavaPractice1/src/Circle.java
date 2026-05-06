class Circle{
    private  double radius;
    double getRadius(){
        return radius;
    }
    void setRadius(double radius){
        this.radius = radius;
    }
    double calculateArea(){
        return Math.PI*Math.pow(radius,2);
    }
    double calculatePerimeter(){
        return 2*Math.PI*Math.pow(radius,2);
    }
}