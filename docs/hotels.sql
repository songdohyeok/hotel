DROP TABLE IF EXISTS reservations;
DROP TABLE IF EXISTS rooms;
DROP TABLE IF EXISTS hotels;


CREATE TABLE IF NOT EXISTS `hotels`
(
    `hotel_id` BIGINT       NOT NULL AUTO_INCREMENT,
    `name`     VARCHAR(100) NOT NULL,
    PRIMARY KEY (`hotel_id`)
)
    ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS `rooms`
(
    `room_id`      BIGINT       NOT NULL AUTO_INCREMENT,
    `hotel_id`     BIGINT       NOT NULL,
    `name`         VARCHAR(100) NOT NULL,
    `capacity`     TINYINT      NOT NULL,
    `floor`        TINYINT      NOT NULL,
    `bathtub_flag` TINYINT(1)   NOT NULL DEFAULT 1,
    `view_type`    TINYINT      NOT NULL,
    off_peak_price INT NOT NULL,
    peak_price INT NOT NULL,
    `created_at`   DATETIME     NOT NULL,
    PRIMARY KEY (`room_id`),
    INDEX `fk_Rooms_hotels_idx` (`hotel_id` ASC),
    CONSTRAINT `fk_Rooms_hotels`
        FOREIGN KEY (`hotel_id`)
            REFERENCES `hotels` (`hotel_id`)
            ON DELETE NO ACTION
            ON UPDATE NO ACTION
)
    ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS reservations
(
    reservation_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id        BIGINT      NOT NULL,
    room_id        BIGINT      NOT NULL,
    check_in_date  DATE        NOT NULL,
    check_out_date DATE        NOT NULL,
    guest_count    INT         NOT NULL,
    status         VARCHAR(20) NOT NULL DEFAULT 'CONFIRMED',
    price          BIGINT      NOT NULL,
    created_at     DATETIME    NOT NULL,
    CONSTRAINT fk_reservations_room FOREIGN KEY (room_id) REFERENCES rooms (room_id)
);

insert into hotels values (100, 'Hilton');

INSERT INTO rooms (hotel_id, name, capacity, floor, bathtub_flag, view_type, off_peak_price, peak_price, created_at)
VALUES (100, 'WestWing 1101', 1, 11, 0, 0, 30000, 50000, NOW());

INSERT INTO rooms (hotel_id, name, capacity, floor, bathtub_flag, view_type, off_peak_price, peak_price, created_at)
VALUES (100, 'WestWing 1102', 2, 11, 0, 0, 50000, 80000, NOW());

INSERT INTO rooms (hotel_id, name, capacity, floor, bathtub_flag, view_type, off_peak_price, peak_price, created_at)
VALUES (100, 'WestWing 1103', 2, 11, 1, 0, 100000, 150000, NOW());

INSERT INTO rooms (hotel_id, name, capacity, floor, bathtub_flag, view_type, off_peak_price, peak_price, created_at)
VALUES (100, 'WestWing 1201', 4, 12, 1, 1, 200000, 300000, NOW());

INSERT INTO rooms (hotel_id, name, capacity, floor, bathtub_flag, view_type, off_peak_price, peak_price, created_at)
VALUES (100, 'WestWing 1301', 4, 13, 1, 2, 150000, 200000, NOW());

INSERT INTO rooms (hotel_id, name, capacity, floor, bathtub_flag, view_type, off_peak_price, peak_price, created_at)
VALUES (100, 'WestWing 2001', 10, 20, 1, 2, 1500000, 3000000, NOW());