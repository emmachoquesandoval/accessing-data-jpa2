INSERT INTO customers (first_name, last_name, email)
VALUES
    ('Linus', 'Torvalds', 'lt@email.com'),
    ('Tim', 'Berners-Lee','tb@email.com'),
    ('Guido', 'van Rossum','gvr@email.com'),
    ('James', 'Gosling','jgos@email.com'),
    ('Bjarne', 'Stroustrup','bst@email.com'),
    ('Ada', 'Lovelace','alove@email.com'),
    ('Grace', 'Hopper','gho@email.com'),
    ('Radia', 'Perlman','rperl@email.com');

INSERT INTO incidents (titol, descripcio, data_obertura, estat, customer_id)
VALUES
    ('Disco dur ple','El servidor mostra un avis',CURRENT_TIMESTAMP,'OBERT',1),
    ('Wifi lenta','La conexió es lenta perque...','2025-12-01 10:00:00','TANCAT',3);