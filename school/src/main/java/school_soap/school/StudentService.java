package school_soap.school;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final EnrollmentRepository enrollmentRepository;

    public StudentService(StudentRepository studentRepository,
                          EnrollmentRepository enrollmentRepository) {
        this.studentRepository = studentRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public Student ajouterStudent(Student student) {

        if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
            throw new RuntimeException("Cet email existe déjà !");
        }

        return studentRepository.save(student);
    }

    public Student getStudent(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Étudiant introuvable !"));
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student modifierStudent(Long id, Student student) {

        Student existing = getStudent(id);

        studentRepository.findByEmail(student.getEmail())
                .filter(s -> !s.getId().equals(id))
                .ifPresent(s -> {
                    throw new RuntimeException("Cet email est déjà utilisé !");
                });

        existing.setNom(student.getNom());
        existing.setEmail(student.getEmail());

        return studentRepository.save(existing);
    }

    public void supprimerStudent(Long id) {

        Student student = getStudent(id);

        if (enrollmentRepository.existsByStudentId(id)) {
            throw new RuntimeException(
                    "Impossible de supprimer cet étudiant : il possède des inscriptions."
            );
        }

        studentRepository.delete(student);
    }
}