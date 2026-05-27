package io.appform.jsonrules.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.Option;
import com.jayway.jsonpath.spi.json.JacksonJsonNodeJsonProvider;
import com.jayway.jsonpath.spi.json.JsonProvider;
import com.jayway.jsonpath.spi.mapper.JacksonMappingProvider;
import com.jayway.jsonpath.spi.mapper.MappingProvider;
import io.appform.jsonrules.jsonpath.providers.OptimizedJacksonJsonNodeJsonProvider;
import lombok.Getter;
import java.util.EnumSet;
import java.util.Set;

public final class JacksonConfiguration implements Configuration.Defaults {

    @Getter
    private static final JacksonConfiguration instance = new JacksonConfiguration();

    private final JacksonJsonNodeJsonProvider jsonProvider = new JacksonJsonNodeJsonProvider();

    private final JacksonMappingProvider mappingProvider = new JacksonMappingProvider();

    @Override
    public JsonProvider jsonProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MappingProvider mappingProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Option> options() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectMapper getObjectMapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Configuration getConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
