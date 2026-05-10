import java.util.Arrays;

public class OnBlocks {
    private final String[] stringParts;

    public OnBlocks(String msg){
        this.stringParts = msg.split("\\s+"); ///разделение по пробелам

    }

    public String getCommand(){
        return stringParts[0];
    }

    public String[] args(){
        return Arrays.copyOfRange(stringParts, 1, stringParts.length);
    }

}
