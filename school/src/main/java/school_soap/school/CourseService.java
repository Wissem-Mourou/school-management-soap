package school_soap.school;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public CourseService(CourseRepository courseRepository,
                         EnrollmentRepository enrollmentRepository) {
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public Course ajouterCourse(Course course) {

        if (courseRepository.findByCode(course.getCode()).isPresent()) {
            throw new RuntimeException("Ce code de cours existe déjà !");
        }

        return courseRepository.save(course);
    }

    public Course getCourse(Long id) {

        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours introuvable !"));
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course modifierCourse(Long id, Course course) {

        Course existing = getCourse(id);

        courseRepository.findByCode(course.getCode())
                .filter(c -> !c.getId().equals(id))
                .ifPresent(c -> {
                    throw new RuntimeException("Ce code est déjà utilisé !");
                });

        existing.setTitre(course.getTitre());
        existing.setCode(course.getCode());
        existing.setCredits(course.getCredits());

        return courseRepository.save(existing);
    }

    public void supprimerCourse(Long id) {

        Course course = getCourse(id);

        if (enrollmentRepository.existsByCourseId(id)) {
            throw new RuntimeException(
                    "Impossible de supprimer ce cours : il possède des inscriptions."
            );
        }

        courseRepository.delete(course);
    }
}