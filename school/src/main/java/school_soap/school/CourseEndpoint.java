package school_soap.school;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.w3c.dom.Element;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilderFactory;

@Endpoint
public class CourseEndpoint {

    private static final String NAMESPACE_URI = "http://school.com/soap";

    private final CourseService courseService;

    public CourseEndpoint(CourseService courseService) {
        this.courseService = courseService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "addCourseRequest")
    @ResponsePayload
    public Element addCourse(@RequestPayload Element request) {

        String titre = getValue(request, "titre");
        String code = getValue(request, "code");
        int credits = Integer.parseInt(getValue(request, "credits"));

        Course course = new Course(titre, code, credits);

        Course saved = courseService.ajouterCourse(course);

        return createCourseResponse("addCourseResponse", saved);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getCourseRequest")
    @ResponsePayload
    public Element getCourse(@RequestPayload Element request) {

        Long id = Long.parseLong(getValue(request, "id"));

        Course course = courseService.getCourse(id);

        return createCourseResponse("getCourseResponse", course);
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteCourseRequest")
    @ResponsePayload
    public Element deleteCourse(@RequestPayload Element request) {

        Long id = Long.parseLong(getValue(request, "id"));

        courseService.supprimerCourse(id);

        return createMessageResponse(
                "deleteCourseResponse",
                "Cours supprime avec succes !"
        );
    }

    private String getValue(Element parent, String tagName) {

        NodeList nodes = parent.getElementsByTagNameNS("*", tagName);

        if (nodes.getLength() == 0) {
            throw new RuntimeException("Element XML manquant : " + tagName);
        }

        return nodes.item(0).getTextContent().trim();
    }

    private Element createCourseResponse(String responseName, Course course) {

        try {
            Document document = DocumentBuilderFactory
                    .newInstance()
                    .newDocumentBuilder()
                    .newDocument();

            Element root = document.createElementNS(
                    NAMESPACE_URI,
                    responseName
            );

            document.appendChild(root);

            Element courseElement = document.createElementNS(
                    NAMESPACE_URI,
                    "course"
            );

            root.appendChild(courseElement);

            addElement(document, courseElement, "id",
                    String.valueOf(course.getId()));

            addElement(document, courseElement, "titre",
                    course.getTitre());

            addElement(document, courseElement, "code",
                    course.getCode());

            addElement(document, courseElement, "credits",
                    String.valueOf(course.getCredits()));

            return root;

        } catch (Exception e) {
            throw new RuntimeException("Erreur création réponse SOAP", e);
        }
    }

    
    private void addElement(
            Document document,
            Element parent,
            String tagName,
            String value) {

        Element element = document.createElementNS(
                NAMESPACE_URI,
                tagName
        );

        element.setTextContent(value);
        parent.appendChild(element);
    }

    private Element createMessageResponse(
            String responseName,
            String message) {

        try {
            Document document = DocumentBuilderFactory
                    .newInstance()
                    .newDocumentBuilder()
                    .newDocument();

            Element root = document.createElementNS(
                    NAMESPACE_URI,
                    responseName
            );

            document.appendChild(root);

            addElement(document, root, "message", message);

            return root;

        } catch (Exception e) {
            throw new RuntimeException("Erreur création réponse SOAP", e);
        }
    }
}