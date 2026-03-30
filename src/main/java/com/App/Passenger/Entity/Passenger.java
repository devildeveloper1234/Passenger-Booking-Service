package com.App.Passenger.Entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@Entity
@Table(name = "Passenger")
@AllArgsConstructor
@RequiredArgsConstructor
@NoArgsConstructor
public class Passenger {

//	@SequenceGenerator(sequenceName = "seq")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private Long id;

	@Column(name = "RiderId")
	@NonNull
	private Long riderId;
	@Column(name = "passengerName")
	@NonNull
	private String name;
	@Column(name = "email")
	@NonNull
	private String email;
	@Column(name = "password")
	@NonNull
	private String password;
	@Column(name = "pickUpFrom")
	@NonNull
	private String pickUpLocation;
	@Column(name = "dropTo")
	@NonNull
	private String dropLocation;

	@CreationTimestamp
	@Column(name = "Req_Created_Time")
	private LocalDateTime time;

	@Column(name = "UpdatedTime")
	@UpdateTimestamp
	private LocalDateTime time2;

	public enum status {
		PENDING, CONFIRMED, IN_PROCESS, COMPLETED, CANCELLED,
	}

	@Column(name = "currentStatus")
	public status currentStatus;

}
