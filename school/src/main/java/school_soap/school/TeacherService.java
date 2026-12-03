package school_soap.school;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    public Teacher ajouterTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    public Teacher getTeacher(Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enseignant introuvable : " + id));
    }

    public void supprimerTeacher(Long id) {
        Teacher teacher = getTeacher(id);

        if (teacher.getCourses() != null && !teacher.getCourses().isEmpty()) {
            throw new RuntimeException("Impossible de supprimer cet enseignant : des cours lui sont associés.");
        }

        teacherRepository.delete(teacher);
    }
}