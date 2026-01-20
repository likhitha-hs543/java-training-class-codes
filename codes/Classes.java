public class Classes {
    public static class A {
        public void display() {
            System.out.println("This is class A called by B");
        }
    }

    public static class B {
        public void display() {
            A a = new A();
            a.display();
            System.out.println("This is class B called by C");
        }
    }

    public static class C {
        public void displayAB() {
            B b = new B();
            b.display();
        }
    }
}

public static void main(String args[]) {
    Classes.C c = new Classes.C();
    // Classes.B b = new Classes.B();
    c.displayAB();
    // b.display();
}


// C is not extending B, and B is not extending A.
// So, there is no is-a (inheritance) relationship here.

// Instead:
// B creates an object of A and uses its method → this is has-a relationship (composition/association).
// C creates an object of B and uses its method → again a has-a relationship.

// So in short:
// B has-a A
// C has-a B