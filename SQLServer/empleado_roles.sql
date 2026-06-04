SELECT * FROM db_proyecto_1.empleado_roles;
CREATE INDEX idx_empleado_id ON empleado_roles(empleado_id);
CREATE INDEX idx_roles_id ON empleado_roles(roles_id);
ALTER TABLE empleado_roles
ADD CONSTRAINT uk_empleado_rol UNIQUE (empleado_id, roles_id);