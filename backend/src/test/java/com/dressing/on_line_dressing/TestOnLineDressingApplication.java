package com.dressing.on_line_dressing;

import org.springframework.boot.SpringApplication;

public class TestOnLineDressingApplication {

	public static void main(String[] args) {
		SpringApplication.from(OnLineDressingApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
