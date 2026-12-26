package org.converter;

import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;

public class XML_To_YAML {

    public static String convert(String xml) throws Exception {
        return new YAMLMapper().writeValueAsString(XML_To_JSON.read(xml));
    }
}
