import java.util.Stack;

public class Pila {
    private Stack<Integer> pila;

    public Pila() {
        pila = new Stack<>();
    }

    public boolean esVacia() {
        return pila.isEmpty();
    }

    public void push(int num) {
        pila.push(num);
    }

    public Integer pop() throws Exception {
        if (esVacia()) throw new Exception("La pila está vacía");
        return pila.pop();
    }

    public Integer peek() throws Exception {
        if (esVacia()) throw new Exception("La pila está vacía");
        return pila.peek();
    }

    public int size() {
        return pila.size();
    }
}
