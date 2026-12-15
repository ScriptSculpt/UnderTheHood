package com.scriptsculpt.server.repository;

import com.scriptsculpt.server.model.ResponseStruct;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppRepository extends JpaRepository<ResponseStruct, Integer> {
}
