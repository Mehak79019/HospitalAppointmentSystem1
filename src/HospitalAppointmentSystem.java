import java.util.*;

class DuplicateBookingException extends Exception {
    public DuplicateBookingException(String msg) { super(msg); }
}

class InvalidAppointmentException extends Exception {
    public InvalidAppointmentException(String msg) { super(msg); }
}

class Patient {
    int id;
    String name;
    Patient(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Appointment {
    int appointmentId;
    int patientId;
    String doctorName;
    String date;
    String time;

    Appointment(int appointmentId, int patientId, String doctorName, String date, String time) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorName = doctorName;
        this.date = date;
        this.time = time;
    }

    public String toString() {
        return "Appointment ID: " + appointmentId + ", Patient ID: " + patientId +
                ", Doctor: " + doctorName + ", Date: " + date + ", Time: " + time;
    }
}

public class HospitalAppointmentSystem {
    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();
    static int appointmentCounter = 1001;

    static void registerPatient(int id, String name) {
        for (Patient p : patients) {
            if (p.id == id) {
                System.out.println("Error: Patient with ID " + id + " already registered.");
                return;
            }
        }
        patients.add(new Patient(id, name));
        System.out.println("Patient registered successfully: " + name);
    }

    static void bookAppointment(int patientId, String doctor, String date, String time)
            throws DuplicateBookingException, InvalidAppointmentException {

        boolean patientExists = false;
        for (Patient p : patients) {
            if (p.id == patientId) patientExists = true;
        }
        if (!patientExists) {
            throw new InvalidAppointmentException("Invalid Patient ID: " + patientId + ". Please register first.");
        }

        for (Appointment a : appointments) {
            if (a.patientId == patientId && a.doctorName.equalsIgnoreCase(doctor)
                    && a.date.equals(date) && a.time.equals(time)) {
                throw new DuplicateBookingException("Duplicate Booking! Appointment already exists for this patient at same time.");
            }
        }

        Appointment newApp = new Appointment(appointmentCounter++, patientId, doctor, date, time);
        appointments.add(newApp);
        System.out.println("Appointment booked successfully!");
        System.out.println(newApp);
    }

    static void viewAppointment(int appointmentId) throws InvalidAppointmentException {
        for (Appointment a : appointments) {
            if (a.appointmentId == appointmentId) {
                System.out.println(a);
                return;
            }
        }
        throw new InvalidAppointmentException("Invalid Appointment ID: " + appointmentId + ". No such appointment found.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Hospital Appointment System ---");
            System.out.println("1. Register Patient");
            System.out.println("2. Book Appointment");
            System.out.println("3. View Appointment by ID");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Patient ID: ");
                        int pid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Patient Name: ");
                        String name = sc.nextLine();
                        registerPatient(pid, name);
                        break;

                    case 2:
                        System.out.print("Enter Patient ID: ");
                        int pId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Doctor Name: ");
                        String doc = sc.nextLine();
                        System.out.print("Enter Date (DD-MM-YYYY): ");
                        String date = sc.nextLine();
                        System.out.print("Enter Time (e.g. 10:00 AM): ");
                        String time = sc.nextLine();
                        bookAppointment(pId, doc, date, time);
                        break;

                    case 3:
                        System.out.print("Enter Appointment ID: ");
                        int aid = sc.nextInt();
                        viewAppointment(aid);
                        break;

                    case 4:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (DuplicateBookingException | InvalidAppointmentException e) {
                System.out.println("Exception: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Exception: Invalid input! Please enter numbers only.");
                sc.nextLine();
            }

        } while (choice != 4);

        sc.close();
    }
}