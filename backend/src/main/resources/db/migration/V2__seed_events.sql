INSERT INTO events (name, description, venue, starts_at, capacity) VALUES
    ('Spring Boot Workshop', 'Build a REST API in an afternoon.', 'Phoenix Public Library', now() + INTERVAL '14 days', 30),
    ('Intro to Docker', 'Containers, images and volumes for beginners.', 'Tempe Community Center', now() - INTERVAL '7 days', 25),
    ('Resume Review Session', 'Small-group feedback on your resume.', 'Mesa Coworking Space', now() + INTERVAL '3 days', 2),
    ('Open Hack Night', NULL, 'Scottsdale Tech Hub', now() + INTERVAL '21 days', 50),
    ('Angular Signals Meetup', 'A practical look at state with signals.', 'Phoenix Public Library', now() + INTERVAL '30 days', 40);
