package sample;

class Parent {
    static void show() { System.out.print("Parent "); }
    void display() { System.out.print("ParentDisp "); }
}

class Child extends Parent {
    static void show() { System.out.print("Child "); }
    @Override
    void display() { System.out.print("ChildDisp "); }
}

public class Test {
    public static void main(String[] args) {
        Parent obj = new Child();
        obj.show();
        obj.display();
    }
}