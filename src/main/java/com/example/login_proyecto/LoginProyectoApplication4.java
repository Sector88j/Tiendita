package com.example.login_proyecto;

import com.example.login_proyecto.entity.Empleado;
import com.example.login_proyecto.entity.Roles;
import com.example.login_proyecto.repository.EmpleadoRepository;
import com.example.login_proyecto.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;


@SpringBootApplication
public class LoginProyectoApplication4 {

	public static void main(String[] args) {
		SpringApplication.run(LoginProyectoApplication4.class, args);
	}
	
	/*@Bean
	CommandLineRunner initProducto(ProductService productService){
		return args -> {
			Product p = new Product();
			p.setName("Pilsener");
			p.setMarca("Constancia");
			p.setPrice(1.75);
			p.setSku("A10002");
			p.setDescription("Una Bebida con alchol y mas");
			productService.save(p);
		};
	}*/

	/*@Bean
	@Profile("dev")
	CommandLineRunner initProductos(ProductService productService) {
		return args -> {
			// datos de prueba
		};
	}*/

	@Bean
	@Profile("dev")
	CommandLineRunner initAdmin(
			EmpleadoRepository empleadoRepository,
			RoleRepository rolesRepository,
			PasswordEncoder passwordEncoder
	) {
		return args -> {

			// 🔹 Crear rol ADMIN si no existe
			Roles adminRole = rolesRepository.findByName("ROLE_ADMIN")
					.orElseGet(() -> rolesRepository.save(new Roles("ROLE_ADMIN")));

			// 🔹 Verificar si ya existe admin
			if (empleadoRepository.findByNombre("admin")/*&&
					empleadoRepository.findByEmail("admin@gmail.com").isEmpty())*/.isEmpty()) {

				Empleado admin = new Empleado();
				admin.setNombre("admin");
				admin.setEmail("admin@gmail.com");
				admin.setTelefono("12345678");
				admin.setPassword(passwordEncoder.encode("admin123"));
				admin.setEnabled(true);

				admin.setRoles(List.of(adminRole));

				empleadoRepository.save(admin);

				System.out.println("🔥 ADMIN CREADO: admin / admin123");
			}
		};
	}
}
