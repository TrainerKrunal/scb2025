package com.example.scb.chennai.denali.advancedjpa;

import com.example.scb.chennai.denali.advancedjpa.model.Customer;
import com.example.scb.chennai.denali.advancedjpa.model.Student;
import com.example.scb.chennai.denali.advancedjpa.model.StudentIdCard;
import com.example.scb.chennai.denali.advancedjpa.repository.CustomerRepository;
import com.example.scb.chennai.denali.advancedjpa.repository.StudentIdCardRepository;
import com.example.scb.chennai.denali.advancedjpa.repository.StudentRepository;
import com.github.javafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class AdvancedjpaApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdvancedjpaApplication.class, args);
	}

	@Bean
//	CommandLineRunner commandLineRunner(StudentRepository studentRepository,
//										StudentIdCardRepository studentIdCardRepository) {
//		return args -> {
//
//			Faker faker=new Faker();
//			String firstName=faker.name().firstName();
//			String lastName=faker.name().lastName();
//			String email=String.format("%s.%s@gmail.com",firstName,lastName);
//			int age=faker.number().numberBetween(18,25);
//
//
//			Student student=new Student(firstName,lastName,email,age);
//			StudentIdCard studentIdCard=new StudentIdCard("123456789",student);
//			System.out.println("Saving ID Card");
//			studentIdCardRepository.save(studentIdCard);
//
//
//
//			System.out.println("----------Fetching a student---------");
//
//
//			Optional<Student> optionalStudent=studentRepository.findById(1L);
//
//			if(optionalStudent.isPresent()){
//				System.out.println(optionalStudent.get());
//			}
//
//			System.out.println("------ Fetch an ID Card ------------");
//
//			Optional<StudentIdCard> optionalStudentIdCard=studentIdCardRepository.findById(1L);
//			if(optionalStudentIdCard.isPresent()){
//				System.out.println(optionalStudentIdCard.get());
//			}
//
//
//				};
//
//
//			}
//			;



	CommandLineRunner commandLineRunner(CustomerRepository customerRepository) {
		return args -> {
			Customer tom = new Customer(0,"Tom","tom@gmail.com","Current",99887744L,LocalDate.now());

			customerRepository.save(tom);

			Customer alex = new Customer(0,"Alex","alex@gmail.com","Current",99887766L,LocalDate.now());

			Customer mike = new Customer(0,"Mike","mike@gmail.com","Savings",99887755L,LocalDate.now());

			customerRepository.saveAll(List.of(alex,mike));

			generateRandomCustomers(customerRepository);
			System.out.println("----------Native Queries -------------");
			Optional<Customer> optionalCustomer = customerRepository.selectCustomerByEmail("tom@gmail.com","Tom");


			if(optionalCustomer.isPresent()){
				System.out.println(optionalCustomer.get());
			}
			List<Customer> customerswithNameAndAccountType =
					customerRepository.selectCustomerWithNameLikeAndAccountType("A","Current");


			for(Customer c: customerswithNameAndAccountType){
				System.out.println(c);
			}

			System.out.println("----------Soring-----------");
			sortCustomers(customerRepository);

			System.out.println("===========paging-----------");
			PageRequest pageRequest = PageRequest.of(0,25);
			Page<Customer> page = customerRepository.findAll(pageRequest);
			System.out.println(page);
			List<Customer> customersListByPage = page.toList();
			for (Customer c : customersListByPage){
				System.out.println(c);
			}

//			System.out.println("-----------Updating Tom----------");
//			Optional<Customer> optionalCustomer2 = customerRepository.findById(1);
//			if (optionalCustomer2.isPresent()){
//				Customer tomCopy = optionalCustomer2.get();
//				System.out.println(tomCopy);
//				tomCopy.setName("Thomas");
//				tomCopy.setEmail("thomas@gmail.com");
//				customerRepository.save(tomCopy);
//			}

			System.out.println("----------Custom Queries-----------");
			int sizePerPage = 25;
			for (int pageNumber=0;pageNumber<page.getTotalPages();pageNumber++){
				PageRequest pageRequest1 = PageRequest.of(pageNumber,sizePerPage);
				System.out.println("----- Displaying Page Numbers : "+ (pageNumber+1)+"/"+(page.getTotalPages())+"---");
				Page<Customer> page1 = customerRepository.findAll(pageRequest1);
				List<Customer> customersByPage = page1.toList();
				for (Customer c: customersByPage){
					System.out.println(c);
				}
			}




//			System.out.println("-------Customers containing something in name ");
//			List<Customer> customersByNameContaining = customerRepository.findCustomersByNameIsContaining("x");
//
//			for (Customer customer : customersByNameContaining){
//				System.out.println(customer);
//			}
//
//			System.out.println("----- Customers whose account were created after a particular date ---- ");
//			List<Customer> customersAfterDate=
//					customerRepository.findCustomersByAccountCreationDateAfter(LocalDate.parse("2022-01-01"));
//
//			for(Customer customer: customersAfterDate){
//				System.out.println(customer);
//			}


		};
	}


		private void sortCustomers (CustomerRepository customerRepository){

			Sort sort = Sort.by("name").ascending();
			List<Customer> customersListSorted = customerRepository.findAll(sort);

			for (Customer c : customersListSorted) {
				System.out.println(c);
			}




		}


	private void generateRandomCustomers(CustomerRepository customerRepository){

		Faker faker=new Faker();

		for(int index=1;index<=100;index++){
			String name=faker.name().fullName();
			String email=String.format("%s@gmail.com",name);
			String accountType=index%2==0?"Savings":"Current";
			long contact=faker.number().numberBetween(99887755L,999888555L);
			Date accountCreationDate=faker.date().between(new Date(),new Date(2015,01,01));
			LocalDate accountCreationLocalDate=
					LocalDate.ofInstant(accountCreationDate.toInstant(), ZoneId.systemDefault());

			Customer customer=new Customer(0,name,email,accountType,contact,accountCreationLocalDate);
			customerRepository.save(customer);
		}
	}

}
