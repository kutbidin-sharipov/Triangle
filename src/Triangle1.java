public class Triangle1 {
    double a ;
    double b;
    double c;

public Triangle1(double a , double b , double c){
    this.a = a;
    this.b = b;
    this.c = c;
}
    public void getarea(){
         double i =(a+b+c)/2;
  double j = Math.sqrt(i*(i-a)*(i-b)*(i-c));
        System.out.println("Triangle бурч:" + j);


    }
}
