package week3;
public class overloadingExample {
        int id;
        String name;
        int age;
        overloadingExample(int id, String name) {
            this.id = id;
            this.name = name;

        }
        overloadingExample(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }
        void display(){
            System.out.println(id + " " + name + " " + age);
        }
        public static void main(String[] args) {
            overloadingExample obj = new overloadingExample(111, "Karan");

            overloadingExample obj2 = new overloadingExample(222, "Aryan", 25);
            obj.display();
            obj2.display();

        }

    }

