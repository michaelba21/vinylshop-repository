
-- Clear existing data (to ensure fresh data each time)
DELETE FROM genres;
DELETE FROM publishers;

-- Insert sample genres data
INSERT INTO genres (created_date, edited_date, name, description) 
VALUES 
    (NOW(), NOW(), 'Fantasy', 'Imaginary worlds and magic'),
    (NOW(), NOW(), 'Science Fiction', 'Futuristic technology and space exploration'),
    (NOW(), NOW(), 'Mystery', 'Crime solving and detective stories');

-- Insert sample publishers data
INSERT INTO publishers (created_date, edited_date, name, address, contact_details) 
VALUES 
    (NOW(), NOW(), 'BookHouse', '123 Main St', 'contact@bookhouse.com'),
    (NOW(), NOW(), 'ReadMore Publishing', '456 Oak Ave', 'info@readmore.com'),
    (NOW(), NOW(), 'Literary Works', '789 Pine Rd', 'support@literaryworks.org');