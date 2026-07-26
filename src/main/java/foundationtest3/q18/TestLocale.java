void main() {
    Locale myLoc = new Locale("fr", "FR");
    ResourceBundle rb = ResourceBundle.getBundle("appmessages", myLoc);
    rb = ResourceBundle.getBundle("appmessages", new Locale("ch", "CH"));
    rb = ResourceBundle.getBundle("appmessages", Locale.CHINA);
}