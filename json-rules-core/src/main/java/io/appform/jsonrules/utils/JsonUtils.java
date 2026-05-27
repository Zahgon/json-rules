package io.appform.jsonrules.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.TextNode;
import io.appform.jsonrules.config.JacksonConfiguration;
import lombok.experimental.UtilityClass;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

@UtilityClass
public class JsonUtils {

    public static Set<Object> convertToJsonNode(Set<Object> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertToString(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Set<Object> convertToSet(final ArrayNode arrayNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean checkAllMatch(final ArrayNode arrayNode, final Set<Object> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean checkAnyMatch(final ArrayNode arrayNode, final Set<Object> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
