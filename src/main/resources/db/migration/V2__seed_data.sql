INSERT INTO companies (id, name, address, website) VALUES
  (1868123456789012480, 'TechCorp Vietnam', 'Phường Sài Gòn, Quận 1, TP.HCM', 'https://techcorp.vn'),
  (1868123456789012481, 'DataSolutions', 'Phường Yên Hòa, Cầu Giấy, Hà Nội', 'https://datasolutions.io');

INSERT INTO jobs (id, company_id, title, description, salary_min, salary_max, location, status) VALUES
  (1868123456789012500, 1868123456789012480, 'Backend Java Developer (Spring Boot)', 'Phát triển RESTful API, làm việc với PostgreSQL.', 15000000, 25000000, 'Ho Chi Minh', 'OPEN'),
  (1868123456789012501, 1868123456789012480, 'Frontend ReactJS Developer', 'Xây dựng giao diện web hiện đại.', 12000000, 20000000, 'Ho Chi Minh', 'CLOSED'),
  (1868123456789012502, 1868123456789012481, 'Java Intern / Fresher', 'Được đào tạo thực chiến dự án thật.', 5000000, 8000000, 'Ha Noi', 'OPEN');
