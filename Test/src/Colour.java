import java.awt.*;
public class Colour {

    int red;
    int green;
    int blue;
    int alpha;

    Color c = new Color(this.red, this.green, this.blue, this.alpha);

    public void setRed(int red) {
        this.red = red;
    }

    public void setGreen(int green){
        this.green = green;
    }

    public void setBlue(int blue){
        this.blue = blue;
    }

    public void setAlpha(int alpha){
        this.alpha = alpha;
    }

    public int[] getColours(){
        return new int[]{this.red, this.green, this.blue, this.alpha};
    }


}
