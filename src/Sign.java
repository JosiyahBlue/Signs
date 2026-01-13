public class Sign {
    public String message;
    public int messL;
    public int width;
    public int lines;
    public String line;
    public Sign(String mess, int w) {
        message = mess;
        messL = mess.length();
        width = w;
    }
    public int numberOfLines() {
        lines = (messL / width) + 1;
        return lines;
    }
    public String getLines() {
        for(int j = 0; j >= (messL / width) + 1; j++) {
            for(int i = 0; i >= width; i++) {
                line += message.substring(i, i + 1);
            }
            line += ";";
        }
        return line;
    }
}
