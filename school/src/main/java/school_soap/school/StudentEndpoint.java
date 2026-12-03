package school_soap.school;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilderFactory;

@Endpoint
public class StudentEndpoint {

    private static final String NAMESPACE_URI =
            "http://school.com/soap";

    private final StudentService studentService;

    public StudentEndpoint(StudentService studentService) {
        this.studentService = studentService;
    }

    @PayloadRoot(
            namespace = NAMESPACE_URI,
            localPart = "addStudentRequest"
    )
    @ResponsePayload
    public Element addStudent(@RequestPayload Element request) {

        String nom = request.getElementsByTagNameNS(
                NAMESPACE_URI, "nom"
        ).item(0).getTextContent();

        String email = request.getElementsByTagNameNS(
                NAMESPACE_URI, "email"
        ).item(0).getTextContent();

        Student student = new Student();

        student.setNom(nom);
        student.setEmail(email);

        Student savedStudent =
                studentService.ajouterStudent(student);

        return createStudentResponse(
                "addStudentResponse", savedStudent
        );
    }

    @PayloadRoot(
            namespace = NAMESPACE_URI,
            localPart = "getStudentRequest"
    )
    @ResponsePayload
    public Element getStudent(@RequestPayload Element request) {

        Long id = Long.parseLong(
                request.getElementsByTagNameNS(
                        NAMESPACE_URI, "id"
                ).item(0).getTextContent()
        );

        Student student = studentService.getStudent(id);

        return createStudentResponse(
                "getStudentResponse", student
        );
    }

    @PayloadRoot(
            namespace = NAMESPACE_URI,
            localPart = "deleteStudentRequest"
    )
    @ResponsePayload
    public Element deleteStudent(@RequestPayload Element request) {

        Long id = Long.parseLong(
                request.getElementsByTagNameNS(
                        NAMESPACE_URI, "id"
                ).item(0).getTextContent()
        );

        studentService.supprimerStudent(id);

        Document document = createDocument();

        Element response = document.createElementNS(
                NAMESPACE_URI, "deleteStudentResponse"
        );

        Element message = document.createElementNS(
                NAMESPACE_URI, "message"
        );

        message.setTextContent(
                "Etudiant supprime avec succes !"
        );

        response.appendChild(message);

        return response;
    }
    
    private Element createStudentResponse(
            String responseName, Student student) {

        Document document = createDocument();

        Element response = document.createElementNS(
                NAMESPACE_URI, responseName
        );

        Element studentElement = document.createElementNS(
                NAMESPACE_URI, "student"
        );

        Element id = document.createElementNS(
                NAMESPACE_URI, "id"
        );
        id.setTextContent(student.getId().toString());

        Element nom = document.createElementNS(
                NAMESPACE_URI, "nom"
        );
        nom.setTextContent(student.getNom());

        Element email = document.createElementNS(
                NAMESPACE_URI, "email"
        );
        email.setTextContent(student.getEmail());

        studentElement.appendChild(id);
        studentElement.appendChild(nom);
        studentElement.appendChild(email);

        response.appendChild(studentElement);

        return response;
    }

    private Document createDocument() {

        try {
            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            factory.setNamespaceAware(true);

            return factory.newDocumentBuilder().newDocument();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Erreur lors de la creation du document XML", e
            );
        }
    }
}