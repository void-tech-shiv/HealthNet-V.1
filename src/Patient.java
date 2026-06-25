public class Patient {
    int patientId;
    String name;
    int age;
    String gender;
    String disease;
    String bloodGroup;
    String phone;
    String address;
    String city;
    String state;
    String doctor;
    int heightCm;
    int weightKg;
    String bloodPressure;
    int sugarLevelMgDl;
    int heartRateBpm;
    String admissionDate;
    String dischargeDate;

    public Patient(int patientId, String name, int age, String gender, String disease, String bloodGroup,
                   String phone, String address, String city, String state, String doctor, int heightCm,
                   int weightKg, String bloodPressure, int sugarLevelMgDl, int heartRateBpm,
                   String admissionDate, String dischargeDate) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.disease = disease;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.address = address;
        this.city = city;
        this.state = state;
        this.doctor = doctor;
        this.heightCm = heightCm;
        this.weightKg = weightKg;
        this.bloodPressure = bloodPressure;
        this.sugarLevelMgDl = sugarLevelMgDl;
        this.heartRateBpm = heartRateBpm;
        this.admissionDate = admissionDate;
        this.dischargeDate = dischargeDate;
    }

    @Override
    public String toString() {
        return "Patient ID: " + patientId + ", Name: " + name + ", Age: " + age + ", Disease: " + disease + ", Doctor: " + doctor;
    }
}
