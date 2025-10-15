INSERT
INTO
    animal
    (nome_provisorio, idade_estimada, raca, data_entrada, condicoes_chegada, nome_resebedor, porte)
VALUES
    ('Cachorrinho da Ebac', 5, 'SRD', current_date, 'Pulgento', 'Claber', 'Pequeno');

INSERT
INTO
    animal
    (nome_provisorio, idade_estimada, raca, data_entrada, condicoes_chegada, nome_resebedor, porte)
VALUES
    ('Outro Cachorrinho da Ebac', 10, 'Rottweiler', current_date, 'Bem Velinho', 'Renato', 'Grande');

INSERT
INTO
    animal
    (nome_provisorio, idade_estimada, raca, data_entrada, condicoes_chegada, nome_resebedor, porte, data_adocao)
VALUES
    ('Totó', 7, 'Pincher', current_date, '99% odio', 'Giovana', 'Pequeno', current_date);

INSERT
INTO
    animal
    (nome_provisorio, idade_estimada, raca, data_entrada, condicoes_chegada, nome_resebedor, porte, especie)
VALUES
    ('Rex', 3, 'Vira-lata', CURRENT_DATE, 'Saudável', 'João', 'Médio', 'Cachorro'),
    ('Mimi', 2, 'Siamês', CURRENT_DATE, 'Desnutrido', 'Maria', 'Pequeno', 'Gato');