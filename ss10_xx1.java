package ss10;

import java.util.Scanner;

public class ss10_xx1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Animal myDog = new Dog("Buddy", 3, true);
        Animal myCat = new Cat("Mimi", 2, true);
        Animal myElephant = new Elephant("Dumbo", 10, false);
        Animal[] animals = new Animal[100];
        animals[0] = myDog;
        animals[1] = myCat;
        animals[2] = myElephant;
        while (true) {
            System.out.println("===============ZOO MANAGEMENT MENU==============");
            System.out.println("1. Tạo đối tượng và hiển thị thông tin (Kế thừa + super)");
            System.out.println("2. Kiểm tra Overriding: gọi makesound() của từng con vật");
            System.out.println("3. Kiểm tra Overloading: gọi eat() và eat(String)");
            System.out.println("4. Kiểm tra đa hình runtime (Animal array)");
            System.out.println("5. Gọi phương thức đặc trưng của từng loài");
            System.out.println("0. Thoát chương trình");
            System.out.println("================================================");
            System.out.println("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 0:
                    System.exit(0);
                case 1:
                    System.out.println("--- NHẬP THÔNG TIN CÁC ĐỘNG VẬT ---");
                    int currentIndex = -1;
                    for (int i = 0; i < animals.length; i++) {
                        if (animals[i] == null) {
                            currentIndex = i;
                            break;
                        }
                    }
                    System.out.println("Chọn con vật muôn nhập (dog/cat/elephant): ");
                    String animalName = sc.nextLine().toLowerCase();
                    System.out.println("Name: ");
                    String name = sc.nextLine();
                    System.out.println("Age: ");
                    int age = Integer.parseInt(sc.nextLine());
                    System.out.println("Status: ");
                    boolean status = Boolean.parseBoolean(sc.nextLine());
                    switch (animalName) {
                        case "dog":
                            animals[currentIndex] = new Dog(name, age, status);
                            System.out.println("Thêm chó thành công!");
                            break;
                        case "cat":
                            animals[currentIndex] = new Cat(name, age, status);
                            System.out.println("Thêm mèo thành công!");
                            break;
                        case "elephant":
                            animals[currentIndex] = new Elephant(name, age, status);
                            System.out.println("Thêm voi thành công!");
                            break;
                        default:
                            System.err.println("Loài không hợp lệ, vui lòng nhập lại!");
                            break;
                    }
                    System.out.println("--- THÔNG TIN CÁC ĐỘNG VẬT ---");
                    for (int i = 0; i < animals.length; i++) {
                        if (animals[i] != null) {
                            animals[i].showInfo();
                        }
                    }
                    break;
                case 2:
                    System.out.println("--- OVERRIDING: makeSound() ---");
                    for (int i = 0; i < animals.length; i++) {
                        if (animals[i] != null) {
                            animals[i].makeSound();
                        }
                    }
                    break;
                case 3:
                    System.out.println("--- OVERRIDING: eat() ---");
                    for (int i = 0; i < animals.length; i++) {
                        if (animals[i] != null) {
                            System.out.println("1. Không ăn");
                            System.out.println("2. Có ăn");
                            System.out.println("Lựa chọn của bạn: ");
                            int choice2 = Integer.parseInt(sc.nextLine());
                            switch (choice2) {
                                case 1:
                                    animals[i].eat();
                                    break;
                                case 2:
                                    System.out.println("Nhập tên thức ăn: ");
                                    animals[i].eat(sc.nextLine());
                                    break;
                                default:
                                    break;
                            }
                        }
                    }
                    break;
                case 4:
                    System.out.println("--- POLYMORPHISM RUNTIME ---");
                    for (int i = 0; i < animals.length; i++) {
                        if (animals[i] != null) {
                            animals[i].makeSound();
                        }
                    }
                    break;
                case 5:
                    System.out.println("--- PHƯƠNG THỨC RIÊNG CỦA TỪNG LOÀI ---");
                    //ép kiểu ngược từ lớp Animal xuống lớp con
                    for (int i = 0; i < animals.length; i++) {
                        if (animals[i] instanceof Dog) {
                            ((Dog) animals[i]).fetchBall();
                        } else if (animals[i] instanceof Cat) {
                            ((Cat) animals[i]).climbTree();
                        } else if (animals[i] instanceof Elephant) {
                            ((Elephant) animals[i]).sprayWater();
                        }
                    }
                    break;
                default:
                    break;
            }
        }
    }

    public static class Animal {
        private String name;
        private int age;

        public Animal() {
        }

        public Animal(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        @Override
        public String toString() {
            return "Animal [name=" + name + ", age=" + age + "]";
        }

        public void showInfo() {
            System.out.println("Name: " + name + ", Age: " + age);
        }

        public void makeSound() {
            System.out.println("Making Sound");
        }

        public void eat() {
            System.out.println(getName() + " is eating.");
        }

        public void eat(String food) {
            System.out.println(getName() + " is eating " + food);
        }
    }

    public static class Mammal extends Animal {
        private boolean hasFur;

        public Mammal() {
        }

        public Mammal(String name, int age, boolean hasFur) {
            super(name, age);
            this.hasFur = hasFur;
        }

        public boolean getHasFur() {
            return hasFur;
        }

        public void setHasFur(boolean hasFur) {
            this.hasFur = hasFur;
        }

        @Override
        public void showInfo() {
            super.showInfo();
            System.out.println("Has Fur: " + hasFur);
        }
    }

    public static class Dog extends Mammal {
        public Dog(String name, int age, boolean hasFur) {
            super(name, age, hasFur);
        }

        @Override
        public void makeSound() {
            System.out.println(getName() + " says: Woof woof!");
        }

        public void fetchBall() {
            System.out.println(getName() + "is fetching the ball");
        }
    }

    public static class Cat extends Mammal {
        public Cat(String name, int age, boolean hasFur) {
            super(name, age, hasFur);
        }

        @Override
        public void makeSound() {
            System.out.println(getName() + " says: Meow meow!");
        }

        public void climbTree() {
            System.out.println(getName() + "is climbing a tree");
        }
    }

    public static class Elephant extends Mammal {
        public Elephant(String name, int age, boolean hasFur) {
            super(name, age, hasFur);
        }

        @Override
        public void makeSound() {
            System.out.println(getName() + " says: Pawoooooo!");
        }

        public void sprayWater() {
            System.out.println(getName() + "is spraying water");
        }
    }
}