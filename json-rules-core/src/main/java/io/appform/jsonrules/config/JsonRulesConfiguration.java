package io.appform.jsonrules.config;

import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.Option;
import com.jayway.jsonpath.spi.cache.CacheProvider;
import com.jayway.jsonpath.spi.json.JacksonJsonNodeJsonProvider;
import com.jayway.jsonpath.spi.json.JsonProvider;
import com.jayway.jsonpath.spi.mapper.MappingProvider;
import io.appform.jsonrules.jsonpath.caches.UnboundedCache;
import io.appform.jsonrules.jsonpath.providers.OptimizedJacksonJsonNodeJsonProvider;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
public class JsonRulesConfiguration {

    @Getter
    private static Configuration configuration;

    private static JacksonConfiguration defaultJacksonConfiguration = JacksonConfiguration.getInstance();

    static {
        synchronized (JsonRulesConfiguration.class) {
            configuration = getConfiguration(defaultJacksonConfiguration.jsonProvider(), defaultJacksonConfiguration.mappingProvider(), defaultJacksonConfiguration.options());
        }
    }

    public static void configure(final PerformanceSafetyPreference performanceSafetyPreference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Enable support for complex JSONPath expressions like UDFs, filter expressions, etc.
    // See supported operators here - https://github.com/json-path/JsonPath?tab=readme-ov-file#operators
    // See supported UDFs here - https://github.com/json-path/JsonPath?tab=readme-ov-file#functions
    public static void enableSupportForComplexJsonPathExpressions(final boolean flag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum PerformanceSafetyPreference {

        SPEED, SAFETY
    }

    private static Configuration getConfiguration(final JsonProvider jsonProvider, final MappingProvider mappingProvider, final Set<Option> options) {
        return new Configuration.ConfigurationBuilder().jsonProvider(jsonProvider).mappingProvider(mappingProvider).options(options).build();
    }
}
