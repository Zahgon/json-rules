/*
 * Copyright (c) 2016 Santanu Sinha <santanu.sinha@gmail.com>
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */
package io.appform.jsonrules.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.BooleanNode;
import com.fasterxml.jackson.databind.node.NumericNode;
import com.fasterxml.jackson.databind.node.TextNode;
import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.Option;
import io.appform.jsonrules.ExpressionEvaluationContext;
import io.appform.jsonrules.config.JacksonConfiguration;

/**
 * Created by santanu on 15/9/16.
 */
public class ComparisonUtils {

    public static final Configuration SUPPRESS_EXCEPTION_CONFIG = JacksonConfiguration.getInstance().getConfiguration().addOptions(Option.SUPPRESS_EXCEPTIONS);

    public static final ObjectMapper mapper = JacksonConfiguration.getInstance().getObjectMapper();

    public static int compare(JsonNode evaluatedNode, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int compare(JsonNode evaluatedNode, Number value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int compare(JsonNode evaluatedNode, Boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int compare(JsonNode evaluatedNode, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean compareForEquality(ExpressionEvaluationContext context, JsonNode evaluatedNode, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean compareForNotEquals(ExpressionEvaluationContext context, JsonNode evaluatedNode, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNodeMissingOrNull(JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean getDefaultResult(Boolean defaultResult, boolean resultIfNull) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ComparisonUtils() {
    }
}
