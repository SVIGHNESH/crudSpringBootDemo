package tech.svighnesh.crudspringbootdemo.service;

import org.springframework.stereotype.Service;
import tech.svighnesh.crudspringbootdemo.dto.CreateStudentRequestDTO;
import tech.svighnesh.crudspringbootdemo.dto.CreateStudentResponseDTO;
import tech.svighnesh.crudspringbootdemo.dto.UpdateStudentRequestDTO;
import tech.svighnesh.crudspringbootdemo.dto.UpdateStudentResponseDTO;
import tech.svighnesh.crudspringbootdemo.entity.Student;
import tech.svighnesh.crudspringbootdemo.repository.StudentRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
        private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public CreateStudentResponseDTO create(CreateStudentRequestDTO studentReqDto) {
        //business logic

//        if(studentReq.getAge() < 18 || studentReq.getAge() > 100){
//            return "Something is not right !! ";
//        }

//        studentReqDto.setDeleted(false);
//
//        Student studentResp =  studentRepository.save(studentReq);
//        return "Created Successfully";

        Student studentMappedFromDto = mapToEntity(studentReqDto);
        Student student1 = studentRepository.save(studentMappedFromDto);

        CreateStudentResponseDTO createStudentResponseDTO = mapToResponse(student1);
        return createStudentResponseDTO;

    }

    private CreateStudentResponseDTO mapToResponse(Student student1) {
        CreateStudentResponseDTO createStudentResponseDTO = new CreateStudentResponseDTO();
        createStudentResponseDTO.setAge(student1.getAge());
        createStudentResponseDTO.setEmail(student1.getEmail());
        createStudentResponseDTO.setName(student1.getName());
        createStudentResponseDTO.setRollNo(student1.getRollNo());
        createStudentResponseDTO.setId(student1.getId());
        createStudentResponseDTO.setSubject(student1.getSubject());
        createStudentResponseDTO.setMessage("Student save successfully!!!!");
        createStudentResponseDTO.setCreatedAt(student1.getCreatedAt());
        createStudentResponseDTO.setUpdatedAt(student1.getUpdatedAt());

        return createStudentResponseDTO;
    }

    private Student mapToEntity(CreateStudentRequestDTO studentReqDto) {
        Student student = new Student();
        student.setName(studentReqDto.getName());
        student.setAge(studentReqDto.getAge());
        student.setRollNo(studentReqDto.getRollNo());
        student.setSubject(studentReqDto.getSubject());
        student.setEmail(studentReqDto.getEmail());
        student.setDeleted(false);
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());

        return student;
    }

    public CreateStudentResponseDTO getStudent(Long id) {
        Optional<Student> gotStudent = studentRepository.findByIdAndDeletedIsFalse(id);
        if(gotStudent.isPresent()){
        System.out.println("Got Student");
            return mapToResponse(gotStudent.get());
        }
        else {
            System.out.println("Student Not Present");
            return null;
        }
    }

    public List<CreateStudentResponseDTO> getAllStudents() {
        List<Student> studentList = studentRepository.findByDeletedIsFalse(false);
        List<CreateStudentResponseDTO> studentResponseDTOList = new ArrayList<>();

        return studentList.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public UpdateStudentResponseDTO updateAStudent(Long id, UpdateStudentRequestDTO studentReqDTO) {


        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);
        if(existingStudent.isEmpty()){
            return null;
        }


        Student studentToSave = existingStudent.get();
        studentToSave.setName(studentReqDTO.getName());
        studentToSave.setSubject(studentReqDTO.getSubject());
        studentToSave.setRollNo(studentReqDTO.getRollNo());
        studentToSave.setAge(studentReqDTO.getAge());
        studentToSave.setUpdatedAt(LocalDateTime.now());

       Student savedStudent =  studentRepository.save(studentToSave);
        return mapToUpdateDTO(savedStudent);
    }

    private UpdateStudentResponseDTO mapToUpdateDTO(Student savedStudent) {
        UpdateStudentResponseDTO updateStudentResponseDTO = new UpdateStudentResponseDTO();
        updateStudentResponseDTO.setAge(savedStudent.getAge());
        updateStudentResponseDTO.setEmail(savedStudent.getEmail());
        updateStudentResponseDTO.setName(savedStudent.getName());
        updateStudentResponseDTO.setRollNo(savedStudent.getRollNo());
        updateStudentResponseDTO.setId(savedStudent.getId());
        updateStudentResponseDTO.setSubject(savedStudent.getSubject());
        updateStudentResponseDTO.setMessage("Student save successfully!!!!");
        updateStudentResponseDTO.setUpdatedAt(savedStudent.getUpdatedAt());
        return updateStudentResponseDTO;
    }

    public Boolean deleteStudent(long id) {
        Boolean exists = studentRepository.existsById(id);
        if(exists){
        studentRepository.deleteById(id);
        return true;
        }

        return false;
    }

    public Boolean deleteStudentSoftly(long id) {
        //get the record
        System.out.println("Got into the Soft Delete Service");
        Optional<Student> toBeSoftDeletedStudentOptional = studentRepository.findByIdAndDeletedIsFalse(id);
        //update the deleted = 1
        if(toBeSoftDeletedStudentOptional.isEmpty()){
            return false;
        }

            Student studentToSave = toBeSoftDeletedStudentOptional.get();
            studentToSave.setDeleted(true);
        System.out.println("Records marked :  deleted as true ");
            studentRepository.save(studentToSave);
            return true;
        // save

    }


    public Boolean deleteAll() {

        studentRepository.softDeleteAll();

        return true;
    }
    // 1. listen to an endpoint (/api/students POST)


    // 2. Business Logic

    // 3. Interact with DB to store


    // 4 . Response back



}
