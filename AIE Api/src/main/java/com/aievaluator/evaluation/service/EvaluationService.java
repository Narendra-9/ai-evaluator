package com.aievaluator.evaluation.service;

import java.io.IOException;

import org.springframework.http.codec.multipart.FilePart;

import reactor.core.publisher.Mono;

public interface EvaluationService {
	
	Mono<String> evaluateUploadedZipFile(FilePart filePart,Long empId, Long taskId) throws IOException;

}
