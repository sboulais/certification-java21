void main() {

    String text = "This is not a text block.\n";
    text += "But since Java 17, we can use text blocks.";

    IO.println(text);

    String textBlock = """
            This is a text block.
            It can span multiple lines.
            It preserves the formatting.
            """;

    IO.println(textBlock);
}
