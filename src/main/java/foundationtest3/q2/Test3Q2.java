package foundationtest3.q2;

class Test {

    static void main() {
        // Tous les records imbriquées sont implicitement statiques.
        StudentRecord a = new StudentRecord(1, "Sébastien"); // OK : car implicitement statique
        // StudentClass b = new StudentClass(1, "Sébastien");   // Ne compilera pas car non statique
    }

    record StudentRecord(int id, String name) {
    }

    class StudentClass {
        int id;
        String name;

        StudentClass(int id, String name) {
            this.id = id;
            this.name = name;
        }

        int id() {
            return id;
        }

        String name() {
            return name;
        }
    }
}