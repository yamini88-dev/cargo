package org.Client;

import org.Company.Company;

public class Client extends Company{
	public void clientName()
	{
System.out.println("client name :zomato");
	}
public static void main(String[] args) {
	Client e = new Client();
	e.companyName();
	e.clientName();
}
}