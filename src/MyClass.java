public class MyClass {
    String name;
    String surname;
    int age;
    String Peaksoft;
    String tema;

    public MyClass(){

    }
    public MyClass(String name, String surname, int age, String peaksoft, String tema) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        Peaksoft = peaksoft;
        this.tema = tema;
    }

    public String toString() {
        return "MyClass{" +
                "\n name= '" + name + '\n' +
                ", surname= '" + surname + '\n' +
                ", age= " + age +
                ", Peaksoft= '" + Peaksoft + '\n' +
                ", tema= '" + tema + '\n' +
                '}';
    }
}
