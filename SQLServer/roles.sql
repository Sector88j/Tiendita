SELECT * FROM db_proyecto_1.roles;
ALTER TABLE roles
ADD CONSTRAINT uk_role_name UNIQUE(name);