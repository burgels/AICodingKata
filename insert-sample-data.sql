-- Legacy Sales System Sample Data Script
-- Run this against the H2 database to populate sample data

-- Insert sample sales data with current dates
INSERT INTO sales_data_info (
    created_timestamp, customer_ref_id, discount_pct, invoice_ref, 
    item_ref, modified_timestamp, payment_status, qty_val, 
    region_code, sales_date, sales_rep_id, special_notes, 
    status_code, tax_amt, total_val, unit_amt
) VALUES 
-- August 2025 data (current month)
('2025-08-15 10:30:00', 'CUST001', 0.05, NULL, 'PROD001', '2025-08-15 10:30:00', 'PAID', 5, 'NORTH', '2025-08-15', 'REP001', 'Priority customer order', 'PAID', 0.08, 59.33, 10.99),
('2025-08-15 14:15:00', 'CUST002', 0.05, NULL, 'PROD002', '2025-08-15 14:15:00', 'PENDING', 3, 'SOUTH', '2025-08-15', 'REP002', 'Regular order', 'PENDING', 0.08, 50.22, 15.50),
('2025-08-10 09:45:00', 'CUST001', 0.05, NULL, 'PROD002', '2025-08-10 09:45:00', 'PAID', 2, 'NORTH', '2025-08-10', 'REP001', 'Repeat customer', 'PAID', 0.08, 33.48, 15.50),
('2025-08-08 16:20:00', 'CUST003', 0.10, NULL, 'PROD003', '2025-08-08 16:20:00', 'PAID', 4, 'WEST', 'PAID', 'PAID', 'Volume discount applied', 'PAID', 0.08, 100.22, 25.99),
('2025-08-01 11:00:00', 'CUST004', 0.05, NULL, 'PROD004', '2025-08-01 11:00:00', 'PAID', 1, 'EAST', '2025-08-01', 'REP003', 'High value item', 'PAID', 0.08, 107.99, 99.99),

-- July 2025 data (within last 30 days)
('2025-07-30 13:45:00', 'CUST005', 0.05, NULL, 'PROD001', '2025-07-30 13:45:00', 'PENDING', 15, 'CENTRAL', '2025-07-30', 'REP004', 'Bulk order', 'PENDING', 0.08, 177.45, 10.99),
('2025-07-25 10:15:00', 'CUST006', 0.05, NULL, 'PROD005', '2025-07-25 10:15:00', 'PAID', 8, 'NORTH', '2025-07-25', 'REP001', 'Special request', 'PAID', 0.08, 394.56, 45.50),
('2025-07-28 15:30:00', 'CUST007', 0.05, NULL, 'PROD006', '2025-07-28 15:30:00', 'CANCELLED', 2, 'SOUTH', '2025-07-28', 'REP002', 'Customer cancelled', 'CANCELLED', 0.08, 431.98, 199.99),

-- Additional recent data for testing
('2025-08-12 12:00:00', 'CUST008', 0.05, NULL, 'PROD007', '2025-08-12 12:00:00', 'PAID', 6, 'WEST', '2025-08-12', 'REP005', 'New product launch', 'PAID', 0.08, 231.66, 35.75),
('2025-08-14 08:30:00', 'CUST009', 0.05, NULL, 'PROD008', '2025-08-14 08:30:00', 'PENDING', 20, 'EAST', '2025-08-14', 'REP003', 'Large quantity order', 'PENDING', 0.08, 264.60, 12.25),
('2025-08-05 17:45:00', 'CUST010', 0.05, NULL, 'PROD009', '2025-08-05 17:45:00', 'PAID', 3, 'CENTRAL', '2025-08-05', 'REP004', 'Premium customer', 'PAID', 0.08, 219.61, 67.89);

-- Insert some customer data
INSERT INTO customer_info_data (
    account_status_code, address_line_one, address_line_two, city_name,
    company_name_info, country_code_iso, created_date_timestamp, credit_limit_amt,
    customer_code_ref, customer_type_flag, discount_rate_pct, full_name_text,
    last_modified_date, last_order_date, marketing_opt_in_flag, payment_terms_days,
    phone_number_primary, phone_number_secondary, postal_zip_code, preferred_contact_method,
    primary_email_addr, sales_rep_assigned, special_instructions_text, state_province_code,
    tax_exempt_status, territory_region_code, total_lifetime_value
) VALUES 
('ACTIVE', '123 Main St', 'Suite 100', 'New York', 'ABC Corp', 'US', '2024-01-15 10:00:00', 50000.00, 'CUST001', 'BUSINESS', 0.05, 'John Smith', '2025-08-15 10:30:00', '2025-08-15', true, 30, '555-0101', '555-0102', '10001', 'EMAIL', 'john@abccorp.com', 'REP001', 'VIP Customer', 'NY', false, 'NORTH', 125000.00),
('ACTIVE', '456 Oak Ave', NULL, 'Los Angeles', 'XYZ Inc', 'US', '2024-02-20 14:30:00', 25000.00, 'CUST002', 'BUSINESS', 0.03, 'Sarah Johnson', '2025-08-15 14:15:00', '2025-08-15', true, 15, '555-0201', NULL, '90210', 'PHONE', 'sarah@xyzinc.com', 'REP002', 'Regular customer', 'CA', false, 'SOUTH', 75000.00),
('ACTIVE', '789 Pine St', 'Apt 5B', 'Chicago', NULL, 'US', '2024-03-10 09:15:00', 15000.00, 'CUST003', 'INDIVIDUAL', 0.10, 'Mike Brown', '2025-08-08 16:20:00', '2025-08-08', false, 30, '555-0301', '555-0302', '60601', 'EMAIL', 'mike.brown@email.com', 'REP003', 'Volume buyer', 'IL', false, 'WEST', 45000.00);

-- Show what was inserted
SELECT 'Sample data inserted successfully' as status;
SELECT COUNT(*) as sales_records_count FROM sales_data_info;
SELECT COUNT(*) as customer_records_count FROM customer_info_data;