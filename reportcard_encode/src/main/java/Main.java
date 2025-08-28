import javax.crypto.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        SecretKey secretKey = generateSecretKey();
        var randomId = UUID.randomUUID().toString();
        //create the subjects
        List<Subject> subjects = new ArrayList<>();
        subjects.add(new Subject("Maths", 100));
        subjects.add(new Subject("Science", 90));
        subjects.add(new Subject("English", 80));
        subjects.add(new Subject("History", 70));
        //create the student
        var student = new Student();
        student.setStudentName("James Bond");
        student.setStudentId(randomId);
        student.setSubjects(subjects);

        //create the report card
        // grade - string - ABCD
        var reportCard = new ReportCard();
        reportCard.setOverallGrade(calculateStudentGrade(student));
        reportCard.setStudent(student);
        reportCard.setRemarks("Good Student");
        System.out.println(reportCard);

        //write the report card to a file
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(reportCard.getStudent().getStudentName() + ".txt"));
            String reportCardString = reportCard.toString();
            //encode the string to bytes
            String encodedReportCard = encrypt(reportCardString, secretKey);
            writer.write(encodedReportCard);
            System.out.println("Report Card Encrypted: " + encodedReportCard);
            System.out.println("Report Card Decrypted: " + decrypt(encodedReportCard, secretKey));
            writer.close();
        } catch (IOException e) {
            System.err.println("Error writing to file" + e.getMessage());
        }
    }
    public static String calculateStudentGrade(Student student){
        return "A";
    }

    public static String encrypt(String content, SecretKey secretKey){
        try {
            //use the key to encrypt the string
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] encryptedBytes = cipher.doFinal(content.getBytes());
            String encryptedString =Base64.getEncoder().encodeToString(encryptedBytes);
            return encryptedString;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException | InvalidKeyException | IllegalBlockSizeException e) {
            throw new RuntimeException(e);
        } catch (BadPaddingException e) {
            throw new RuntimeException(e);
        }
    }
    public static SecretKey generateSecretKey(){
        KeyGenerator keyGenerator = null;
        try {
            keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(128);
            SecretKey secretKey = keyGenerator.generateKey();
            return secretKey;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    public static String decrypt(String content, SecretKey secretKey){
        Cipher cipher = null;
        try {
            cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE,secretKey);
            byte[] decodedBytes = cipher.doFinal(Base64.getDecoder().decode(content));
            String decryptedString = Base64.getEncoder().encodeToString(decodedBytes);
            return decryptedString;
        } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException | IllegalBlockSizeException | BadPaddingException e) {
            throw new RuntimeException(e);
        }
    }
    /**
     * string->
     * encode -> Base64.getEncoder().encodeToString(content.getBytes());
     * decode - >encodedString =Base64.getDecoder().decode(content);-> bytes
     * bytes -> original  content->
     */
}
