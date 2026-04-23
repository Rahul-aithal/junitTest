package rahul;
public class App  {

    public  int add(int a, int b) {
        return a + b;
    }
        public  int sub(int a, int b) {
        return a - b;
    }
        public  int multiply(int a, int b) {
        return a * b;
    }
        public  int div(int a, int b) throws ArithmeticException {
        if(b==0){
            throw new ArithmeticException("Cannot be divide by zero"); 
        }else{
        return a / b;
    }}
}
