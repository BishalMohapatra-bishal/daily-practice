public class StringFormatp1 {
    public static void main(String[] args) {
        String name = "Bishal";
        int age = 24;
        String jobStatus = "jobLess";
        double expectSalary = 20000.00;
        int year = 2027;
        int per = 100;
        String place = "bhubaneswar";

        String message = String.format("Hello I am %s and i am %d year old and i am currently %s but i am %d%% sure that i am going to get a job in %d at %s with a salary of %.2f" ,
        name, age, jobStatus, per, year, place, expectSalary);

        System.out.println(message);
    }
}