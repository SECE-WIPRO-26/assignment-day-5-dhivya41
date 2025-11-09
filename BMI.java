class Patient {
    String patientName;
    double height; 
    double weight; 

    Patient(String name, double height, double weight) {
        this.patientName = name;
        this.height = height;
        this.weight = weight;
    }
    double bmi() {
        return weight / (height * height);
    }
}
class BMI{
    public static void main(String[] args) {
     
        Patient p1 = new Patient("Dhivya", 1.72, 40.0);
        System.out.println("Patient Name: " + p1.patientName);
        System.out.println("Height: " + p1.height + " m");
        System.out.println("Weight: " + p1.weight + " kg");
        System.out.printf("BMI: %.2f\n", p1.bmi());
    }
}