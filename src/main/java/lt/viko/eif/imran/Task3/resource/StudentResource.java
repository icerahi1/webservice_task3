package lt.viko.eif.imran.Task3.resource;

import lt.viko.eif.imran.Task3.model.Student;
import lt.viko.eif.imran.Task3.service.StudentService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * The JAX-RS Resource for Student operations.
 * The @Path annotation maps the URI path for this resource.
 * The @Component annotation makes it a Spring-managed bean so we can inject the service.
 */
@Component
@Path("/students")
public class StudentResource {

    private final StudentService studentService;

    /**
     * @Autowired injects the StudentService dependency automatically.
     */
    @Autowired
    public StudentResource(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * Handles HTTP GET requests to retrieve all students.
     * @return a JSON array of students
     */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    /**
     * Handles HTTP GET requests to retrieve a specific student by ID.
     * @param id the ID from the URL path
     * @return the student JSON or a 404 NOT FOUND status
     */
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getStudentById(@PathParam("id") int id) {
        Student student = studentService.getStudentById(id);
        if (student != null) {
            return Response.ok(student).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    /**
     * Handles HTTP POST requests to create a new student.
     * @param student the student data from the request body in JSON format
     * @return a 201 CREATED status
     */
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addStudent(Student student) {
        studentService.addStudent(student);
        return Response.status(Response.Status.CREATED).entity(student).build();
    }

    /**
     * Handles HTTP DELETE requests to remove a student.
     * @param id the ID from the URL path
     * @return a 204 NO CONTENT if successful, or 404 NOT FOUND
     */
    @DELETE
    @Path("/{id}")
    public Response deleteStudent(@PathParam("id") int id) {
        boolean deleted = studentService.deleteStudent(id);
        if (deleted) {
            return Response.noContent().build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
}
