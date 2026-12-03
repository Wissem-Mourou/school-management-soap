package school_soap.school;

import java.util.List;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

@Endpoint
public class EnrollmentEndpoint {

    private static final String NAMESPACE = "http://school.com/soap";

    private final EnrollmentService enrollmentService;

    public EnrollmentEndpoint(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "addEnrollmentRequest")
    @ResponsePayload
    public Element addEnrollment(@RequestPayload Element request) throws Exception {

        Long studentId = getLongValue(request, "studentId");
        Long courseId = getLongValue(request, "courseId");

        Enrollment enrollment =
                enrollmentService.inscrireStudent(studentId, courseId);

        Document document = createDocument();

        Element response = createElement(document, "addEnrollmentResponse");
        Element enrollmentElement = createElement(document, "enrollment");

        addTextElement(document, enrollmentElement, "id",
                enrollment.getId().toString());

        addTextElement(document, enrollmentElement, "studentId",
                enrollment.getStudent().getId().toString());

        addTextElement(document, enrollmentElement, "courseId",
                enrollment.getCourse().getId().toString());

        addTextElement(document, enrollmentElement, "dateInscription",
                enrollment.getDateInscription().toString());

        response.appendChild(enrollmentElement);
        document.appendChild(response);

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "getEnrollmentsByStudentRequest")
    @ResponsePayload
    public Element getEnrollmentsByStudent(@RequestPayload Element request)
            throws Exception {

        Long studentId = getLongValue(request, "studentId");

        List<Enrollment> enrollments =
                enrollmentService.getEnrollmentsByStudent(studentId);

        Document document = createDocument();

        Element response =
                createElement(document, "getEnrollmentsByStudentResponse");

        for (Enrollment enrollment : enrollments) {

            Element enrollmentElement =
                    createElement(document, "enrollments");

            addTextElement(document, enrollmentElement, "id",
                    enrollment.getId().toString());

            addTextElement(document, enrollmentElement, "studentId",
                    enrollment.getStudent().getId().toString());

            addTextElement(document, enrollmentElement, "courseId",
                    enrollment.getCourse().getId().toString());

            addTextElement(document, enrollmentElement, "dateInscription",
                    enrollment.getDateInscription().toString());

            response.appendChild(enrollmentElement);
        }

        document.appendChild(response);

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "deleteEnrollmentRequest")
    @ResponsePayload
    public Element deleteEnrollment(@RequestPayload Element request)
            throws Exception {

        Long id = getLongValue(request, "id");

        enrollmentService.annulerInscription(id);

        Document document = createDocument();

        Element response =
                createElement(document, "deleteEnrollmentResponse");

        addTextElement(document, response, "message",
                "Inscription supprimee avec succes !");

        document.appendChild(response);

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "getAllEnrollmentsRequest")
    @ResponsePayload
    public Element getAllEnrollments(@RequestPayload Element request)
            throws Exception {

        List<Enrollment> enrollments =
                enrollmentService.getAllEnrollments();

        Document document = createDocument();

        Element response =
                createElement(document, "getAllEnrollmentsResponse");

        for (Enrollment enrollment : enrollments) {

            Element enrollmentElement =
                    createElement(document, "enrollments");

            addTextElement(document, enrollmentElement, "id",
                    enrollment.getId().toString());

            addTextElement(document, enrollmentElement, "studentId",
                    enrollment.getStudent().getId().toString());

            addTextElement(document, enrollmentElement, "courseId",
                    enrollment.getCourse().getId().toString());

            addTextElement(document, enrollmentElement, "dateInscription",
                    enrollment.getDateInscription().toString());

            response.appendChild(enrollmentElement);
        }

        document.appendChild(response);

        return response;
    }

    private Long getLongValue(Element request, String tagName) {

        NodeList nodes = request.getElementsByTagNameNS("*", tagName);

        if (nodes.getLength() == 0) {
            throw new IllegalArgumentException(
                    "Le champ XML '" + tagName + "' est absent de la requête SOAP."
            );
        }

        String value = nodes.item(0).getTextContent().trim();

        if (value.isEmpty()) {
            throw new IllegalArgumentException(
                    "Le champ XML '" + tagName + "' est vide."
            );
        }

        return Long.parseLong(value);
    }

    private Document createDocument()
            throws ParserConfigurationException {

        DocumentBuilderFactory factory =
                DocumentBuilderFactory.newInstance();

        factory.setNamespaceAware(true);

        return factory.newDocumentBuilder().newDocument();
    }

    private Element createElement(Document document, String name) {

        return document.createElementNS(NAMESPACE, name);
    }

    private void addTextElement(
            Document document,
            Element parent,
            String name,
            String value) {

        Element element = createElement(document, name);

        element.setTextContent(value);

        parent.appendChild(element);
    }
}