
CREATE TABLE brands (
    id  UUID    NOT NULL    DEFAULT uuidv7(),
    name    VARCHAR(100)    NOT NULL,
    created_at  TIMESTAMP WITH TIME ZONE    NOT NULL    DEFAULT CURRENT_TIMESTAMP,
    created_by  VARCHAR(100)    NOT NULL,

    CONSTRAINT pk_brands PRIMARY KEY (id),
    CONSTRAINT unique_brands_name UNIQUE (name)
);

CREATE INDEX idx_brands_name ON brands (name);



CREATE TABLE devices (
    id  UUID    NOT NULL    DEFAULT uuidv7(),
    brand_id    UUID    NOT NULL,
    name    VARCHAR(100)    NOT NULL,
    state   VARCHAR(30) NOT NULL,
    created_at  TIMESTAMP WITH TIME ZONE    NOT NULL    DEFAULT CURRENT_TIMESTAMP,
    created_by  VARCHAR(100)    NOT NULL,
    updated_at  TIMESTAMP WITH TIME ZONE    DEFAULT NULL,
    updated_by  VARCHAR(100)    DEFAULT NULL,

    CONSTRAINT pk_devices PRIMARY KEY (id),
    CONSTRAINT fk_devices_brand FOREIGN KEY (brand_id) REFERENCES brands (id) ON DELETE RESTRICT
);

CREATE INDEX idx_devices_brand ON devices (brand_id);
CREATE INDEX idx_devices_name ON devices (name);
