public class Sign {
    public String message;
    public int messL;
    public int width;
    public int lines;
    public String line = "";
    public Sign(String mess, int w) {
        message = mess;
        messL = mess.length();
        width = w;
    }
    public int numberOfLines() {
        lines = (messL / width) + 1;
        return lines;
    }
    public String getLines(){
        String newMessage = message;
        if (message.length() < width)
            return message;
        newMessage = message.substring(0, width) + ";";
        for (int i = width; i < message.length(); i+=width){
            if ((i+width) <= message.length())
                newMessage += message.substring(i, (i+width)) + ";";
            else return newMessage + message.substring(i, messL);
        }
        return newMessage;
    }
}
