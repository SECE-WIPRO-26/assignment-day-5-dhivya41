
class Box{
    double width,height,depth;
    Box(double width,double height,double depth){
        this.width=width;
        this.depth=depth;
        this.height=height;
    }
    double volume(){
        return width*depth*height;
    }
}
class Volume{
    public static void main(String[] args) {
        Box b=new Box(7.0,5.0,3.0);
        System.out.print(b.volume());
    }
}