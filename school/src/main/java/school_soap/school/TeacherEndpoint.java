package school_soap.school;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilderFactory;

@Endpoint
public class TeacherEndpoint {

    private static final String NAMESPACE_URI = "http://school.com/soap";

    private final TeacherService teacherService;

    public TeacherEndpoint(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "addTeacherRequest")
    @ResponsePayload
    public Element addTeacher(@RequestPayload Element request) {

        String nom = request.getElementsByTagNameNS("*", "nom").item(0).getTextContent();
        String email = request.getElementsByTagNameNS("*", "email").item(0).getTextContent();
        String specialite = request.getElementsByTagNameNS("*", "specialite").item(0).getTextContent();

        Teacher teacher = new Teacher(nom, email, specialite);
        Teacher savedTeacher = teacherService.ajouterTeacher(teacher);

        return createTeacherResponse("addTeacherResponse", savedTeacher);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getTeacherRequest")
    @ResponsePayload
    public Element getTeacher(@RequestPayload Element request) {

        Long id = Long.parseLong(
                request.getElementsByTagNameNS("*", "id").item(0).getTextContent()
        );

        Teacher teacher = teacherService.getTeacher(id);

        return createTeacherResponse("getTeacherResponse", teacher);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteTeacherRequest")
    @ResponsePayload
    public Element deleteTeacher(@RequestPayload Element request) {

        Long id = Long.parseLong(
                request.getElementsByTagNameNS("*", "id").item(0).getTextContent()
        );

        teacherService.supprimerTeacher(id);

        Document document = createDocument();
        Element response = document.createElementNS(NAMESPACE_URI, "deleteTeacherResponse");
        Element message = document.createElementNS(NAMESPACE_URI, "message");

        message.setTextContent("Enseignant supprime avec succes !");
        response.appendChild(message);

        return response;
    }

    private Element createTeacherResponse(String responseName, Teacher teacher) {

        Document document = createDocument();
        Element response = document.createElementNS(NAMESPACE_URI, responseName);
        Element teacherElement = document.createElementNS(NAMESPACE_URI, "teacher");

        Element id = document.createElementNS(NAMESPACE_URI, "id");
        id.setTextContent(teacher.getId().toString());

        Element nom = document.createElementNS(NAMESPACE_URI, "nom");
        nom.setTextContent(teacher.getNom());

        Element email = document.createElementNS(NAMESPACE_URI, "email");
        email.setTextContent(teacher.getEmail());

        Element specialite = document.createElementNS(NAMESPACE_URI, "specialite");
        specialite.setTextContent(teacher.getSpecialite());

        teacherElement.appendChild(id);
        teacherElement.appendChild(nom);
        teacherElement.appendChild(email);
        teacherElement.appendChild(specialite);

        response.appendChild(teacherElement);

        return response;
    }

    private Document createDocument() {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(true);
            return factory.newDocumentBuilder().newDocument();
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la creation du document XML", e);
        }
    }
}