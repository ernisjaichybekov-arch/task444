public class Main {
    public static void main(String[] args) {

        MyClass myClass1 = new MyClass("ernis", "jaichekov", 17, "metod", "массив");
        MyClass myClass2 = new MyClass();
        myClass2.name = "ernis";
        myClass2.surname = "jaichbekov";
        myClass2.age = 17;
        myClass2.Peaksoft = "metod";
        myClass2.tema = "массив";
        MyClass[] myClasses = {myClass1,myClass2};
        for (MyClass myClass : myClasses){
            System.out.println(myClass);
        }







    }
}