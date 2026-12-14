package Day4;

 class HierachicalShape {
    void descibe(){
        System.out.println("I am a shape");
    }
    
}
class Circle extends HierachicalShape {
    void drawCircle(){
        System.out.println("Drawing circle");
    }
}
class Rectangle extends HierachicalShape{
    void drawRectangle(){
        System.out.println("Drawing rectangle");
    }
}
