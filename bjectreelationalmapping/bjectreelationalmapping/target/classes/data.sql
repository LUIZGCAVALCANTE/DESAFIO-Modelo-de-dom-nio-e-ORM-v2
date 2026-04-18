
INSERT INTO tb_categoria (descricao) VALUES
                                         ('Curso de Programação'),
                                         ('Banco de Dados'),
                                         ('DevOps'),
                                         ('Engenharia de Software'),
                                         ('Front-end'),
                                         ('Cloud Computing');


INSERT INTO tb_atividade (nome, descricao, preco, categoria_id) VALUES
                                                                    ('Java Básico', 'Fundamentos de Java', 150.0, 1),
                                                                    ('Spring Boot', 'API REST com Spring', 300.0, 1),
                                                                    ('SQL Avançado', 'Consultas complexas', 200.0, 2),
                                                                    ('Docker', 'Containers na prática', 180.0, 3),
                                                                    ('JavaScript', 'Requisições com Axios', 180.0, 5),
                                                                    ('AWS', 'Introdução à Cloud', 250.0, 6),
                                                                    ('React', 'Criação de interfaces modernas', 220.0, 5);

INSERT INTO tb_participante (nome, email) VALUES
                                              ('Luiz Gustavo', 'luiz@email.com'),
                                              ('Ana Silva', 'ana@email.com'),
                                              ('Carlos Souza', 'carlos@email.com'),
                                              ('Lorenzo', 'lorenzo@email.com'),
                                              ('Mariana Costa', 'mariana@email.com'),
                                              ('João Pedro', 'joao@email.com');

INSERT INTO tb_atividade_participante (atividade_id, participante_id) VALUES
                                                                          (1, 1),
                                                                          (2, 1),
                                                                          (2, 2),
                                                                          (3, 3),
                                                                          (4, 1),
                                                                          (4, 2),
                                                                          (5, 4),
                                                                          (6, 5),
                                                                          (7, 6);

INSERT INTO tb_bloco (inicio, fim, atividade_id) VALUES
                                                     ('2026-05-01T10:00:00Z', '2026-05-01T12:00:00Z', 1),
                                                     ('2026-05-02T14:00:00Z', '2026-05-02T18:00:00Z', 2),
                                                     ('2026-05-03T09:00:00Z', '2026-05-03T11:00:00Z', 3),
                                                     ('2026-05-04T15:00:00Z', '2026-05-04T17:00:00Z', 4),
                                                     ('2026-05-05T10:00:00Z', '2026-05-05T12:00:00Z', 5),
                                                     ('2026-05-06T14:00:00Z', '2026-05-06T16:00:00Z', 6),
                                                     ('2026-05-07T19:00:00Z', '2026-05-07T21:00:00Z', 7);