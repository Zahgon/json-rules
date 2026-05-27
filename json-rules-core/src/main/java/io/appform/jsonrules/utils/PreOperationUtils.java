/*
  Copyright (c) 2017 Mohammed Irfanulla S <mohammed.irfanulla.s1@gmail.com>

  Licensed under the Apache License, Version 2.0 (the "License");
  you may not use this file except in compliance with the License.
  You may obtain a copy of the License at

  http://www.apache.org/licenses/LICENSE-2.0

  Unless required by applicable law or agreed to in writing, software
  distributed under the License is distributed on an "AS IS" BASIS,
  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  See the License for the specific language governing permissions and
  limitations under the License.
 */
package io.appform.jsonrules.utils;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.experimental.UtilityClass;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.temporal.ChronoField;
import java.util.Date;

@UtilityClass
public class PreOperationUtils {

    private static final String MONTH_OF_YEAR = "month_of_year";

    private static final String WEEK_OF_YEAR = "week_of_year";

    private static final String WEEK_OF_MONTH = "week_of_month";

    private static final String DAY_OF_YEAR = "day_of_year";

    private static final String DAY_OF_MONTH = "day_of_month";

    private static final String DAY_OF_WEEK = "day_of_week";

    private static final String HOUR_OF_DAY = "hour_of_day";

    private static final String MINUTE_OF_HOUR = "minute_of_hour";

    public static final String YEAR = "year";

    public static int getFromDateTime(OffsetDateTime dateTime, String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static OffsetDateTime getDateTime(long epoch, String zoneOffSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static OffsetDateTime getDateTime(String dateTimeStr, String zoneOffSet, String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime getLocalDateTime(long epoch, String timeZone) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNumericRepresentation(JsonNode evaluatedNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static OffsetDateTime throwInvalidDate() {
        throw new IllegalArgumentException("Operand doesnot represent a valid date");
    }

    private static boolean isEpochInMillis(long epoch) {
        // Safe check to know if epoch is in milli seconds for all dates between 1973 to
        // 5138
        return String.valueOf(epoch).length() >= 12;
    }
}
