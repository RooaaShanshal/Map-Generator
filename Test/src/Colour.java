import java.awt.*;
public class Colour {

    int red = 0;
    int green = 0;
    int blue = 0;
    int alpha = 0;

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

    public void setColour(int r, int g, int b, int a){
        this.red = r;
        this.green = g;
        this.blue = b;
        this.alpha = a;
    }

    public int[] getColours(){
        return new int[]{this.red, this.green, this.blue, this.alpha};
    }


}
