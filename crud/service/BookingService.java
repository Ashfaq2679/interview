package crud.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import crud.repository.BookingRepository;

@Service
public class BookingService {

	@Autowired
	private BookingRepository bookingRepository;
	
	List<String> customers = Arrays.asList("", "John Doe", "Jane Smith", null,"Alice Johnson"); 

	public boolean book(String customerName, String date) {
		// Save to database (simulated)
		return bookingRepository.saveBooking(customerName, date);
	}

	public boolean book(List<String> customers, String date) {
		// Save to database (simulated)
		return bookingRepository.saveBookings(customers, date);
	}
	
	public List<String> findAllBookings() {
		return bookingRepository.findAllBookings(); // implement logic to retrieve all bookings from database
	}
}
