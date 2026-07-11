void main() {

    // try / catch

    try {

    } catch (Exception e) {
        // catch est executé en cas d'exception
    }

    // try / catch / finally

    try {
        IO.println("Block try");
    } catch (Exception e) {
        IO.println("Block catch");
    } finally {
        // finally sera toujours executé
        IO.println("Block finally");
    }

    // try / finally

    try {

    } finally {
        // finally sera toujours executé
    }
}