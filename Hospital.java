import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

// --- FUNDAMENTALS ---

// 1. Class: Patient (which demonstrates this() and this.)
class Patient {
    private final String patientId; // 2. Encapsulation: private field
    private String name;
    private int age;
    private List<String> symptoms; // New field for symptoms

    // Constructor 1: Full details
    public Patient(String patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.symptoms = new ArrayList<>(); // Initialize symptoms list
        System.out.println("Patient created: " + this.name);
    }

    // Constructor 2: Using this() (calling another constructor)
    public Patient(String patientId, String name) {
        this(patientId, name, 1);
        System.out.println("...using constructor chaining (this()).");
    }

    // 3. Method Overloading
    public void updateInfo(String newName) {
        this.name = newName;
        System.out.println("Patient name updated to: " + newName);
    }

    public void updateInfo(int newAge) {
        this.age = newAge;
        System.out.println("Patient age updated to: " + newAge);
    }

    // 4. Varargs (Now also updates the symptoms field)
    public void logSymptoms(String... symptoms) {
        this.symptoms.clear();
        this.symptoms.addAll(Arrays.asList(symptoms));
        
        System.out.print("Logged symptoms (" + symptoms.length + "): ");
        // **LVTI: Used 'var' for StringBuilder**
        var sb = new StringBuilder(); 
        for (var s : symptoms) { // **LVTI: Used 'var' in enhanced for loop**
            sb.append(s).append(", ");
        }
        if (sb.length() > 0) sb.setLength(sb.length() - 2);
        System.out.println(sb);
    }

    public String getDetails() {
        // **LVTI: Used 'var' for String details**
        var details = "ID: " + patientId + ", Name: " + name + ", Age: " + age + ", Symptoms: " + symptoms;
        return details;
    }

    public String getName() {
        return name;
    }

    public List<String> getSymptoms() {
        return symptoms;
    }
}

// 7. Interface
interface MedicalService {
    String getServiceName();

    private String formatService(String details) {
        return "--- Service Details ---\n" + details + "\n-----------------------";
    }

    default void describeService() {
        System.out.println(formatService("Provides care in the field of " + getServiceName()));
    }

    static boolean isValidServiceName(String name) {
        return name != null && !name.trim().isEmpty();
    }
}

// 12. Sealed Class
sealed class Staff permits Doctor, Nurse {
    protected final String staffId;
    protected String role;

    public Staff(String staffId, String role) {
        this.staffId = staffId;
        this.role = role;
    }

    public String getRoleDescription() {
        return "General Staff Member";
    }

    public String getStaffIdWithPrefix() {
        return "STAFF-" + this.staffId;
    }

    public String getRole() {
        return this.role;
    }
}

// Doctor
final class Doctor extends Staff implements MedicalService {
    private final String specialty;

    public Doctor(String staffId, String specialty) {
        super(staffId, "Doctor");
        this.specialty = specialty;
    }

    @Override
    public String getRoleDescription() {
        return "Specialist Doctor in " + specialty;
    }

    @Override
    public String getServiceName() {
        return this.specialty;
    }

    // Custom checked exception
    public static class NotAvailableException extends Exception {
        public NotAvailableException(String message) {
            super(message);
        }
    }

    public void checkAvailability(LocalDate date) throws NotAvailableException {
        // **LVTI: Used 'var' for dayOfWeek value**
        var dayOfWeek = date.getDayOfWeek().getValue();
        if (dayOfWeek == 6 || dayOfWeek == 7) {
            throw new NotAvailableException("Doctor is not available on weekends.");
        }
        System.out.println("Doctor is available on " + date.format(DateTimeFormatter.ISO_DATE));
    }
}

// Nurse
final class Nurse extends Staff {
    public Nurse(String staffId) {
        super(staffId, "Nurse");
    }

    @Override
    public String getRoleDescription() {
        return "Registered General Nurse";
    }
}

// Enum
enum Priority {
    HIGH(3), MEDIUM(2), LOW(1);

    private final int level;

    Priority(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }
}

// Arrays
class HospitalData {
    // Patients with symptoms matching doctor specialties
    public static final Patient[] ALL_PATIENTS = {
            new Patient("P001", "Alice Smith", 45),
            new Patient("P002", "Bob Johnson", 22),
            new Patient("P003", "Charlie Brown", 78)
    };

    public static final int[] BED_STATUS = {101, 102, 0, 104};
}

// Immutable class
final class ImmutableTimeSlot {
    private final LocalDate date;
    private final String time;
    private final List<String> staffIDs;

    // **LVTI: Used 'var' for the new ArrayList**
    public ImmutableTimeSlot(LocalDate date, String time, List<String> staffIDs) {
        this.date = date;
        this.time = time;
        this.staffIDs = new ArrayList<>(staffIDs);
    }

    public LocalDate getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public List<String> getStaffIDs() {
        return new ArrayList<>(this.staffIDs);
    }
}

// Record
record Appointment(
        String patientId,
        String doctorId,
        ImmutableTimeSlot timeSlot,
        Priority priority
) { }

// Renamed public class from HospitalApp to Hospital
public class Hospital { 

    public static void changePrimitive(int value) {
        value = 99;
    }

    public static void changeObjectReference(StringBuilder sb) {
        sb.append("... but the object's state can change!");
    }

    public static void main(String[] args) {
        System.out.println("--- Hospital Management Application (Java 21 Demo) ---");

        // **LVTI: Used 'var' for Doctor instances**
        var doctorCardio = new Doctor("D101", "Cardiology");
        var doctorPediatrics = new Doctor("D102", "Pediatrics");
        var doctorOrtho = new Doctor("D103", "Orthopedics");
        
        // **LVTI: Used 'var' for Patient instances**
        var patient1 = new Patient("P004", "George Martin");
        var patient2 = HospitalData.ALL_PATIENTS[0];
        var patient3 = HospitalData.ALL_PATIENTS[1];
        
        System.out.println("\n[A0. Patient Symptom Logging]");
        patient1.logSymptoms("chest pain", "shortness of breath"); // Cardio
        patient2.logSymptoms("broken leg", "swelling"); // Ortho
        patient3.logSymptoms("fever", "rash"); // Pediatrics
        
        System.out.println("Selected patient2: " + patient2.getDetails());
        // **LVTI: Used 'var' for Nurse instance**
        var nurse = new Nurse("N202");

        // Call-by-value demo
        System.out.println("\n[A. Call-by-Value Demo]");
        // **LVTI: Used 'var' for primitive int**
        var x = 10;
        changePrimitive(x);
        System.out.println("Original primitive 'x' after call: " + x);

        // **LVTI: Used 'var' for StringBuilder**
        var data = new StringBuilder("Start");
        changeObjectReference(data);
        System.out.println("Object state: " + data);

        // Defensive copying
        System.out.println("\n[B. Defensive Copying Demo]");
        // **LVTI: Used 'var' for List of Strings**
        var mutableStaffList = new ArrayList<>(Arrays.asList("D101", "N202"));
        var initialSlot = new ImmutableTimeSlot(LocalDate.now(), "10:00", mutableStaffList);
        System.out.println("Original list: " + initialSlot.getStaffIDs());

        mutableStaffList.add("N303");
        System.out.println("After mutation attempt: " + initialSlot.getStaffIDs());

        // **LVTI: Used 'var' for List of Strings**
        var retrievedStaff = initialSlot.getStaffIDs();
        retrievedStaff.add("N404");
        System.out.println("After second mutation attempt: " + initialSlot.getStaffIDs());

        // Record demo
        System.out.println("\n[C. Record and Enum Demo - Single Appointment]");
        // Booking appointment for patient1 (Cardiology symptoms) with doctorCardio
        // **LVTI: Used 'var' for Appointment instance**
        var appointment = new Appointment(
                patient1.getDetails(),
                doctorCardio.getStaffIdWithPrefix(),
                initialSlot,
                Priority.HIGH
        );
        System.out.println("Appointment booked:");
        System.out.println("Patient: " + appointment.patientId());
        System.out.println("Doctor: " + appointment.doctorId());
        System.out.println("Priority level: " + appointment.priority().getLevel());

        // Exceptions
        System.out.println("\n[D. Exceptions Demo]");
        try {
            doctorCardio.checkAvailability(LocalDate.of(2025, 12, 25)); // Weekday
            doctorCardio.checkAvailability(LocalDate.of(2025, 12, 28)); // Weekend
        } catch (Doctor.NotAvailableException e) {
            // **LVTI: Used 'var' for System.err**
            var errorStream = System.err;
            errorStream.println("CAUGHT CHECKED EXCEPTION: " + e.getMessage());
        }

        // Lambdas & predicates
        System.out.println("\n[E. Lambdas & Predicates Demo]");
        // **LVTI: Used 'var' for Predicate**
        Predicate<Patient> isSenior = p -> p.getDetails().contains("Age: 65")
                || p.getDetails().contains("Age: 78");

        final int requiredAge = 30;
        // **LVTI: Used 'var' for Predicate**
        Predicate<Patient> isOlderThan = p -> {
            // **LVTI: Used 'var' for details, idx, and age**
            var details = p.getDetails();
            var idx = details.indexOf("Age: ") + 5;
            var age = Integer.parseInt(details.substring(idx).split(",")[0].trim()); // Adjusted to parse correctly
            return age > requiredAge;
        };

        // **LVTI: Used 'var' for List of Staff**
        var allStaff = Arrays.asList(doctorCardio, doctorPediatrics, doctorOrtho, nurse);
        allStaff.stream()
                .map(Staff::getRoleDescription)
                .filter(r -> r.contains("Doctor")) // Filter only Doctors
                .forEach(System.out::println);

        // **LVTI: Used 'var' for List of Patients**
        var allPatients = Arrays.asList(HospitalData.ALL_PATIENTS);
        // **LVTI: Used 'var' for List of Patients**
        var filteredPatients = allPatients.stream()
                .filter(isOlderThan.or(isSenior))
                .collect(Collectors.toList());
        
        System.out.println("\nPatients older than 30 OR senior:");
        filteredPatients.forEach(p -> System.out.println("- " + p.getDetails()));

        // Switch expressions
        System.out.println("\n[F. Switch Expressions & Pattern Matching Demo]");
        // **LVTI: Used 'var' for unknownStaff**
        Staff unknownStaff = doctorOrtho;

        // **LVTI: Used 'var' for String staffRole**
        var staffRole = (unknownStaff == null) ? "No staff provided"
                : (unknownStaff instanceof Doctor ? "Specialist in " + ((Doctor) unknownStaff).getServiceName()
                : (unknownStaff instanceof Nurse ? "Nurses assist in " + ((Nurse) unknownStaff).getRole()
                : "Unknown staff role"));
        System.out.println("Staff role: " + staffRole);

        System.out.println("\nBed Status Check:");
        // **LVTI: Used 'var' in enhanced for loop**
        for (var bedId : HospitalData.BED_STATUS) { 
            // **LVTI: Used 'var' for String status**
            var status = (bedId == 0) ? "FREE" : (bedId < 100 ? "Invalid Bed ID" : "OCCUPIED (ID: " + bedId + ")");
            System.out.println("Bed " + bedId + " Status: " + status);
        }

        // Sealed class demo
        System.out.println("\n[G. Sealed Class and Interface Demo]");
        doctorPediatrics.describeService();
        System.out.println("Doctor is a final implementation of the sealed Staff class.");
    }
}
