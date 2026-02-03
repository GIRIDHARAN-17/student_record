import com.mongodb.client.*;
import org.bson.Document;
import java.util.Scanner;
public class StudentManagementMongo {
    static Scanner sc = new Scanner(System.in);
    static String MONGO_URI;
    static String MONGO_DB;
static String MONGO_COLLECTION ;

    static MongoClient mongoClient;
    static MongoDatabase database;
    static MongoCollection<Document> collection;
    public static void main(String[] args) {
        mongoClient = MongoClients.create("mongodb://localhost:27017/");
        database = mongoClient.getDatabase("CollegeDB");
        collection = database.getCollection("Students");
        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by EnrollNO");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> searchStudent();
                case 4 -> deleteStudent();
                case 5 -> {
                    mongoClient.close();
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
    static void addStudent() {
        System.out.print("Enter EnrollNo: ");
        int EnrollNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        Document student = new Document("EnrollNo", EnrollNo)
                .append("name", name)
                .append("age", age)
                .append("department", dept);
        collection.insertOne(student);
        System.out.println("Student added successfully!");
    }
    static void viewStudents() {
        FindIterable<Document> students = collection.find();
        System.out.println("\nEnrollNo\tName\tAge\tDepartment");
        System.out.println("-----------------------------------");
        for (Document doc : students) {
            System.out.println(
                    doc.getInteger("EnrollNo") + "\t" +
                    doc.getString("name") + "\t" +
                    doc.getInteger("age") + "\t" +
                    doc.getString("department")
            );
        }
    }
    static void searchStudent() {
        System.out.print("Enter EnrollNo to search: ");
        int EnrollNo = sc.nextInt();

        Document student = collection.find(new Document("EnrollNo", EnrollNo)).first();
        if (student != null) {
            System.out.println("\nStudent Found:");
            System.out.println(
                    student.getInteger("EnrollNo") + "\t" +
                    student.getString("name") + "\t" +
                    student.getInteger("age") + "\t" +
                    student.getString("department")
            );
        } else {
            System.out.println("Student not found.");
        }
    }
    static void deleteStudent() {
        System.out.print("Enter EnrollNo to delete: ");
        int EnrollNo = sc.nextInt();

        Document result = collection.findOneAndDelete(new Document("EnrollNo", EnrollNo));

        if (result != null) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }
}
