package org.example.minijobs.utility;

import org.hibernate.annotations.IdGeneratorType;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@IdGeneratorType(SnowflakeId.SnowflakeGenerator.class)
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.METHOD})
public @interface SnowflakeId {

    class SnowflakeGenerator implements IdentifierGenerator {
        // Khởi tạo singleton worker (workerId = 1, datacenterId = 1)
        private static final SnowflakeIdWorker WORKER = new SnowflakeIdWorker(1L, 1L);

        @Override
        public Object generate(SharedSessionContractImplementor session, Object object) {
            return WORKER.nextId();
        }
    }
}
