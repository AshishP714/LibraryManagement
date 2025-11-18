package com.service;

import com.dao.BookDao;

public class BookService {

	public void insertData() throws Exception{
		BookDao book = new BookDao();
		book.insertData();
	}
	
	public void updateData() throws Exception{
		BookDao book = new BookDao();
		book.updateData();
	}
	
	public void deleteData() throws Exception{
		BookDao book = new BookDao();
		book.deleteData();
	}
	
	public void printData() throws Exception{
		BookDao book = new BookDao();
		book.printData();
	}
}
