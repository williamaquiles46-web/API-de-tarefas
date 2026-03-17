package com.tarefas.todolist;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TodolistApplication {

	public static void main(String[] args) {
		SpringApplication.run(TodolistApplication.class, args);
	}

	@Bean
	CommandLineRunner initDatabase(TarefaRepository repository) {
		return args -> {
			Tarefa t1 = new Tarefa();
			t1.setTitulo("Estudar para a prova da UFS");
			t1.setConcluida(false);
			repository.save(t1);
			System.out.println(">>> Tarefa de teste salva com sucesso!");
		};
	}
}