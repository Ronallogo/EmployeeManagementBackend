package com.employee.manager;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

@SpringBootTest
class ManagerApplicationTests {

	@Test
	void contextLoads() {
	}
    @Test
    void verifiesModularStructure() {
        ApplicationModules modules = ApplicationModules.of(ManagerApplication.class);
        modules.verify(); // Échoue si les règles modulaires sont violées
    }
    @Test
    void createDocumentation() {
        ApplicationModules modules = ApplicationModules.of(ManagerApplication.class);
        new Documenter(modules)
                .writeDocumentation()
                .writeIndividualModulesAsPlantUml();
    }

}
