CREATE TABLE companies (
                           id BIGINT PRIMARY KEY,
                           name VARCHAR(255) NOT NULL,
                           address VARCHAR(500) NOT NULL,
                           website VARCHAR(255),
                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE jobs (
                      id BIGINT PRIMARY KEY,
                      company_id BIGINT NOT NULL,
                      title VARCHAR(255) NOT NULL,
                      description TEXT,
                      salary_min DECIMAL(15, 2),
                      salary_max DECIMAL(15, 2),
                      location VARCHAR(255) NOT NULL,
                      status VARCHAR(20) NOT NULL DEFAULT 'OPEN',
                      created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                      CONSTRAINT fk_job_company FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE
);

CREATE TABLE applications (
                              id BIGINT PRIMARY KEY,
                              job_id BIGINT NOT NULL,
                              full_name VARCHAR(255) NOT NULL,
                              email VARCHAR(255) NOT NULL,
                              cv_url VARCHAR(500) NOT NULL,
                              applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                              CONSTRAINT fk_app_job FOREIGN KEY (job_id) REFERENCES jobs(id) ON DELETE CASCADE,
                              CONSTRAINT uq_job_email UNIQUE (job_id, email)
);
