package org.sw.retobackendsw.dto;

import java.util.Map;

public record ApiErrorDetails(
        String path,
        Map<String, Object> extra
) {}