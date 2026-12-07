
package com.unsch.atenciones.repository;

import com.unsch.atenciones.entity.Atencion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AtencionRepository
        extends JpaRepository<Atencion, Long> {
}
