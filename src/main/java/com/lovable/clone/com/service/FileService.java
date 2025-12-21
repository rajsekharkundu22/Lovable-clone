package com.lovable.clone.com.service;

import com.lovable.clone.com.dto.file.FileContentResponse;
import com.lovable.clone.com.dto.file.FileNode;

import java.util.List;

public interface FileService {

    List<FileNode> getFileTree(Long userId, Long projectId);

    FileContentResponse getFileContent(Long userId, Long projectId, String path);
}
