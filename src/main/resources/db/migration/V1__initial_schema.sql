CREATE TABLE "users" (
  "id" bigserial PRIMARY KEY,
  "email" varchar(255) UNIQUE NOT NULL,
  "first_name" varchar(100) NOT NULL,
  "last_name" varchar(100) NOT NULL,
  "is_active" boolean NOT NULL DEFAULT true,
  "role" varchar(100) NOT NULL,
  "created_at" timestamp NOT NULL
);

CREATE TABLE "assets" (
  "id" bigserial PRIMARY KEY,
  "name" varchar(255) NOT NULL,
  "serial_number" varchar(255) UNIQUE NOT NULL,
  "status" varchar(50) NOT NULL DEFAULT 'AVAILABLE',
  "created_at" timestamp NOT NULL,
  "purchase_price" decimal(19,2) NOT NULL,
  "purchase_date" date NOT NULL
);

CREATE TABLE "assignments" (
  "id" bigserial PRIMARY KEY,
  "user_id" bigint NOT NULL,
  "asset_id" bigint NOT NULL,
  "assigned_at" timestamp NOT NULL,
  "return_date" timestamp,
  "created_at" timestamp NOT NULL,
  "notes" text
);

ALTER TABLE "assignments" ADD FOREIGN KEY ("user_id") REFERENCES "users" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "assignments" ADD FOREIGN KEY ("asset_id") REFERENCES "assets" ("id") DEFERRABLE INITIALLY IMMEDIATE;
