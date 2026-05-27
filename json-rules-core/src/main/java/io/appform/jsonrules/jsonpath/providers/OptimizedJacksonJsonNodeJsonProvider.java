package io.appform.jsonrules.jsonpath.providers;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.google.common.annotations.VisibleForTesting;
import com.jayway.jsonpath.Option;
import com.jayway.jsonpath.spi.json.JacksonJsonNodeJsonProvider;
import lombok.Getter;
import java.util.Set;

// Doesn't work with JsonPath expressions that use UDFs/filter expressions since it expects the
// result of expression evaluation to always be a JsonNode.
public class OptimizedJacksonJsonNodeJsonProvider extends JacksonJsonNodeJsonProvider {

    @Getter
    private boolean shouldReturnPathAsList;

    public OptimizedJacksonJsonNodeJsonProvider(Set<Option> options) {
        this.shouldReturnPathAsList = options.contains(Option.AS_PATH_LIST);
    }

    @Override
    public void setArrayIndex(Object array, int index, Object newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    JsonNode createJsonElement(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ArrayNode toJsonArray(Object o) {
        return (ArrayNode) o;
    }
}
