CREATE DATABASE IF NOT EXISTS event_management;
USE event_management;

CREATE TABLE IF NOT EXISTS users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL,
  role VARCHAR(20) NOT NULL DEFAULT 'USER'
);

CREATE TABLE IF NOT EXISTS categories (
  category_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  category_name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS venues (
  venue_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  venue_name VARCHAR(150) NOT NULL,
  address VARCHAR(255) NOT NULL,
  city VARCHAR(100) NOT NULL,
  capacity INT,
  price DECIMAL(10,2)
);

CREATE TABLE IF NOT EXISTS organizers (
  organizer_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  organizer_name VARCHAR(150) NOT NULL,
  email VARCHAR(150)
);

CREATE TABLE IF NOT EXISTS events (
  event_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  event_name VARCHAR(150) NOT NULL,
  description TEXT,
  event_date DATE NOT NULL,
  start_time TIME,
  end_time TIME,
  category_id BIGINT,
  venue_id BIGINT,
  organizer_id BIGINT,
  capacity INT,
  price DECIMAL(10,2) DEFAULT 0,
  status VARCHAR(30) DEFAULT 'UPCOMING',
  CONSTRAINT fk_event_category FOREIGN KEY (category_id) REFERENCES categories(category_id),
  CONSTRAINT fk_event_venue FOREIGN KEY (venue_id) REFERENCES venues(venue_id),
  CONSTRAINT fk_event_organizer FOREIGN KEY (organizer_id) REFERENCES organizers(organizer_id)
);

CREATE TABLE IF NOT EXISTS bookings (
  booking_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  event_id BIGINT NOT NULL,
  quantity INT NOT NULL,
  total_amount DECIMAL(10,2) NOT NULL,
  status VARCHAR(30) DEFAULT 'CONFIRMED',
  booked_at DATETIME,
  CONSTRAINT fk_booking_user FOREIGN KEY (user_id) REFERENCES users(id),
  CONSTRAINT fk_booking_event FOREIGN KEY (event_id) REFERENCES events(event_id)
);

INSERT IGNORE INTO categories(category_name) VALUES ('Conference'),('Concert'),('Workshop'),('Wedding');
INSERT IGNORE INTO users(name,email,password,role) VALUES ('Administrator','admin@gmail.com','admin123','ADMIN'),('Demo User','user@gmail.com','user123','USER');
INSERT IGNORE INTO organizers(organizer_name,email) VALUES ('Eventify Team','events@example.com');
