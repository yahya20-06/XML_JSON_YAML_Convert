package org.converter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamReader;
import java.io.StringReader;

public class XML_To_JSON {

    public static String convert(String xml) throws Exception {
        return new ObjectMapper()
                .writerWithDefaultPrettyPrinter()
                .writeValueAsString(read(xml));
    }

    // Lit le XML et conserve le nom de la balise racine
    static JsonNode read(String xml) throws Exception {
        JsonNode content = new XmlMapper().readTree(xml);

        XMLInputFactory factory = XMLInputFactory.newInstance();
        factory.setProperty(XMLInputFactory.SUPPORT_DTD, false);
        XMLStreamReader reader = factory.createXMLStreamReader(new StringReader(xml));
        while (reader.next() != XMLStreamConstants.START_ELEMENT) {

        }

        ObjectNode result = new ObjectMapper().createObjectNode();
        result.set(reader.getLocalName(), content);
        return result;
    }
}
