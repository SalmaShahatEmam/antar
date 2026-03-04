-- DROP SCHEMA public;



CREATE SEQUENCE IF NOT EXISTS public.account_account_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.address_details_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.address_details_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.audit_log_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.audit_log_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.backorder_item_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.backorder_item_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.batch_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.batch_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.billing_address_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.billing_address_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.bulk_product_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.bulk_product_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.business_licence_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.business_licence_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.cart_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.cart_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.cart_item_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.cart_item_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.category_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.category_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.comment_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.comment_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.contact_us_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.contact_us_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.dea_certificate_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.dea_certificate_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.dosage_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.dosage_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.inventory_transaction_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.inventory_transaction_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.invoice_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.invoice_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.manufacturer_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.manufacturer_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.notification_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.notification_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.offers_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.offers_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.pallets_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.pallets_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.payment_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.payment_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.photo_file_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.photo_file_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.preffered_supplier_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.preffered_supplier_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.product_batch_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.product_batch_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.product_lifecycle_event_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.product_lifecycle_event_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.product_photo_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.product_photo_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.product_traceability_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.product_traceability_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.products_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.products_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.resale_certificate_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.resale_certificate_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.reserve_product_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.reserve_product_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.reset_password_model_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.reset_password_model_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.role_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.role_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.sale_order_item_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.sale_order_item_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.sales_order_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.sales_order_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.shipment_antar_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.shipment_antar_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.shipment_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.shipment_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.shipping_address_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.shipping_address_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.state_pharmacy_licence_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.state_pharmacy_licence_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.sub_categories_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.sub_categories_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.terms_term_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.terms_term_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.tier_tier_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.tier_tier_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.transaction_statement_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.transaction_statement_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.users_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.users_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.wallet_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.wallet_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;
-- DROP SEQUENCE IF NOT EXISTS public.warehouse_id_seq;

CREATE SEQUENCE IF NOT EXISTS public.warehouse_id_seq
    INCREMENT BY 1
    MINVALUE 1
    MAXVALUE 9223372036854775807
    START 1
	CACHE 1
	NO CYCLE;-- public.audit_log definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.audit_log;

CREATE TABLE IF NOT EXISTS public.audit_log (
                                  action_date timestamp(6) NULL,
                                  id bigserial NOT NULL,
                                  request_details varchar(2000) NULL,
                                  username varchar(2000) NULL,
                                  action_type varchar(255) NULL,
                                  correlation_id varchar(255) NULL,
                                  device_info varchar(255) NULL,
                                  entity_id varchar(255) NULL,
                                  entity_type varchar(255) NULL,
                                  ip_address varchar(255) NULL,
                                  reason varchar(255) NULL,
                                  status varchar(255) NULL,
                                  CONSTRAINT audit_log_pkey PRIMARY KEY (id)
);


-- public.category definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.category;

CREATE TABLE IF NOT EXISTS public.category (
                                 id bigserial NOT NULL,
                                 category_name varchar(255) NULL,
                                 CONSTRAINT category_pkey PRIMARY KEY (id)
);


-- public."comment" definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public."comment";

CREATE TABLE IF NOT EXISTS public."comment" (
                                  rate float8 NOT NULL,
                                  created_at timestamp(6) NOT NULL,
                                  id bigserial NOT NULL,
                                  updated_at timestamp(6) NULL,
                                  "comment" varchar(255) NULL,
                                  created_by varchar(255) NULL,
                                  email varchar(255) NULL,
                                  updated_by varchar(255) NULL,
                                  CONSTRAINT comment_pkey PRIMARY KEY (id)
);


-- public.contact_us definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.contact_us;

CREATE TABLE IF NOT EXISTS public.contact_us (
                                   created_at timestamp(6) NOT NULL,
                                   id bigserial NOT NULL,
                                   updated_at timestamp(6) NULL,
                                   company varchar(255) NULL,
                                   created_by varchar(255) NULL,
                                   email varchar(255) NULL,
                                   first_name varchar(255) NULL,
                                   last_name varchar(255) NULL,
                                   message varchar(255) NULL,
                                   phone varchar(255) NULL,
                                   updated_by varchar(255) NULL,
                                   CONSTRAINT contact_us_pkey PRIMARY KEY (id)
);


-- public.databasechangelog definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.databasechangelog;
DROP TABLE IF EXISTS public.databasechangelog;

CREATE TABLE IF NOT EXISTS public.databasechangelog (
                                          id varchar(255) NOT NULL,
                                          author varchar(255) NOT NULL,
                                          filename varchar(255) NOT NULL,
                                          dateexecuted timestamp NOT NULL,
                                          orderexecuted int4 NOT NULL,
                                          exectype varchar(10) NOT NULL,
                                          md5sum varchar(35) NULL,
                                          description varchar(255) NULL,
                                          "comments" varchar(255) NULL,
                                          tag varchar(255) NULL,
                                          liquibase varchar(20) NULL,
                                          contexts varchar(255) NULL,
                                          labels varchar(255) NULL,
                                          deployment_id varchar(10) NULL
);


-- public.databasechangeloglock definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.databasechangeloglock;

CREATE TABLE IF NOT EXISTS public.databasechangeloglock (
                                              id int4 NOT NULL,
                                              "locked" bool NOT NULL,
                                              lockgranted timestamp NULL,
                                              lockedby varchar(255) NULL,
                                              CONSTRAINT databasechangeloglock_pkey PRIMARY KEY (id)
);


-- public.dosage definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.dosage;

CREATE TABLE IF NOT EXISTS public.dosage (
                               created_at timestamp(6) NOT NULL,
                               id bigserial NOT NULL,
                               updated_at timestamp(6) NULL,
                               created_by varchar(255) NULL,
                               dosage_name varchar(255) NULL,
                               updated_by varchar(255) NULL,
                               CONSTRAINT dosage_pkey PRIMARY KEY (id)
);


-- public.manufacturer definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.manufacturer;

CREATE TABLE IF NOT EXISTS public.manufacturer (
                                     created_at timestamp(6) NOT NULL,
                                     id bigserial NOT NULL,
                                     updated_at timestamp(6) NULL,
                                     created_by varchar(255) NULL,
                                     duns_number varchar(255) NULL,
                                     "name" varchar(255) NULL,
                                     updated_by varchar(255) NULL,
                                     CONSTRAINT manufacturer_pkey PRIMARY KEY (id)
);


-- public.pallets definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.pallets;

CREATE TABLE IF NOT EXISTS public.pallets (
                                weight_kg float8 NULL,
                                created_at timestamp(6) NOT NULL,
                                id bigserial NOT NULL,
                                updated_at timestamp(6) NULL,
                                created_by varchar(255) NULL,
                                sscc varchar(255) NOT NULL,
                                updated_by varchar(255) NULL,
                                CONSTRAINT pallets_pkey PRIMARY KEY (id),
                                CONSTRAINT pallets_sscc_key UNIQUE (sscc)
);


-- public.photo_file definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.photo_file;

CREATE TABLE IF NOT EXISTS public.photo_file (
                                   created_at timestamp(6) NOT NULL,
                                   file_size int8 NULL,
                                   id bigserial NOT NULL,
                                   updated_at timestamp(6) NULL,
                                   created_by varchar(255) NULL,
                                   file_name varchar(255) NULL,
                                   file_type varchar(255) NULL,
                                   photo_path varchar(255) NULL,
                                   updated_by varchar(255) NULL,
                                   CONSTRAINT photo_file_pkey PRIMARY KEY (id)
);


-- public.product_warehouse definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.product_warehouse;

CREATE TABLE IF NOT EXISTS public.product_warehouse (
                                          product_id int8 NOT NULL,
                                          warehouse_id int8 NOT NULL
);


-- public.shipment_antar definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.shipment_antar;

CREATE TABLE IF NOT EXISTS public.shipment_antar (
                                       balance numeric(38, 2) NULL,
                                       id bigserial NOT NULL,
                                       last_cost numeric(38, 2) NULL,
                                       CONSTRAINT shipment_antar_pkey PRIMARY KEY (id)
);


-- public.tier definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.tier;

CREATE TABLE IF NOT EXISTS public.tier (
                             percentage_tier float8 NOT NULL,
                             created_at timestamp(6) NOT NULL,
                             tier_id bigserial NOT NULL,
                             updated_at timestamp(6) NULL,
                             created_by varchar(255) NULL,
                             tier_type varchar(255) NULL,
                             updated_by varchar(255) NULL,
                             CONSTRAINT tier_pkey PRIMARY KEY (tier_id)
);


-- public.users definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.users;

CREATE TABLE IF NOT EXISTS public.users (
                              created_at timestamp(6) NOT NULL,
                              id bigserial NOT NULL,
                              updated_at timestamp(6) NULL,
                              created_by varchar(255) NULL,
                              current_token varchar(255) NULL,
                              email varchar(255) NULL,
                              "password" varchar(255) NULL,
                              updated_by varchar(255) NULL,
                              CONSTRAINT users_pkey PRIMARY KEY (id)
);


-- public.warehouse definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.warehouse;

CREATE TABLE IF NOT EXISTS public.warehouse (
                                  created_at timestamp(6) NOT NULL,
                                  id bigserial NOT NULL,
                                  updated_at timestamp(6) NULL,
                                  "name" varchar(1000) NULL,
                                  created_by varchar(255) NULL,
                                  duns_number varchar(255) NULL,
                                  "location" varchar(255) NULL,
                                  updated_by varchar(255) NULL,
                                  CONSTRAINT warehouse_pkey PRIMARY KEY (id)
);


-- public.account definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.account;

CREATE TABLE IF NOT EXISTS public.account (
                                business_licence_expiration_date date NULL,
                                is_account_status bool NULL,
                                registration_date date NOT NULL,
                                account_id bigserial NOT NULL,
                                created_at timestamp(6) NOT NULL,
                                tier_id int8 NULL,
                                updated_at timestamp(6) NULL,
                                user_id int8 NULL,
                                account_type varchar(255) NOT NULL,
                                business_info varchar(255) NULL,
                                business_licence_number varchar(255) NULL,
                                business_name varchar(255) NULL,
                                created_by varchar(255) NULL,
                                dea_number varchar(255) NULL,
                                duns_number varchar(255) NULL,
                                fax_number varchar(255) NULL,
                                federal_taxid varchar(255) NULL,
                                phone_number varchar(255) NULL,
                                primary_contact_name varchar(255) NULL,
                                state_licence_jurisdiction varchar(255) NULL,
                                state_pharmacy_license_number varchar(255) NULL,
                                updated_by varchar(255) NULL,
                                CONSTRAINT account_pkey PRIMARY KEY (account_id),
                                CONSTRAINT account_user_id_key UNIQUE (user_id),
                                CONSTRAINT fkra7xoi9wtlcq07tmoxxe5jrh4 FOREIGN KEY (user_id) REFERENCES public.users(id),
                                CONSTRAINT fkrmh3vvmt31vm8fv98e5uhqlsf FOREIGN KEY (tier_id) REFERENCES public.tier(tier_id)
);


-- public.address_details definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.address_details;

CREATE TABLE IF NOT EXISTS public.address_details (
                                        account_id int8 NULL,
                                        created_at timestamp(6) NOT NULL,
                                        id bigserial NOT NULL,
                                        updated_at timestamp(6) NULL,
                                        address_line1 varchar(255) NULL,
                                        address_line2 varchar(255) NULL,
                                        city varchar(255) NULL,
                                        created_by varchar(255) NULL,
                                        "name" varchar(255) NULL,
                                        state varchar(255) NULL,
                                        updated_by varchar(255) NULL,
                                        zip_code varchar(255) NULL,
                                        CONSTRAINT address_details_pkey PRIMARY KEY (id),
                                        CONSTRAINT fk23739o857ipiwpv25jnaq5k4c FOREIGN KEY (account_id) REFERENCES public.account(account_id)
);


-- public.billing_address definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.billing_address;

CREATE TABLE IF NOT EXISTS public.billing_address (
                                        account_id int8 NULL,
                                        created_at timestamp(6) NOT NULL,
                                        id bigserial NOT NULL,
                                        updated_at timestamp(6) NULL,
                                        address_line1 varchar(255) NULL,
                                        address_line2 varchar(255) NULL,
                                        city varchar(255) NULL,
                                        created_by varchar(255) NULL,
                                        "name" varchar(255) NULL,
                                        state varchar(255) NULL,
                                        updated_by varchar(255) NULL,
                                        zip_code varchar(255) NULL,
                                        CONSTRAINT billing_address_account_id_key UNIQUE (account_id),
                                        CONSTRAINT billing_address_pkey PRIMARY KEY (id),
                                        CONSTRAINT fk5j0mtkaon93icuwlqbvlcsk8e FOREIGN KEY (account_id) REFERENCES public.account(account_id)
);


-- public.bulk_product definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.bulk_product;

CREATE TABLE IF NOT EXISTS public.bulk_product (
                                     proposed_unit_price float8 NULL,
                                     account_id int8 NULL,
                                     id bigserial NOT NULL,
                                     required_by timestamp(6) NULL,
                                     responded_at timestamp(6) NULL,
                                     notes varchar(2000) NULL,
                                     seller_note varchar(2000) NULL,
                                     frequency varchar(255) NULL,
                                     item_name varchar(255) NULL,
                                     ndc_number varchar(255) NULL,
                                     quantity varchar(255) NULL,
                                     status varchar(255) NULL,
                                     strength varchar(255) NULL,
                                     CONSTRAINT bulk_product_pkey PRIMARY KEY (id),
                                     CONSTRAINT bulk_product_status_check CHECK (((status)::text = ANY ((ARRAY['Pending'::character varying, 'Success'::character varying, 'failed'::character varying])::text[]))),
	CONSTRAINT fkoyiq8iy3qlv4v2vnov3wfi8mb FOREIGN KEY (account_id) REFERENCES public.account(account_id)
);


-- public.business_licence definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.business_licence;

CREATE TABLE IF NOT EXISTS public.business_licence (
                                         account_id int8 NULL,
                                         id bigserial NOT NULL,
                                         photo_file_id int8 NULL,
                                         CONSTRAINT business_licence_account_id_key UNIQUE (account_id),
                                         CONSTRAINT business_licence_photo_file_id_key UNIQUE (photo_file_id),
                                         CONSTRAINT business_licence_pkey PRIMARY KEY (id),
                                         CONSTRAINT fk9dn8878whdaw82qkdf7n94k3c FOREIGN KEY (account_id) REFERENCES public.account(account_id),
                                         CONSTRAINT fkfvaibkxtwbar4oo5erq1sjjrn FOREIGN KEY (photo_file_id) REFERENCES public.photo_file(id)
);


-- public.cart definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.cart;

CREATE TABLE IF NOT EXISTS public.cart (
                             created_at timestamp(6) NOT NULL,
                             id bigserial NOT NULL,
                             updated_at timestamp(6) NULL,
                             user_id int8 NOT NULL,
                             created_by varchar(255) NULL,
                             updated_by varchar(255) NULL,
                             CONSTRAINT cart_pkey PRIMARY KEY (id),
                             CONSTRAINT cart_user_id_key UNIQUE (user_id),
                             CONSTRAINT fkg5uhi8vpsuy0lgloxk2h4w5o6 FOREIGN KEY (user_id) REFERENCES public.users(id)
);


-- public.dea_certificate definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.dea_certificate;

CREATE TABLE IF NOT EXISTS public.dea_certificate (
                                        account_id int8 NULL,
                                        id bigserial NOT NULL,
                                        photo_file_id int8 NULL,
                                        CONSTRAINT dea_certificate_account_id_key UNIQUE (account_id),
                                        CONSTRAINT dea_certificate_photo_file_id_key UNIQUE (photo_file_id),
                                        CONSTRAINT dea_certificate_pkey PRIMARY KEY (id),
                                        CONSTRAINT fka3okmk6l9gahp42ue77gccu0o FOREIGN KEY (photo_file_id) REFERENCES public.photo_file(id),
                                        CONSTRAINT fkjhwwcu6a2fnhd0g6y81urjr54 FOREIGN KEY (account_id) REFERENCES public.account(account_id)
);


-- public.notification definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.notification;

CREATE TABLE IF NOT EXISTS public.notification (
                                     is_read bool NOT NULL,
                                     id bigserial NOT NULL,
                                     user_id int8 NULL,
                                     message varchar(255) NULL,
                                     title varchar(255) NULL,
                                     CONSTRAINT notification_pkey PRIMARY KEY (id),
                                     CONSTRAINT fknk4ftb5am9ubmkv1661h15ds9 FOREIGN KEY (user_id) REFERENCES public.users(id)
);


-- public.preffered_supplier definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.preffered_supplier;

CREATE TABLE IF NOT EXISTS public.preffered_supplier (
                                           account_id int8 NULL,
                                           created_at timestamp(6) NOT NULL,
                                           id bigserial NOT NULL,
                                           updated_at timestamp(6) NULL,
                                           created_by varchar(255) NULL,
                                           duns_number varchar(255) NULL,
                                           email varchar(255) NULL,
                                           updated_by varchar(255) NULL,
                                           CONSTRAINT preffered_supplier_account_id_key UNIQUE (account_id),
                                           CONSTRAINT preffered_supplier_pkey PRIMARY KEY (id),
                                           CONSTRAINT fk6enbl7mymvnnq5rjdt7xrxuk2 FOREIGN KEY (account_id) REFERENCES public.account(account_id)
);


-- public.preffered_supplier_warehouses definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.preffered_supplier_warehouses;

CREATE TABLE IF NOT EXISTS public.preffered_supplier_warehouses (
                                                      preffered_supplier_id int8 NOT NULL,
                                                      warehouses_id int8 NOT NULL,
                                                      CONSTRAINT preffered_supplier_warehouses_warehouses_id_key UNIQUE (warehouses_id),
                                                      CONSTRAINT fk7tspvog1dsri5havw3tw6xec8 FOREIGN KEY (preffered_supplier_id) REFERENCES public.preffered_supplier(id),
                                                      CONSTRAINT fkr0c6vxt100c9yy6e893ejoijr FOREIGN KEY (warehouses_id) REFERENCES public.warehouse(id)
);


-- public.prefferedsupplier_id definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.prefferedsupplier_id;

CREATE TABLE IF NOT EXISTS public.prefferedsupplier_id (
                                             id int8 NOT NULL,
                                             preffered_suppliers_id int8 NULL,
                                             CONSTRAINT prefferedsupplier_id_pkey PRIMARY KEY (id),
                                             CONSTRAINT fk5u7f91qaxq4o3xp2wwj49v813 FOREIGN KEY (preffered_suppliers_id) REFERENCES public.preffered_supplier(id),
                                             CONSTRAINT fksrrn80a5h0bkk8dkx22ih89ao FOREIGN KEY (id) REFERENCES public.warehouse(id)
);


-- public.resale_certificate definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.resale_certificate;

CREATE TABLE IF NOT EXISTS public.resale_certificate (
                                           account_id int8 NULL,
                                           id bigserial NOT NULL,
                                           photo_file_id int8 NULL,
                                           CONSTRAINT resale_certificate_account_id_key UNIQUE (account_id),
                                           CONSTRAINT resale_certificate_photo_file_id_key UNIQUE (photo_file_id),
                                           CONSTRAINT resale_certificate_pkey PRIMARY KEY (id),
                                           CONSTRAINT fkeq1tw9wkvgiiec6544skcfu9j FOREIGN KEY (account_id) REFERENCES public.account(account_id),
                                           CONSTRAINT fkwe0v8b66b2cg0597qbv69hgx FOREIGN KEY (photo_file_id) REFERENCES public.photo_file(id)
);


-- public.reset_password_model definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.reset_password_model;

CREATE TABLE IF NOT EXISTS public.reset_password_model (
                                             id bigserial NOT NULL,
                                             local_date_time timestamp(6) NULL,
                                             user_id int8 NULL,
                                             token_random varchar(255) NULL,
                                             CONSTRAINT reset_password_model_pkey PRIMARY KEY (id),
                                             CONSTRAINT fk7ua9287vfule7muj1drkhb1ec FOREIGN KEY (user_id) REFERENCES public.users(id)
);


-- public."role" definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public."role";

CREATE TABLE IF NOT EXISTS public."role" (
                               created_at timestamp(6) NOT NULL,
                               id bigserial NOT NULL,
                               updated_at timestamp(6) NULL,
                               user_id int8 NULL,
                               created_by varchar(255) NULL,
                               "role" varchar(255) NULL,
                               updated_by varchar(255) NULL,
                               CONSTRAINT role_pkey PRIMARY KEY (id),
                               CONSTRAINT fkgg3583634e0ydkacyk8wbbm19 FOREIGN KEY (user_id) REFERENCES public.users(id)
);


-- public.sales_order definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.sales_order;

CREATE TABLE IF NOT EXISTS public.sales_order (
                                    discount_amount numeric(38, 2) NULL,
                                    final_amount numeric(38, 2) NULL,
                                    is_paid bool NULL,
                                    paid_amount numeric(38, 2) NULL,
                                    remaining_amount numeric(38, 2) NULL,
                                    shipment_amount numeric(38, 2) NULL,
                                    total_amount numeric(38, 2) NULL,
                                    account_id int8 NULL,
                                    created_at timestamp(6) NOT NULL,
                                    id bigserial NOT NULL,
                                    order_date timestamp(6) NULL,
                                    shipping_id int8 NULL,
                                    updated_at timestamp(6) NULL,
                                    approval_status varchar(255) NOT NULL,
                                    created_by varchar(255) NULL,
                                    customer_notes varchar(255) NULL,
                                    order_signature varchar(255) NULL,
                                    order_status varchar(255) NULL,
                                    payment_method varchar(255) NULL,
                                    shipping_address_line1 varchar(255) NULL,
                                    shipping_address_line2 varchar(255) NULL,
                                    shipping_city varchar(255) NULL,
                                    shipping_country varchar(255) NULL,
                                    shipping_phone_number varchar(255) NULL,
                                    shipping_recipient_name varchar(255) NULL,
                                    shipping_state varchar(255) NULL,
                                    shipping_zip_code varchar(255) NULL,
                                    updated_by varchar(255) NULL,
                                    CONSTRAINT sales_order_approval_status_check CHECK (((approval_status)::text = ANY ((ARRAY['PENDING'::character varying, 'APPROVED'::character varying, 'REJECTED'::character varying])::text[]))),
	CONSTRAINT sales_order_order_status_check CHECK (((order_status)::text = ANY ((ARRAY['PENDING'::character varying, 'PENDING_BACKORDER'::character varying, 'PROCESSING'::character varying, 'SHIPPED'::character varying, 'PARTIAL_SHIPPED'::character varying, 'DELIVERED'::character varying, 'PARTIAL_DELIVERED'::character varying, 'CANCELLED'::character varying, 'REFUNDED'::character varying, 'FAILED'::character varying])::text[]))),
	CONSTRAINT sales_order_payment_method_check CHECK (((payment_method)::text = ANY ((ARRAY['CREDIT_CARD'::character varying, 'WALLET'::character varying, 'TERMS'::character varying])::text[]))),
	CONSTRAINT sales_order_pkey PRIMARY KEY (id),
	CONSTRAINT fkt791s3n90vq5yxs2gogmsg1e FOREIGN KEY (account_id) REFERENCES public.account(account_id)
);


-- public.shipment definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.shipment;

CREATE TABLE IF NOT EXISTS public.shipment (
                                 created_at timestamp(6) NOT NULL,
                                 id bigserial NOT NULL,
                                 order_id int8 NULL,
                                 shipment_date timestamp(6) NULL,
                                 updated_at timestamp(6) NULL,
                                 warehouse_id int8 NULL,
                                 carrier varchar(255) NULL,
                                 created_by varchar(255) NULL,
                                 status varchar(255) NULL,
                                 tracking_number varchar(255) NULL,
                                 updated_by varchar(255) NULL,
                                 CONSTRAINT shipment_pkey PRIMARY KEY (id),
                                 CONSTRAINT shipment_status_check CHECK (((status)::text = ANY ((ARRAY['PENDING'::character varying, 'PAID'::character varying, 'FAILED'::character varying, 'REFUNDED'::character varying, 'AUTHORIZED'::character varying])::text[]))),
	CONSTRAINT fka8tfn1m2knl64h9oq0xbdt4py FOREIGN KEY (order_id) REFERENCES public.sales_order(id),
	CONSTRAINT fko086vq2dhtvxyq3udcblrr2pp FOREIGN KEY (warehouse_id) REFERENCES public.warehouse(id)
);


-- public.shipping_address definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.shipping_address;

CREATE TABLE IF NOT EXISTS public.shipping_address (
                                         account_id int8 NULL,
                                         created_at timestamp(6) NOT NULL,
                                         id bigserial NOT NULL,
                                         updated_at timestamp(6) NULL,
                                         address_line1 varchar(255) NULL,
                                         address_line2 varchar(255) NULL,
                                         city varchar(255) NULL,
                                         created_by varchar(255) NULL,
                                         "name" varchar(255) NULL,
                                         state varchar(255) NULL,
                                         updated_by varchar(255) NULL,
                                         zip_code varchar(255) NULL,
                                         CONSTRAINT shipping_address_account_id_key UNIQUE (account_id),
                                         CONSTRAINT shipping_address_pkey PRIMARY KEY (id),
                                         CONSTRAINT fk4c1eq910pt015rxml1aaxj3m9 FOREIGN KEY (account_id) REFERENCES public.account(account_id)
);


-- public.state_pharmacy_licence definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.state_pharmacy_licence;

CREATE TABLE IF NOT EXISTS public.state_pharmacy_licence (
                                               account_id int8 NULL,
                                               id bigserial NOT NULL,
                                               photo_file_id int8 NULL,
                                               CONSTRAINT state_pharmacy_licence_account_id_key UNIQUE (account_id),
                                               CONSTRAINT state_pharmacy_licence_photo_file_id_key UNIQUE (photo_file_id),
                                               CONSTRAINT state_pharmacy_licence_pkey PRIMARY KEY (id),
                                               CONSTRAINT fk83sbgebkg78qv2pav5qjedh09 FOREIGN KEY (account_id) REFERENCES public.account(account_id),
                                               CONSTRAINT fk9a4jixrnxmoctf031uj1bpb7f FOREIGN KEY (photo_file_id) REFERENCES public.photo_file(id)
);


-- public.sub_categories definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.sub_categories;

CREATE TABLE IF NOT EXISTS public.sub_categories (
                                       category_id int8 NULL,
                                       created_at timestamp(6) NOT NULL,
                                       id bigserial NOT NULL,
                                       updated_at timestamp(6) NULL,
                                       category_name varchar(255) NULL,
                                       created_by varchar(255) NULL,
                                       updated_by varchar(255) NULL,
                                       CONSTRAINT sub_categories_pkey PRIMARY KEY (id),
                                       CONSTRAINT fkgnmq16mx8br8blna7yuwhcw9m FOREIGN KEY (category_id) REFERENCES public.category(id)
);


-- public.terms definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.terms;

CREATE TABLE IF NOT EXISTS public.terms (
                              is_cach bool NOT NULL,
                              is_term30 bool NOT NULL,
                              is_term60 bool NOT NULL,
                              account_id int8 NULL,
                              created_at timestamp(6) NOT NULL,
                              term_id bigserial NOT NULL,
                              updated_at timestamp(6) NULL,
                              created_by varchar(255) NULL,
                              updated_by varchar(255) NULL,
                              CONSTRAINT terms_account_id_key UNIQUE (account_id),
                              CONSTRAINT terms_pkey PRIMARY KEY (term_id),
                              CONSTRAINT fk2s3o1x52clqedtgonl9rek6a0 FOREIGN KEY (account_id) REFERENCES public.account(account_id)
);


-- public.wallet definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.wallet;

CREATE TABLE IF NOT EXISTS public.wallet (
                               id bigserial NOT NULL,
                               created_at timestamp(6) NOT NULL,
                               created_by varchar(255) NULL,
                               updated_at timestamp(6) NULL,
                               updated_by varchar(255) NULL,
                               balance numeric(38, 2) NULL,
                               account_id int8 NULL,
                               CONSTRAINT uk_q29lp8vy75l04mpr87j5j62mf UNIQUE (account_id),
                               CONSTRAINT wallet_pkey PRIMARY KEY (id),
                               CONSTRAINT fk4q1fs3jihuicq5afy27cy2gk9 FOREIGN KEY (account_id) REFERENCES public.account(account_id)
);


-- public.batch definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.batch;

CREATE TABLE IF NOT EXISTS public.batch (
                              expiry_date date NULL,
                              created_at timestamp(6) NOT NULL,
                              id bigserial NOT NULL,
                              preferred_supplier_id int8 NULL,
                              updated_at timestamp(6) NULL,
                              warehouse_id int8 NULL,
                              created_by varchar(255) NULL,
                              lot_number varchar(255) NULL,
                              packaging_info varchar(255) NULL,
                              po_number varchar(255) NULL,
                              updated_by varchar(255) NULL,
                              CONSTRAINT batch_pkey PRIMARY KEY (id),
                              CONSTRAINT fkb2rhjlw7tdsylgavbty7qasde FOREIGN KEY (warehouse_id) REFERENCES public.warehouse(id),
                              CONSTRAINT fkrht65cc1nyegfbjppfylxghsn FOREIGN KEY (preferred_supplier_id) REFERENCES public.preffered_supplier(id)
);


-- public.invoice definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.invoice;

CREATE TABLE IF NOT EXISTS public.invoice (
                                due_amount numeric(38, 2) NULL,
                                invoice_status int2 NULL,
                                is_paid bool NULL,
                                paid_amount numeric(38, 2) NULL,
                                remaining_amount numeric(38, 2) NULL,
                                total_amount numeric(38, 2) NULL,
                                created_at timestamp(6) NOT NULL,
                                id bigserial NOT NULL,
                                issue_date timestamp(6) NULL,
                                order_id int8 NULL,
                                updated_at timestamp(6) NULL,
                                created_by varchar(255) NULL,
                                invoice_number varchar(255) NULL,
                                pdf_file_path varchar(255) NULL,
                                updated_by varchar(255) NULL,
                                CONSTRAINT invoice_invoice_status_check CHECK (((invoice_status >= 0) AND (invoice_status <= 2))),
                                CONSTRAINT invoice_pkey PRIMARY KEY (id),
                                CONSTRAINT fkardym5p07xyq8nty4me19u7cw FOREIGN KEY (order_id) REFERENCES public.sales_order(id)
);


-- public.payment definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.payment;

CREATE TABLE IF NOT EXISTS public.payment (
                                amount numeric(38, 2) NULL,
                                created_at timestamp(6) NOT NULL,
                                id bigserial NOT NULL,
                                order_id int8 NULL,
                                payment_date timestamp(6) NULL,
                                updated_at timestamp(6) NULL,
                                created_by varchar(255) NULL,
                                payment_status varchar(255) NULL,
                                payment_type varchar(255) NULL,
                                transaction_id varchar(255) NULL,
                                updated_by varchar(255) NULL,
                                CONSTRAINT payment_order_id_key UNIQUE (order_id),
                                CONSTRAINT payment_payment_status_check CHECK (((payment_status)::text = ANY ((ARRAY['PENDING'::character varying, 'PAID'::character varying, 'FAILED'::character varying, 'REFUNDED'::character varying, 'AUTHORIZED'::character varying])::text[]))),
	CONSTRAINT payment_pkey PRIMARY KEY (id),
	CONSTRAINT fkkd9nkqsnxmdg9jinq89moecob FOREIGN KEY (order_id) REFERENCES public.sales_order(id)
);


-- public.products definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.products;

CREATE TABLE IF NOT EXISTS public.products (
                                 actual_price numeric(38, 2) NULL,
                                 in_stock_only bool NULL,
                                 initial_quantity int4 NULL,
                                 otc_prescription bool NULL,
                                 price_offer numeric(38, 2) NULL,
                                 reorder_level int4 NULL,
                                 unit_price numeric(38, 2) NULL,
                                 category_id int8 NULL,
                                 created_at timestamp(6) NOT NULL,
                                 dosage_id int8 NULL,
                                 id bigserial NOT NULL,
                                 photo_file_id int8 NULL,
                                 sub_categories_id int8 NULL,
                                 updated_at timestamp(6) NULL,
                                 additional_info varchar(255) NULL,
                                 barcode varchar(255) NULL,
                                 brand_generic varchar(255) NULL,
                                 brand_name varchar(255) NULL,
                                 company_prefix varchar(255) NULL,
                                 created_by varchar(255) NULL,
                                 gtin varchar(255) NULL,
                                 item_name varchar(255) NULL,
                                 item_reference varchar(255) NULL,
                                 location_in_warehouse varchar(255) NULL,
                                 ndc_code varchar(255) NULL,
                                 pack_size varchar(255) NULL,
                                 packaging_uom varchar(255) NULL,
                                 storage_condition varchar(255) NULL,
                                 strength varchar(255) NULL,
                                 updated_by varchar(255) NULL,
                                 wholesale_uom varchar(255) NULL,
                                 CONSTRAINT products_photo_file_id_key UNIQUE (photo_file_id),
                                 CONSTRAINT products_pkey PRIMARY KEY (id),
                                 CONSTRAINT fk1cf90etcu98x1e6n9aks3tel3 FOREIGN KEY (category_id) REFERENCES public.category(id),
                                 CONSTRAINT fkdsruqfkvfuhxce8va4a8we5gg FOREIGN KEY (dosage_id) REFERENCES public.dosage(id),
                                 CONSTRAINT fkklfbf25x7jf9pg19jhojq5pg2 FOREIGN KEY (sub_categories_id) REFERENCES public.sub_categories(id),
                                 CONSTRAINT fkrqpic6quap6nv2jqfisk2qfww FOREIGN KEY (photo_file_id) REFERENCES public.photo_file(id)
);


-- public.offers definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.offers;

CREATE TABLE IF NOT EXISTS public.offers (
                               created_at timestamp(6) NOT NULL,
                               id bigserial NOT NULL,
                               product_id int8 NULL,
                               updated_at timestamp(6) NULL,
                               created_by varchar(255) NULL,
                               static_offers varchar(255) NULL,
                               title varchar(255) NULL,
                               updated_by varchar(255) NULL,
                               CONSTRAINT offers_pkey PRIMARY KEY (id),
                               CONSTRAINT offers_static_offers_check CHECK (((static_offers)::text = ANY ((ARRAY['STATIC1'::character varying, 'STATIC2'::character varying, 'STATIC3'::character varying, 'STATIC4'::character varying, 'STATIC5'::character varying, 'STATIC6'::character varying, 'STATIC7'::character varying, 'STATIC8'::character varying, 'NO_STATIC'::character varying])::text[]))),
	CONSTRAINT fkjf1jh3h4v4m7diel8vvhmuqas FOREIGN KEY (product_id) REFERENCES public.products(id)
);


-- public.product_batch definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.product_batch;

CREATE TABLE IF NOT EXISTS public.product_batch (
                                      batch_size int4 NULL,
                                      expiry_date date NULL,
                                      is_verified bool NOT NULL,
                                      quantity int4 NULL,
                                      batch_id int8 NULL,
                                      created_at timestamp(6) NOT NULL,
                                      id bigserial NOT NULL,
                                      pallet_id int8 NULL,
                                      product_id int8 NULL,
                                      updated_at timestamp(6) NULL,
                                      created_by varchar(255) NULL,
                                      last_inventory_type varchar(255) NULL,
                                      lot_number varchar(255) NULL,
                                      package_barcode varchar(255) NULL,
                                      serial_number varchar(255) NULL,
                                      updated_by varchar(255) NULL,
                                      verifier_gln varchar(255) NULL,
                                      CONSTRAINT product_batch_pkey PRIMARY KEY (id),
                                      CONSTRAINT fk2tlnuudh8ij8llygbvde1n7bu FOREIGN KEY (pallet_id) REFERENCES public.pallets(id),
                                      CONSTRAINT fkdqfql10namy9jjh4acy756gke FOREIGN KEY (batch_id) REFERENCES public.batch(id),
                                      CONSTRAINT fkq42ys803hvk2k0adc9hmqmbth FOREIGN KEY (product_id) REFERENCES public.products(id)
);


-- public.product_lifecycle_event definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.product_lifecycle_event;

CREATE TABLE IF NOT EXISTS public.product_lifecycle_event (
                                                created_at timestamp(6) NOT NULL,
                                                event_timestamp timestamp(6) NULL,
                                                id bigserial NOT NULL,
                                                product_batch_id int8 NULL,
                                                product_id int8 NOT NULL,
                                                updated_at timestamp(6) NULL,
                                                created_by varchar(255) NULL,
                                                event_type varchar(255) NOT NULL,
                                                performed_by varchar(255) NULL,
                                                updated_by varchar(255) NULL,
                                                CONSTRAINT product_lifecycle_event_event_type_check CHECK (((event_type)::text = ANY ((ARRAY['RECEIVED_IN_WAREHOUSE'::character varying, 'MOVED_WITHIN_WAREHOUSE'::character varying, 'PICKED_FOR_ORDER'::character varying, 'PACKED_FOR_SHIPMENT'::character varying, 'SHIPPED_OUT'::character varying, 'SOLD_TO_CUSTOMER'::character varying, 'RETURNED_TO_WAREHOUSE'::character varying, 'DAMAGED'::character varying, 'LOST'::character varying, 'EXPIRED'::character varying, 'DECOMMISSIONED'::character varying, 'ADDED_TO_CART'::character varying, 'REMOVED_FROM_CART'::character varying, 'AVAILABLE'::character varying])::text[]))),
	CONSTRAINT product_lifecycle_event_pkey PRIMARY KEY (id),
	CONSTRAINT fk56lp8qxbi7uoh1v61r05wgqfs FOREIGN KEY (product_batch_id) REFERENCES public.product_batch(id),
	CONSTRAINT fkdksafwr85bsoefnirwvc8anyd FOREIGN KEY (product_id) REFERENCES public.products(id)
);


-- public.product_manufacturer definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.product_manufacturer;

CREATE TABLE IF NOT EXISTS public.product_manufacturer (
                                             product_id int8 NOT NULL,
                                             manufacturer_id int8 NOT NULL,
                                             CONSTRAINT fkf5pcnyr76e9n6k6k7dpvjokt4 FOREIGN KEY (manufacturer_id) REFERENCES public.manufacturer(id),
                                             CONSTRAINT fknorvsmgbolgshuvknn9rn9fl7 FOREIGN KEY (product_id) REFERENCES public.products(id)
);


-- public.product_photo definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.product_photo;

CREATE TABLE IF NOT EXISTS public.product_photo (
                                      id bigserial NOT NULL,
                                      photo_file_id int8 NULL,
                                      product_id int8 NULL,
                                      CONSTRAINT product_photo_pkey PRIMARY KEY (id),
                                      CONSTRAINT uk_e976kh9tqssv87jp1rgvmbddo UNIQUE (photo_file_id),
                                      CONSTRAINT uk_m9okrrphv7ouhwkau49gbkdld UNIQUE (product_id),
                                      CONSTRAINT fk83v101ue6ie81yx9bowlbh971 FOREIGN KEY (product_id) REFERENCES public.products(id),
                                      CONSTRAINT fk9emc0qv5p7ulwlf86gqklr137 FOREIGN KEY (photo_file_id) REFERENCES public.photo_file(id)
);


-- public.product_traceability definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.product_traceability;

CREATE TABLE IF NOT EXISTS public.product_traceability (
                                             quantity int4 NULL,
                                             verify bool NULL,
                                             created_at timestamp(6) NOT NULL,
                                             id bigserial NOT NULL,
                                             product_batch_id int8 NULL,
                                             updated_at timestamp(6) NULL,
                                             created_by varchar(255) NULL,
                                             from_duns varchar(255) NULL,
                                             ndc_code varchar(255) NULL,
                                             serial_number varchar(255) NULL,
                                             to_duns varchar(255) NULL,
                                             updated_by varchar(255) NULL,
                                             CONSTRAINT product_traceability_pkey PRIMARY KEY (id),
                                             CONSTRAINT fk6pnlcuigdbv75ttc8dy27qu06 FOREIGN KEY (product_batch_id) REFERENCES public.product_batch(id)
);


-- public.reserve_product definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.reserve_product;

CREATE TABLE IF NOT EXISTS public.reserve_product (
                                        quantity int4 NULL,
                                        created_at timestamp(6) NOT NULL,
                                        id bigserial NOT NULL,
                                        product_batch_id int8 NULL,
                                        updated_at timestamp(6) NULL,
                                        created_by varchar(255) NULL,
                                        status varchar(255) NULL,
                                        updated_by varchar(255) NULL,
                                        CONSTRAINT reserve_product_pkey PRIMARY KEY (id),
                                        CONSTRAINT reserve_product_status_check CHECK (((status)::text = ANY ((ARRAY['AVAILABLE'::character varying, 'RESERVED'::character varying, 'SOLD'::character varying])::text[]))),
	CONSTRAINT fkr2jbufemgncsm1y9a0iliw2fe FOREIGN KEY (product_batch_id) REFERENCES public.product_batch(id)
);


-- public.sale_order_item definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.sale_order_item;

CREATE TABLE IF NOT EXISTS public.sale_order_item (
                                        is_approved bool NOT NULL,
                                        order_quantity int4 NULL,
                                        quantity int4 NULL,
                                        total_price numeric(38, 2) NULL,
                                        unit_price numeric(38, 2) NULL,
                                        approved_by_id int8 NULL,
                                        created_at timestamp(6) NOT NULL,
                                        id bigserial NOT NULL,
                                        product_batch_id int8 NULL,
                                        product_id int8 NULL,
                                        sales_order_id int8 NULL,
                                        updated_at timestamp(6) NULL,
                                        created_by varchar(255) NULL,
                                        updated_by varchar(255) NULL,
                                        CONSTRAINT sale_order_item_pkey PRIMARY KEY (id),
                                        CONSTRAINT fk18qe32ntadu4vqd5ltbtiuv0t FOREIGN KEY (approved_by_id) REFERENCES public.users(id),
                                        CONSTRAINT fkefubw8j2jyrvkrvra4uu3wbo3 FOREIGN KEY (sales_order_id) REFERENCES public.sales_order(id),
                                        CONSTRAINT fkib1e9oyw5nfwtlqd6hrbbnxcm FOREIGN KEY (product_batch_id) REFERENCES public.product_batch(id),
                                        CONSTRAINT fkkfewmuakl3c5qqeu0kwoopq0o FOREIGN KEY (product_id) REFERENCES public.products(id)
);


-- public.transaction_statement definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.transaction_statement;

CREATE TABLE IF NOT EXISTS public.transaction_statement (
                                              authorized_trading_partner bool NULL,
                                              legal_possession bool NULL,
                                              received_underdscsa bool NULL,
                                              created_at timestamp(6) NOT NULL,
                                              id bigserial NOT NULL,
                                              product_batch_id int8 NULL,
                                              shipment_date timestamp(6) NULL,
                                              updated_at timestamp(6) NULL,
                                              "comment" varchar(255) NULL,
                                              created_by varchar(255) NULL,
                                              updated_by varchar(255) NULL,
                                              CONSTRAINT transaction_statement_pkey PRIMARY KEY (id),
                                              CONSTRAINT fkl5cvgdgrjfrbnyb9r62syvy8m FOREIGN KEY (product_batch_id) REFERENCES public.product_batch(id)
);


-- public.backorder_item definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.backorder_item;

CREATE TABLE IF NOT EXISTS public.backorder_item (
                                       quantity int4 NULL,
                                       remaining_quantity int4 NULL,
                                       cart_id int8 NULL,
                                       created_at timestamp(6) NOT NULL,
                                       id bigserial NOT NULL,
                                       order_id int8 NULL,
                                       product_batch_id int8 NULL,
                                       product_id int8 NOT NULL,
                                       updated_at timestamp(6) NULL,
                                       created_by varchar(255) NULL,
                                       status varchar(255) NULL,
                                       updated_by varchar(255) NULL,
                                       CONSTRAINT backorder_item_pkey PRIMARY KEY (id),
                                       CONSTRAINT backorder_item_status_check CHECK (((status)::text = ANY ((ARRAY['PENDING'::character varying, 'PARTIAL'::character varying, 'FULFILLED'::character varying, 'CANCELLED'::character varying])::text[]))),
	CONSTRAINT fk45woq03bn4hp0ov1l96gl6p5k FOREIGN KEY (cart_id) REFERENCES public.cart(id),
	CONSTRAINT fk46r15kvpnj696wtp0jc8brqgu FOREIGN KEY (product_id) REFERENCES public.products(id),
	CONSTRAINT fkhd5cwbxi5njpxl2avn7d8mnym FOREIGN KEY (product_batch_id) REFERENCES public.product_batch(id),
	CONSTRAINT fkjj80p6kjvsk1q9ac3iatqj9wf FOREIGN KEY (order_id) REFERENCES public.sales_order(id)
);


-- public.cart_item definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.cart_item;

CREATE TABLE IF NOT EXISTS public.cart_item (
                                  price_per_unit numeric(38, 2) NULL,
                                  quantity int4 NULL,
                                  cart_id int8 NULL,
                                  created_at timestamp(6) NOT NULL,
                                  id bigserial NOT NULL,
                                  product_batch_id int8 NULL,
                                  product_id int8 NULL,
                                  updated_at timestamp(6) NULL,
                                  created_by varchar(255) NULL,
                                  updated_by varchar(255) NULL,
                                  CONSTRAINT cart_item_pkey PRIMARY KEY (id),
                                  CONSTRAINT fk1uobyhgl1wvgt1jpccia8xxs3 FOREIGN KEY (cart_id) REFERENCES public.cart(id),
                                  CONSTRAINT fklmad3mopuh5vuho2dpqgucr6h FOREIGN KEY (product_batch_id) REFERENCES public.product_batch(id),
                                  CONSTRAINT fkqkqmvkmbtiaqn2nfqf25ymfs2 FOREIGN KEY (product_id) REFERENCES public.products(id)
);


-- public.inventory_transaction definition

-- Drop table

-- DROP TABLE IF NOT EXISTS public.inventory_transaction;

CREATE TABLE IF NOT EXISTS public.inventory_transaction (
                                              quantity int4 NULL,
                                              created_at timestamp(6) NOT NULL,
                                              id bigserial NOT NULL,
                                              product_batch_id int8 NULL,
                                              product_id int8 NOT NULL,
                                              transaction_date timestamp(6) NULL,
                                              updated_at timestamp(6) NULL,
                                              created_by varchar(255) NULL,
                                              external_reference varchar(255) NULL,
                                              reference varchar(255) NULL,
                                              "type" varchar(255) NULL,
                                              updated_by varchar(255) NULL,
                                              CONSTRAINT inventory_transaction_pkey PRIMARY KEY (id),
                                              CONSTRAINT fkh8nie0ca7yc2y881pwxgnv4xm FOREIGN KEY (product_batch_id) REFERENCES public.product_batch(id),
                                              CONSTRAINT fkoln0qxrmubauag722u2osgbi FOREIGN KEY (product_id) REFERENCES public.products(id)
);