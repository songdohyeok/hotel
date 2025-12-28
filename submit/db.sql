CREATE TABLE `reservations` (
                                `reservation_id`	BIGINT	NOT NULL	COMMENT 'AUTO_INCREMENT',
                                `room_id`	BIGINT	NOT NULL,
                                `user_id`	BIGINT	NOT NULL,
                                `check_in_date`	DATE	NOT NULL,
                                `check_out_date`	DATE	NOT NULL,
                                `guest_count`	INT	NOT NULL,
                                `status`	VARCHAR(20)	NOT NULL	DEFAULT 'CONFIRMED',
                                `price`	BIGINT	NOT NULL,
                                `created_at`	DATETIME	NOT NULL
);

CREATE TABLE `hotels` (
                          `hotel_id`	BIGINT	NOT NULL	COMMENT 'AUTO_INCREMENT',
                          `name`	VARCHAR(100)	NOT NULL
);

CREATE TABLE `rooms` (
                         `room_id`	BIGINT	NOT NULL	COMMENT 'AUTO_INCREMENT',
                         `hotel_id`	BIGINT	NOT NULL,
                         `name`	VARCHAR(100)	NOT NULL,
                         `capacity`	TINYINT	NOT NULL,
                         `floor`	TINYINT	NOT NULL,
                         `bathtub_flag`	TINYINT(1)	NOT NULL,
                         `view_type`	TINYINT	NOT NULL,
                         `off_peak_price`	INT	NOT NULL,
                         `peak_price`	INT	NOT NULL,
                         `created_at`	DATETIME	NOT NULL,
                         `INDEX`	`fk_Rooms_hotels_idx`	NULL
);

ALTER TABLE `reservations` ADD CONSTRAINT `PK_RESERVATIONS` PRIMARY KEY (
                                                                         `reservation_id`
    );

ALTER TABLE `hotels` ADD CONSTRAINT `PK_HOTELS` PRIMARY KEY (
                                                             `hotel_id`
    );

ALTER TABLE `rooms` ADD CONSTRAINT `PK_ROOMS` PRIMARY KEY (
                                                           `room_id`
    );

