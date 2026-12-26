package org.converter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

public class Json_To_XML {

    public static String convert(String json) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode content = mapper.readTree(json.strip());
        String root = "root";

        if (content.isObject() && content.size() == 1) {
            String key = content.fieldNames().next();
            if (!content.get(key).isArray()) {
                root = key;
                content = content.get(key);
            }
        }
        if (content.isArray()) {
            content = mapper.createObjectNode().set("item", content);
        }

        return new XmlMapper()
                .enable(SerializationFeature.INDENT_OUTPUT)
                .writer()
                .withRootName(root)
                .writeValueAsString(content);
    }
}
