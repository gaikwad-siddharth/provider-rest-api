package in.siddharth.service;

import in.siddharth.request.Passenger;
import in.siddharth.response.Ticket;

public interface BookService {
	
	public Ticket bookTicket(Passenger passenger);
	
	public Ticket getTicket(Integer ticketNumber);

}
