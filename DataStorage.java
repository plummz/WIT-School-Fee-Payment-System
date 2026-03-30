import java.util.ArrayList;

// This class is the shared memory for the whole application.
// All forms (PaymentForm, ReceiptForm, OverdueForm) use this
// same list to read and write data.
//
// HOW IT WORKS:
// Instead of creating a new DataStorage(), every form calls
// DataStorage.getInstance() — this always returns the SAME
// single object, so all forms share the exact same list.

public class DataStorage {

    // The one and only instance of DataStorage
    private static DataStorage instance;

    // ── Lists that store all records ──────────────────────────

    // Each item in this list is a String array representing one student.
    // Index positions inside each String[]:
    //  [0] Student ID
    //  [1] First Name
    //  [2] Last Name
    //  [3] Course
    //  [4] Year Level
    //  [5] Section
    //  [6] Contact
    //  [7] Email
    //  [8] Guardian
    //  [9] Status
    public ArrayList<String[]> studentList = new ArrayList<String[]>();

    // Each item in this list is a String array representing one payment.
    // Index positions inside each String[]:
    //  [0]  Receipt No.
    //  [1]  Student ID
    //  [2]  Student Name
    //  [3]  Fee Type
    //  [4]  Semester
    //  [5]  School Year
    //  [6]  Total Amount
    //  [7]  Amount Paid
    //  [8]  Balance
    //  [9]  Status
    //  [10] Due Date
    //  [11] Payment Date
    public ArrayList<String[]> paymentList = new ArrayList<String[]>();

    // Receipt number counter — starts at 10001
    public int receiptCounter = 10001;

    // ── Private constructor — nobody can do: new DataStorage() ─
    private DataStorage() {
    }

    // ── The one method everyone uses to get the shared object ─
    public static DataStorage getInstance() {
        if (instance == null) {
            instance = new DataStorage();
        }
        return instance;
    }
}