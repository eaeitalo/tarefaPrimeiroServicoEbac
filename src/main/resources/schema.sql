CREATE TABLE animal (
    id INT AUTO_INCREMENT NOT NULL,
    nome_provisorio VARCHAR(255) NOT NULL,
    idade_estimada INT NOT NULL,
    raca VARCHAR(255) NOT NULL,
    data_entrada date NOT NULL,
    data_adocao date,
    condicoes_chegada VARCHAR(255) NOT NULL,
    nome_resebedor VARCHAR(255) NOT NULL,
    data_obito date,
    porte VARCHAR(255) NOT NULL,
    CONSTRAINT pk_animal PRIMARY KEY (id)
);

ALTER TABLE animal ADD COLUMN especie VARCHAR(50) NOT NULL DEFAULT 'Cachorro';