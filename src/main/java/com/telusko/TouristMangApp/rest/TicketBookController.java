package com.telusko.TouristMangApp.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.telusko.TouristMangApp.model.Passenger;
import com.telusko.TouristMangApp.model.Ticket;
import com.telusko.TouristMangApp.service.ITicketBookingService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/book-ticket")
@Tag(name="TicketBookingAPIS", description="APIS to book ticket by passing passenegr info ")
public class TicketBookController 
{
	@Autowired
	private ITicketBookingService service;
	
	@PostMapping("/getTicketNumber")
	@Operation(summary="POST operation", description="API will accept json type of passeneger info and will return ticket number")
	public ResponseEntity<Ticket> registerPassenger(@RequestBody Passenger passenger)
	{
		Passenger pass=service.registerPassenger(passenger);
		Ticket ticket=new Ticket();
		ticket.setTicketNumber(pass.getPid());
//		Integer id=pass.getPid();
//		String ticket="ticket- "+id;
		return new ResponseEntity<Ticket>(ticket, HttpStatus.OK);
		
	}
	
	@GetMapping("/getTicket/{ticketNumber}")
	@Operation(summary="GET operation", description="API will accept ticket number info and will return detailed ticket object")
	public ResponseEntity<Ticket> getFullTicketInfo(@PathVariable("ticketNumber") Integer ticketNumber)
	{
		Passenger passenger = service.fetchPassengerDetails(ticketNumber);
		
		Ticket ticket=new Ticket();
		ticket.setTicketNumber(ticketNumber);
		ticket.setName(passenger.getName());
		ticket.setDeparture(passenger.getDeparture());
		ticket.setArrival(passenger.getArrival());
		ticket.setDateOfJourney(passenger.getDateOfJourney());
		ticket.setStatus("confirmed");
		ticket.setTicketCost(444.45);
		
		return new ResponseEntity<Ticket>(ticket, HttpStatus.OK);

		
	}

}
