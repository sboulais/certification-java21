void main() {

    //  The regular for loop
    for (int i = 1; i <= 10; i++) {
        IO.println(i);
    }

    // The enhanced for loop

    Collection<String> collection = new ArrayList<String>();
    Map<Integer, String> map = new HashMap<Integer, String>();

    for (String element : collection) {

    }

    for (String value : map.values()) {

    }

    for (Integer key : map.keySet()) {

    }
}