package crud.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class BookingRepository {
	
	JdbcTemplate jdbcTemplate;
	public BookingRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public boolean saveBooking(String customerName, String date) {
		// implement logic to Save to database
		return false;
	}

	public boolean saveBookings(List<String> customers, String date) {
		// implement logic to save multiple bookings.
		return false;
	}
	/*
	 * Output format: "customer_name - booking_date"
	 * example:
	 * [Tony - 2024-01-15]
	 */
	public List<String> findAllBookings() {
		return new ArrayList<>(); // implement logic to retrieve all bookings from database
	}
}
