-- Sample data for Legacy Sales System

-- Customer Information Data
INSERT INTO customer_info_data (customer_code_ref, full_name_text, company_name_info, primary_email_addr, phone_number_primary, address_line_one, city_name, state_province_code, postal_zip_code, country_code_iso, customer_type_flag, credit_limit_amt, payment_terms_days, discount_rate_pct, tax_exempt_status, account_status_code, sales_rep_assigned, territory_region_code, created_date_timestamp, last_modified_date, total_lifetime_value, preferred_contact_method, marketing_opt_in_flag) VALUES
('CUST001', 'John Smith', 'Smith Industries', 'john@smithind.com', '555-0101', '123 Main St', 'New York', 'NY', '10001', 'US', 'B2B', 50000.00, 30, 5.00, false, 'ACTIVE', 'REP001', 'NORTHEAST', '2023-01-15 10:30:00', '2024-01-15 14:20:00', 125000.00, 'EMAIL', true),
('CUST002', 'Jane Doe', 'Doe Corporation', 'jane@doecorp.com', '555-0202', '456 Oak Ave', 'Los Angeles', 'CA', '90001', 'US', 'B2B', 75000.00, 15, 3.50, false, 'ACTIVE', 'REP002', 'WEST', '2023-02-20 09:15:00', '2024-02-20 11:45:00', 89000.00, 'PHONE', true),
('CUST003', 'Bob Johnson', 'Johnson LLC', 'bob@johnsonllc.com', '555-0303', '789 Pine St', 'Chicago', 'IL', '60601', 'US', 'B2B', 25000.00, 45, 2.00, true, 'ACTIVE', 'REP001', 'MIDWEST', '2023-03-10 16:45:00', '2024-03-10 08:30:00', 45000.00, 'EMAIL', false),
('CUST004', 'Alice Brown', 'Brown Enterprises', 'alice@brownent.com', '555-0404', '321 Elm Dr', 'Miami', 'FL', '33101', 'US', 'B2C', 15000.00, 30, 1.00, false, 'HOLD', 'REP003', 'SOUTHEAST', '2023-04-05 13:20:00', '2024-04-05 17:10:00', 22000.00, 'MAIL', true);

-- Product Catalog Data
INSERT INTO product_catalog_master (product_sku_code, product_name_desc, product_description_long, category_classification, subcategory_type, brand_manufacturer, supplier_vendor_code, unit_of_measure, standard_cost_price, retail_selling_price, wholesale_price_level, minimum_order_qty, maximum_order_limit, current_stock_qty, available_for_sale_qty, weight_measurement, color_variant, size_specification, barcode_upc_ean, tax_category_code, discount_eligible_flag, product_status_active, created_date_time, warranty_period_months, return_policy_days, promotion_eligible, featured_product_flag) VALUES
('PROD001', 'Widget Pro', 'High-quality widget for industrial use', 'ELECTRONICS', 'COMPONENTS', 'WidgetCorp', 'VENDOR001', 'EACH', 25.00, 45.00, 35.00, 1, 1000, 500, 450, 2.5, 'BLUE', 'STANDARD', '123456789012', 'STANDARD', true, 'ACTIVE', '2023-01-01 08:00:00', 12, 30, true, true),
('PROD002', 'Gadget Deluxe', 'Premium gadget with advanced features', 'ELECTRONICS', 'GADGETS', 'GadgetInc', 'VENDOR002', 'EACH', 50.00, 89.00, 70.00, 1, 500, 200, 180, 1.8, 'BLACK', 'LARGE', '234567890123', 'STANDARD', true, 'ACTIVE', '2023-01-01 08:00:00', 24, 60, true, false),
('PROD003', 'Tool Master', 'Professional-grade tool for contractors', 'TOOLS', 'HAND_TOOLS', 'ToolPro', 'VENDOR003', 'EACH', 15.00, 29.99, 22.50, 5, 200, 150, 140, 3.2, 'RED', 'MEDIUM', '345678901234', 'STANDARD', false, 'ACTIVE', '2023-01-01 08:00:00', 6, 15, false, false),
('PROD004', 'Supply Kit', 'Complete supply kit for office use', 'OFFICE', 'SUPPLIES', 'OfficeMax', 'VENDOR004', 'KIT', 8.00, 19.95, 15.00, 10, 100, 75, 70, 1.0, 'WHITE', 'SMALL', '456789012345', 'OFFICE', true, 'ACTIVE', '2023-01-01 08:00:00', 3, 7, true, false);

-- Sales Data
INSERT INTO sales_data_info (item_ref, qty_val, unit_amt, total_val, sales_date, customer_ref_id, status_code, region_code, sales_rep_id, discount_pct, tax_amt, created_timestamp, modified_timestamp, payment_status, special_notes) VALUES
('PROD001', 10, 45.00, 450.00, '2024-01-15', 'CUST001', 'COMPLETE', 'NORTHEAST', 'REP001', 5.00, 36.00, '2024-01-15 10:30:00', '2024-01-15 10:30:00', 'PAID', 'Rush order'),
('PROD002', 5, 89.00, 445.00, '2024-01-16', 'CUST002', 'COMPLETE', 'WEST', 'REP002', 3.50, 35.60, '2024-01-16 11:45:00', '2024-01-16 11:45:00', 'PENDING', 'Standard delivery'),
('PROD003', 20, 29.99, 599.80, '2024-01-17', 'CUST003', 'PROCESSING', 'MIDWEST', 'REP001', 2.00, 47.98, '2024-01-17 14:20:00', '2024-01-17 14:20:00', 'PENDING', 'Bulk order discount applied'),
('PROD004', 15, 19.95, 299.25, '2024-01-18', 'CUST004', 'HOLD', 'SOUTHEAST', 'REP003', 1.00, 23.94, '2024-01-18 09:15:00', '2024-01-18 09:15:00', 'OVERDUE', 'Payment terms exceeded'),
('PROD001', 25, 45.00, 1125.00, '2024-02-01', 'CUST001', 'COMPLETE', 'NORTHEAST', 'REP001', 5.00, 90.00, '2024-02-01 13:00:00', '2024-02-01 13:00:00', 'PAID', 'Repeat customer'),
('PROD002', 8, 89.00, 712.00, '2024-02-05', 'CUST002', 'COMPLETE', 'WEST', 'REP002', 3.50, 56.96, '2024-02-05 16:30:00', '2024-02-05 16:30:00', 'PAID', 'Express shipping'),
('PROD003', 12, 29.99, 359.88, '2024-02-10', 'CUST003', 'COMPLETE', 'MIDWEST', 'REP001', 2.00, 28.79, '2024-02-10 10:45:00', '2024-02-10 10:45:00', 'PAID', 'Standard order'),
('PROD004', 30, 19.95, 598.50, '2024-02-15', 'CUST001', 'PROCESSING', 'NORTHEAST', 'REP001', 5.00, 47.88, '2024-02-15 12:20:00', '2024-02-15 12:20:00', 'PENDING', 'Large volume order'),
('PROD001', 7, 45.00, 315.00, '2024-03-01', 'CUST004', 'COMPLETE', 'SOUTHEAST', 'REP003', 1.00, 25.20, '2024-03-01 08:15:00', '2024-03-01 08:15:00', 'PAID', 'Account restored'),
('PROD002', 3, 89.00, 267.00, '2024-03-05', 'CUST003', 'COMPLETE', 'MIDWEST', 'REP001', 2.00, 21.36, '2024-03-05 15:40:00', '2024-03-05 15:40:00', 'PAID', 'Small order'),
('PROD003', 18, 29.99, 539.82, '2024-03-10', 'CUST002', 'PROCESSING', 'WEST', 'REP002', 3.50, 43.19, '2024-03-10 11:25:00', '2024-03-10 11:25:00', 'PENDING', 'Awaiting approval'),
('PROD004', 22, 19.95, 438.90, '2024-03-15', 'CUST001', 'COMPLETE', 'NORTHEAST', 'REP001', 5.00, 35.11, '2024-03-15 14:50:00', '2024-03-15 14:50:00', 'PAID', 'Regular customer');

-- Additional sample data for current month (to test monthly reporting)
INSERT INTO sales_data_info (item_ref, qty_val, unit_amt, total_val, sales_date, customer_ref_id, status_code, region_code, sales_rep_id, discount_pct, tax_amt, created_timestamp, modified_timestamp, payment_status, special_notes) VALUES
('PROD001', 15, 45.00, 675.00, CURRENT_DATE - 5, 'CUST001', 'COMPLETE', 'NORTHEAST', 'REP001', 5.00, 54.00, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'PAID', 'Recent order'),
('PROD002', 6, 89.00, 534.00, CURRENT_DATE - 3, 'CUST002', 'COMPLETE', 'WEST', 'REP002', 3.50, 42.72, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'PAID', 'Quick turnaround'),
('PROD003', 25, 29.99, 749.75, CURRENT_DATE - 1, 'CUST003', 'PROCESSING', 'MIDWEST', 'REP001', 2.00, 59.98, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'PENDING', 'Large order processing');