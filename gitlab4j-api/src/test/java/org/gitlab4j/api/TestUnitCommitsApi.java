package org.gitlab4j.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.mock;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import jakarta.ws.rs.core.MultivaluedMap;
import jakarta.ws.rs.core.Response;

import org.junit.jupiter.api.Test;

class TestUnitCommitsApi {
    private MultivaluedMap<String, String> params;

    private final CommitsApi api = new CommitsApi(mock(GitLabApi.class)) {
        @Override
        protected Response get(Response.Status status, MultivaluedMap<String, String> queryParams, Object... pathArgs) {
            params = queryParams;
            return Response.ok(new ByteArrayInputStream("[]".getBytes(StandardCharsets.UTF_8)))
                    .build();
        }
    };

    @Test
    void sendsFollowOnlyWhenSpecified() throws GitLabApiException {
        api.getCommits(1L, null, null, null, "file.txt", null, null, null, false, 20);
        assertEquals("false", params.getFirst("follow"));

        api.getCommits(1L, null, null, null, "file.txt", null, null, null, true);
        assertEquals("true", params.getFirst("follow"));

        api.getCommits(1L, null, null, null, "file.txt", null, null, null, 20);
        assertFalse(params.containsKey("follow"));
    }
}
