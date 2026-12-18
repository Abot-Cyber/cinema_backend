-- Cinema backend: run this once in MySQL Workbench before starting the app.
CREATE DATABASE IF NOT EXISTS cinemaproject;
USE cinemaproject;

CREATE TABLE IF NOT EXISTS menu_items (
                                          id        BIGINT         NOT NULL AUTO_INCREMENT,
                                          code      VARCHAR(255)   NOT NULL,
    name      VARCHAR(255)   NOT NULL,
    price     DECIMAL(10,2)  NOT NULL,
    type      VARCHAR(255)   NOT NULL,
    audience  VARCHAR(255)   NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_menu_items_code (code)
    ) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS orders (
                                      id               BIGINT         NOT NULL AUTO_INCREMENT,
                                      customer_name    VARCHAR(255),
    age              INT            NOT NULL,
    attendance_type  VARCHAR(255),
    subtotal         DECIMAL(38,2),
    couple_discount  DECIMAL(38,2),
    bulk_discount    DECIMAL(38,2),
    total            DECIMAL(38,2),
    created_at       DATETIME(6),
    PRIMARY KEY (id)
    ) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS order_items (
                                           id            BIGINT         NOT NULL AUTO_INCREMENT,
                                           order_id      BIGINT         NOT NULL,
                                           menu_item_id  BIGINT         NOT NULL,
                                           quantity      INT            NOT NULL,
                                           unit_price    DECIMAL(38,2),
    PRIMARY KEY (id),
    CONSTRAINT fk_order_items_order     FOREIGN KEY (order_id)     REFERENCES orders (id),
    CONSTRAINT fk_order_items_menu_item FOREIGN KEY (menu_item_id) REFERENCES menu_items (id)
    ) ENGINE=InnoDB;

