/**
 * Copyright (c) 2021 Mohammed Irfanulla S <mohammed.irfanulla.s1@gmail.com>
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
 */
package io.appform.jsonrules.expressions.debug;

import com.fasterxml.jackson.databind.JsonNode;
import com.jayway.jsonpath.PathNotFoundException;
import io.appform.jsonrules.Expression;
import io.appform.jsonrules.ExpressionType;
import io.appform.jsonrules.ExpressionVisitor;
import io.appform.jsonrules.expressions.array.ContainsAllExpression;
import io.appform.jsonrules.expressions.array.ContainsAnyExpression;
import io.appform.jsonrules.expressions.array.InExpression;
import io.appform.jsonrules.expressions.array.NotInExpression;
import io.appform.jsonrules.expressions.composite.AndExpression;
import io.appform.jsonrules.expressions.composite.NotExpression;
import io.appform.jsonrules.expressions.composite.OrExpression;
import io.appform.jsonrules.expressions.equality.EqualsExpression;
import io.appform.jsonrules.expressions.equality.NotEqualsExpression;
import io.appform.jsonrules.expressions.meta.ExistsExpression;
import io.appform.jsonrules.expressions.meta.NotExistsExpression;
import io.appform.jsonrules.expressions.numeric.*;
import io.appform.jsonrules.expressions.string.*;
import io.appform.jsonrules.utils.JsonPathUtils;
import io.appform.jsonrules.utils.JsonUtils;
import lombok.Builder;
import lombok.Data;
import lombok.val;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Data
@Builder
public class ExpressionDebugger implements ExpressionVisitor<FailureDetail> {

    private static final FailureDetail DEFAULT_SUCCESS_RESPONSE = FailureDetail.builder().failed(false).build();

    private final Expression expression;

    private final JsonNode node;

    public FailureDetail debug() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(AndExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(OrExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(NotExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(ExistsExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(NotExistsExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(GreaterThanExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(GreaterThanEqualsExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(LessThanExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(LessThanEqualsExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(EqualsExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(NotEqualsExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(EmptyExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(NotEmptyExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(StartsWithExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(EndsWithExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(MatchesExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(InExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(NotInExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(ContainsAnyExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(ContainsAllExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FailureDetail visit(BetweenExpression expression, JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<FailureDetail> evaluteChildren(List<Expression> expressions, JsonNode node) {
        return expressions.stream().map(e -> e.accept(this, node)).filter(FailureDetail::isFailed).collect(Collectors.toList());
    }

    private FailureDetail generateDetails(final ExpressionType type, final List<FailureDetail> details) {
        return FailureDetail.builder().expressionType(type).failed(true).reason(details.stream().map(FailureDetail::getReason).flatMap(Collection::stream).collect(Collectors.toList())).build();
    }

    private FailureDetail generateDetails(final ExpressionType type, final String expressionPath, final Object value, final boolean result, final String reason) {
        if (result) {
            return DEFAULT_SUCCESS_RESPONSE;
        }
        return FailureDetail.builder().expressionType(type).path(expressionPath).value(value).failed(true).reason(Collections.singletonList(reason)).build();
    }

    private Object fetchValue(JsonNode jsonNode, String path) {
        if (jsonNode != null && path != null) {
            try {
                return JsonPathUtils.read(jsonNode, path);
            } catch (PathNotFoundException e) {
                // ignore
            }
        }
        return null;
    }
}
