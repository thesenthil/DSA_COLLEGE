/* returnType methodName(parameters) {
    if(baseCondition) {
        return value;
    }

    return methodName(smallerInput);
}
*/

public class Main { 
    // function calling itself
    public static void show(int counter) {        
        // show() exactly 5 times
        if(counter <= 5) {
            System.out.println("show() - " + counter);
            // recursive call
            show(counter += 1);
        }
    }
    public static void main(String[] args) {        
        // initial function call
        show(1);
    }
}