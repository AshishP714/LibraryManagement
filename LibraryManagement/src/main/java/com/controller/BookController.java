package com.controller;

import com.service.BookService;

public class BookController {

	public static void main(String[] args) throws Exception {
		BookService bservice = new BookService();
		bservice.insertData();
//		bservice.updateData();
//		bservice.deleteData();
		bservice.printData();
	}
}
