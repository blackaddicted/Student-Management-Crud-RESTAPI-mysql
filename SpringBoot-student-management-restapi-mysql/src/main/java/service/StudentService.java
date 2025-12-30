package service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import model.StudentModel;
import repository.StudentRepository;

//  INTERFACE  
public interface StudentService {

    StudentModel saveStudent(StudentModel student);

    List<StudentModel> getAllStudents();

    StudentModel getStudentById(Long id);

    StudentModel updateStudent(Long id, StudentModel student);

    void deleteStudent(Long id);
}

// IMPLEMENTATION 
@Service
class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public StudentModel saveStudent(StudentModel student) {
        return studentRepository.save(student);
    }

    @Override
    public List<StudentModel> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public StudentModel getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public StudentModel updateStudent(Long id, StudentModel studentDetails) {

        Optional<StudentModel> optionalStudent =
                studentRepository.findById(id);

        if (optionalStudent.isPresent()) {
            StudentModel student = optionalStudent.get();

            student.setName(studentDetails.getName());
            student.setAge(studentDetails.getAge());
            student.setEmail(studentDetails.getEmail());
            student.setCollege(studentDetails.getCollege());
            student.setDept(studentDetails.getDept());
            student.setCourse(studentDetails.getCourse());
            student.setFees(studentDetails.getFees());
            student.setCity(studentDetails.getCity());

            return studentRepository.save(student);
        }
        return null;
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
