package com.lovable.clone.com.dto.file;

import java.time.Instant;

public record FileNode(String path, Instant modifiedAt, Long size, String type) {
}
