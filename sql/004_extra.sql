INSERT INTO traits (name, question) VALUES
    ('asian',    'Kommt dein Charakter aus Asien?'),
    ('royal',    'Gehört dein Charakter zum Königshaus oder Adel?'),
    ('writer',   'Ist dein Charakter ein Schriftsteller?'),
    ('animated', 'Ist dein Charakter eine Zeichentrick-/Animationsfigur?')
ON CONFLICT DO NOTHING;

INSERT INTO characters (name) VALUES
    ('Barack Obama'),
    ('Mickey Mouse'),
    ('Bruce Lee'),
    ('Marie Curie'),
    ('Sherlock Holmes'),
    ('William Shakespeare'),
    ('Beyoncé'),
    ('Queen Elizabeth II'),
    ('Mahatma Gandhi'),
    ('Pikachu')
ON CONFLICT DO NOTHING;

INSERT INTO character_traits (char_name, trait_name, value) VALUES
    ('Lionel Messi','asian',0.0),('Lionel Messi','royal',0.0),('Lionel Messi','writer',0.0),('Lionel Messi','animated',0.0),
    ('Albert Einstein','asian',0.0),('Albert Einstein','royal',0.0),('Albert Einstein','writer',0.3),('Albert Einstein','animated',0.0),
    ('Darth Vader','asian',0.0),('Darth Vader','royal',0.0),('Darth Vader','writer',0.0),('Darth Vader','animated',0.0),
    ('Spider-Man','asian',0.0),('Spider-Man','royal',0.0),('Spider-Man','writer',0.0),('Spider-Man','animated',0.3),
    ('Angela Merkel','asian',0.0),('Angela Merkel','royal',0.0),('Angela Merkel','writer',0.0),('Angela Merkel','animated',0.0),
    ('Taylor Swift','asian',0.0),('Taylor Swift','royal',0.0),('Taylor Swift','writer',0.5),('Taylor Swift','animated',0.0),
    ('Harry Potter','asian',0.0),('Harry Potter','royal',0.0),('Harry Potter','writer',0.0),('Harry Potter','animated',0.0),
    ('Cristiano Ronaldo','asian',0.0),('Cristiano Ronaldo','royal',0.0),('Cristiano Ronaldo','writer',0.0),('Cristiano Ronaldo','animated',0.0),
    ('Kleopatra','asian',0.0),('Kleopatra','royal',1.0),('Kleopatra','writer',0.0),('Kleopatra','animated',0.0),
    ('Der Joker','asian',0.0),('Der Joker','royal',0.0),('Der Joker','writer',0.0),('Der Joker','animated',0.3),
    ('Barack Obama','human',1.0),('Barack Obama','fictional',0.0),('Barack Obama','male',1.0),('Barack Obama','alive',1.0),('Barack Obama','athlete',0.0),('Barack Obama','musician',0.0),('Barack Obama','actor',0.0),('Barack Obama','scientist',0.0),('Barack Obama','politician',1.0),('Barack Obama','european',0.0),('Barack Obama','american',1.0),('Barack Obama','superpower',0.0),('Barack Obama','villain',0.0),('Barack Obama','young',0.0),('Barack Obama','asian',0.0),('Barack Obama','royal',0.0),('Barack Obama','writer',0.5),('Barack Obama','animated',0.0),
    ('Mickey Mouse','human',0.0),('Mickey Mouse','fictional',1.0),('Mickey Mouse','male',1.0),('Mickey Mouse','alive',1.0),('Mickey Mouse','athlete',0.0),('Mickey Mouse','musician',0.0),('Mickey Mouse','actor',1.0),('Mickey Mouse','scientist',0.0),('Mickey Mouse','politician',0.0),('Mickey Mouse','european',0.0),('Mickey Mouse','american',1.0),('Mickey Mouse','superpower',0.0),('Mickey Mouse','villain',0.0),('Mickey Mouse','young',0.0),('Mickey Mouse','asian',0.0),('Mickey Mouse','royal',0.0),('Mickey Mouse','writer',0.0),('Mickey Mouse','animated',1.0),
    ('Bruce Lee','human',1.0),('Bruce Lee','fictional',0.0),('Bruce Lee','male',1.0),('Bruce Lee','alive',0.0),('Bruce Lee','athlete',1.0),('Bruce Lee','musician',0.0),('Bruce Lee','actor',1.0),('Bruce Lee','scientist',0.0),('Bruce Lee','politician',0.0),('Bruce Lee','european',0.0),('Bruce Lee','american',0.3),('Bruce Lee','superpower',0.0),('Bruce Lee','villain',0.0),('Bruce Lee','young',1.0),('Bruce Lee','asian',1.0),('Bruce Lee','royal',0.0),('Bruce Lee','writer',0.2),('Bruce Lee','animated',0.0),
    ('Marie Curie','human',1.0),('Marie Curie','fictional',0.0),('Marie Curie','male',0.0),('Marie Curie','alive',0.0),('Marie Curie','athlete',0.0),('Marie Curie','musician',0.0),('Marie Curie','actor',0.0),('Marie Curie','scientist',1.0),('Marie Curie','politician',0.0),('Marie Curie','european',1.0),('Marie Curie','american',0.0),('Marie Curie','superpower',0.0),('Marie Curie','villain',0.0),('Marie Curie','young',0.0),('Marie Curie','asian',0.0),('Marie Curie','royal',0.0),('Marie Curie','writer',0.3),('Marie Curie','animated',0.0),
    ('Sherlock Holmes','human',1.0),('Sherlock Holmes','fictional',1.0),('Sherlock Holmes','male',1.0),('Sherlock Holmes','alive',1.0),('Sherlock Holmes','athlete',0.0),('Sherlock Holmes','musician',0.2),('Sherlock Holmes','actor',0.0),('Sherlock Holmes','scientist',0.5),('Sherlock Holmes','politician',0.0),('Sherlock Holmes','european',1.0),('Sherlock Holmes','american',0.0),('Sherlock Holmes','superpower',0.0),('Sherlock Holmes','villain',0.0),('Sherlock Holmes','young',0.0),('Sherlock Holmes','asian',0.0),('Sherlock Holmes','royal',0.0),('Sherlock Holmes','writer',0.0),('Sherlock Holmes','animated',0.0),
    ('William Shakespeare','human',1.0),('William Shakespeare','fictional',0.0),('William Shakespeare','male',1.0),('William Shakespeare','alive',0.0),('William Shakespeare','athlete',0.0),('William Shakespeare','musician',0.0),('William Shakespeare','actor',0.3),('William Shakespeare','scientist',0.0),('William Shakespeare','politician',0.0),('William Shakespeare','european',1.0),('William Shakespeare','american',0.0),('William Shakespeare','superpower',0.0),('William Shakespeare','villain',0.0),('William Shakespeare','young',0.0),('William Shakespeare','asian',0.0),('William Shakespeare','royal',0.0),('William Shakespeare','writer',1.0),('William Shakespeare','animated',0.0),
    ('Beyoncé','human',1.0),('Beyoncé','fictional',0.0),('Beyoncé','male',0.0),('Beyoncé','alive',1.0),('Beyoncé','athlete',0.0),('Beyoncé','musician',1.0),('Beyoncé','actor',0.3),('Beyoncé','scientist',0.0),('Beyoncé','politician',0.0),('Beyoncé','european',0.0),('Beyoncé','american',1.0),('Beyoncé','superpower',0.0),('Beyoncé','villain',0.0),('Beyoncé','young',0.8),('Beyoncé','asian',0.0),('Beyoncé','royal',0.0),('Beyoncé','writer',0.0),('Beyoncé','animated',0.0),
    ('Queen Elizabeth II','human',1.0),('Queen Elizabeth II','fictional',0.0),('Queen Elizabeth II','male',0.0),('Queen Elizabeth II','alive',0.0),('Queen Elizabeth II','athlete',0.0),('Queen Elizabeth II','musician',0.0),('Queen Elizabeth II','actor',0.0),('Queen Elizabeth II','scientist',0.0),('Queen Elizabeth II','politician',0.5),('Queen Elizabeth II','european',1.0),('Queen Elizabeth II','american',0.0),('Queen Elizabeth II','superpower',0.0),('Queen Elizabeth II','villain',0.0),('Queen Elizabeth II','young',0.0),('Queen Elizabeth II','asian',0.0),('Queen Elizabeth II','royal',1.0),('Queen Elizabeth II','writer',0.0),('Queen Elizabeth II','animated',0.0),
    ('Mahatma Gandhi','human',1.0),('Mahatma Gandhi','fictional',0.0),('Mahatma Gandhi','male',1.0),('Mahatma Gandhi','alive',0.0),('Mahatma Gandhi','athlete',0.0),('Mahatma Gandhi','musician',0.0),('Mahatma Gandhi','actor',0.0),('Mahatma Gandhi','scientist',0.0),('Mahatma Gandhi','politician',1.0),('Mahatma Gandhi','european',0.0),('Mahatma Gandhi','american',0.0),('Mahatma Gandhi','superpower',0.0),('Mahatma Gandhi','villain',0.0),('Mahatma Gandhi','young',0.0),('Mahatma Gandhi','asian',1.0),('Mahatma Gandhi','royal',0.0),('Mahatma Gandhi','writer',0.4),('Mahatma Gandhi','animated',0.0),
    ('Pikachu','human',0.0),('Pikachu','fictional',1.0),('Pikachu','male',0.5),('Pikachu','alive',1.0),('Pikachu','athlete',0.0),('Pikachu','musician',0.0),('Pikachu','actor',0.0),('Pikachu','scientist',0.0),('Pikachu','politician',0.0),('Pikachu','european',0.0),('Pikachu','american',0.0),('Pikachu','superpower',1.0),('Pikachu','villain',0.0),('Pikachu','young',1.0),('Pikachu','asian',0.7),('Pikachu','royal',0.0),('Pikachu','writer',0.0),('Pikachu','animated',1.0)
ON CONFLICT DO NOTHING;
