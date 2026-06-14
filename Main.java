package practice3;

public class Main {
    static void main(String[] args) {

        Company person1 = new Company(78349, "George");
        Company person2 = new Company(3274, "Fred");
        Company.printCompanyName();
        System.out.println(person1.getEmployeeName() + " работает в " + Company.companyName);
        System.out.println(person2.getEmployeeName() + " работает в " + Company.companyName);
        Company.companyName = "Mazda";
        System.out.println(person1.getEmployeeName() + " работает в " + Company.companyName);
        System.out.println(person2.getEmployeeName() + " работает в " + Company.companyName);
       // person1.employeeID = 78324;

    //math
            System.out.println("Площадь круга = " + MathConstants.calculateCircleArea(13));
            System.out.println("Площадь круга = " + MathConstants.calculateCircleArea(18));
            System.out.println("Длина окружности = " + MathConstants.calculateCircumference(18));
            System.out.println("Длина окружности = " + MathConstants.calculateCircumference(13));

            MathConstants mc1 = new MathConstants();
            double result = mc1.calculateExponentialGrowth(17.8, 0.5,10);
            System.out.println(result);
//university
        University uni = new University(7834, "John");
        uni.printStudentInfo();
        University uni1 = new University(7634, "Anne");
        uni1.printStudentInfo();
        University uni2 = new University(8234, "Alex");
        uni2.printStudentInfo();

        University.changeUniversityName("Stanford");
        uni.printStudentInfo();
        uni1.printStudentInfo();
        uni2.printStudentInfo();

//game
           GameSettings football = new GameSettings("футбол", 5);
           football.printGameStatus();
           GameSettings monopoly = new GameSettings("монополия", 4);
           monopoly.printGameStatus();
           GameSettings.setMaxPlayers(7);
           football.addPlayer();
           football.printGameStatus();
           monopoly.addPlayer();
           monopoly.printGameStatus();
//person
            Person pers1 = new Person("Владимир", "Афанасьев", "723-46-2787");
            pers1.printPersonInfo();
            Person pers2 = new Person("Сергей", "Чехов", "723-46-2796");
            pers2.printPersonInfo();
            pers2.setFirstName("Андрей");
            pers2.printPersonInfo();
    }
}
