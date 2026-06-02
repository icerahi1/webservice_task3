package lt.viko.eif.imran.Task3.resource;

import lt.viko.eif.imran.Task3.model.Student;
import lt.viko.eif.imran.Task3.service.StudentService;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

/**
 * Unit tests for the StudentResource (JAX-RS Endpoint).
 * We use Mockito to mock the StudentService so we only test the web layer.
 */
class StudentResourceTest {

    @Mock
    private StudentService studentService;

    @InjectMocks
    private StudentResource studentResource;

    @BeforeEach
    void setUp() {
        // Initialize Mockito annotations
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllStudents() {
        // Arrange (Setup mock behavior)
        List<Student> mockList = Arrays.asList(new Student(1, "Test", 3.0f, true, 'B'));
        when(studentService.getAllStudents()).thenReturn(mockList);

        // Act (Call the resource method)
        List<Student> result = studentResource.getAllStudents();

        // Assert (Verify results)
        assertEquals(1, result.size());
        verify(studentService, times(1)).getAllStudents();
    }

    @Test
    void testGetStudentByIdFound() {
        Student mockStudent = new Student(1, "Test", 3.0f, true, 'B');
        when(studentService.getStudentById(1)).thenReturn(mockStudent);

        Response response = studentResource.getStudentById(1);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertEquals(mockStudent, response.getEntity());
    }

    @Test
    void testGetStudentByIdNotFound() {
        when(studentService.getStudentById(99)).thenReturn(null);

        Response response = studentResource.getStudentById(99);

        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
    }

    @Test
    void testAddStudent() {
        Student newStudent = new Student(2, "Test2", 3.0f, true, 'B');
        // Add student returns void, so we just verify it was called
        
        Response response = studentResource.addStudent(newStudent);

        assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus());
        verify(studentService, times(1)).addStudent(newStudent);
    }

    @Test
    void testDeleteStudentSuccess() {
        when(studentService.deleteStudent(1)).thenReturn(true);

        Response response = studentResource.deleteStudent(1);

        assertEquals(Response.Status.NO_CONTENT.getStatusCode(), response.getStatus());
    }

    @Test
    void testDeleteStudentFailure() {
        when(studentService.deleteStudent(99)).thenReturn(false);

        Response response = studentResource.deleteStudent(99);

        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
    }
}
