-- Carga de tabelas do BD (para ambiente DES)

-- Tabelas de domínio

-- Tipo de Arquitetura
INSERT INTO Tipo_Arquitetura (id, descricao) VALUES (1, 'Monolítica');
INSERT INTO Tipo_Arquitetura (id, descricao) VALUES (2, 'Em Camadas');
INSERT INTO Tipo_Arquitetura (id, descricao) VALUES (3, 'Microsserviços');
INSERT INTO Tipo_Arquitetura (id, descricao) VALUES (4, 'Orientada a Eventos');
INSERT INTO Tipo_Arquitetura (id, descricao) VALUES (5, 'Hexagonal');

-- Status da Arquitetura
INSERT INTO Status_Arquitetura (id, descricao) VALUES (1, 'Ativa');
INSERT INTO Status_Arquitetura (id, descricao) VALUES (2, 'Inativa');
INSERT INTO Status_Arquitetura (id, descricao) VALUES (3, 'Em Revisão');

-- Criticidade
INSERT INTO Criticidade (id, descricao) VALUES (1, 'Alta');
INSERT INTO Criticidade (id, descricao) VALUES (2, 'Média');
INSERT INTO Criticidade (id, descricao) VALUES (3, 'Baixa');

-- Nivel de Aderencia
INSERT INTO Nivel_Aderencia (id, descricao) VALUES (1, 'Aderente');
INSERT INTO Nivel_Aderencia (id, descricao) VALUES (2, 'Parcialmente Aderente');
INSERT INTO Nivel_Aderencia (id, descricao) VALUES (3, 'Não Aderente');
INSERT INTO Nivel_Aderencia (id, descricao) VALUES (4, 'Não Avaliado');

-- Status do Sistema
INSERT INTO Status_Sistema (id, descricao) VALUES (1, 'Ativo');
INSERT INTO Status_Sistema (id, descricao) VALUES (2, 'Inativo');
INSERT INTO Status_Sistema (id, descricao) VALUES (3, 'Em Manutenção');

-- Categoria de Tecnologia
INSERT INTO Categoria_Tecnologia (id, descricao) VALUES (1, 'Front-end');
INSERT INTO Categoria_Tecnologia (id, descricao) VALUES (2, 'Back-end');
INSERT INTO Categoria_Tecnologia (id, descricao) VALUES (3, 'Desktop');
INSERT INTO Categoria_Tecnologia (id, descricao) VALUES (4, 'App');

-- Situacao de Uso da Tecnologia
INSERT INTO Situacao_Uso_Tecnologia (id, descricao) VALUES (1, 'Ativa');
INSERT INTO Situacao_Uso_Tecnologia (id, descricao) VALUES (2, 'Inativa');
INSERT INTO Situacao_Uso_Tecnologia (id, descricao) VALUES (3, 'Em Homologação');

----------------------------------------------
-- Tabelas e Relações
----------------------------------------------

-- Teconologia
INSERT INTO Tecnologia (id, nome, categoria, versao, situacao_uso, observacoes)
    VALUES (1, 'Java', 2, '25', 1, 'Versão recomendada para novos projetos');
INSERT INTO Tecnologia (id, nome, categoria, versao, situacao_uso, observacoes)
    VALUES (2, 'Quarkus', 2, '3.x', 1, 'Framework Java utilizado par microsserviços');
INSERT INTO Tecnologia (id, nome, categoria, versao, situacao_uso, observacoes)
    VALUES (3, 'PostgreSQL', 2, '14', 1, 'Precisa de permissão para utilização');
INSERT INTO Tecnologia (id, nome, categoria, versao, situacao_uso, observacoes)
    VALUES (4, 'Angular', 1, '16', 2, 'Utilizado em Front-end até 2018');
INSERT INTO Tecnologia (id, nome, categoria, versao, situacao_uso, observacoes)
    VALUES (5, 'DotNet', 2, '6.3', 3, 'Utilizado em sistemas em geral');

-- Arquitetura de Referência
/*
INSERT INTO Arquitetura_Referencia (id, nome, descricao, tipo_arquitetura, status, data_criacao, data_atualizacao)
    VALUES (1, 'Arquitetura Monolítica', 'Aplicativo construído em uma única unidade de software. Todos os módulos são implantados em um uníco pacote', 1, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO Arquitetura_Referencia (id, nome, descricao, tipo_arquitetura, status, data_criacao, data_atualizacao)
    VALUES (2, 'Arquitetura Hexagonal', 'O domínio está isolado de dependências externas. Bancos e interfaces usam portas e adaptadores para interações', 5, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO Arquitetura_Referencia (id, nome, descricao, tipo_arquitetura, status, data_criacao, data_atualizacao)
    VALUES (3, 'Arquitetura em Camadas', 'Sistema dividido em partes lógicas isoladas. Cada camada se comunica com apenas a camada adjacente', 2, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO Arquitetura_Referencia (id, nome, descricao, tipo_arquitetura, status, data_criacao, data_atualizacao)
    VALUES (4, 'Arquitetura Cliente-Servidor', 'Arquitetura onde as responsabilidades são dividias entre dispositivos clientes e o servidores', 1, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO Arquitetura_Referencia (id, nome, descricao, tipo_arquitetura, status, data_criacao, data_atualizacao)
    VALUES (5, 'Arquitetura DNA', 'Arquitetura antiga da Microsoft que utiliza COM+ e ISS para aplicações em 3 camadasem', 2, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO Arquitetura_Referencia (id, nome, descricao, tipo_arquitetura, status, data_criacao, data_atualizacao)
    VALUES (6, 'Arquitetura Orientada a Eventos', 'Arquitetura onde o sistema reage a eventos assíncronos', 4, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO Arquitetura_Referencia (id, nome, descricao, tipo_arquitetura, status, data_criacao, data_atualizacao)
    VALUES (7, 'Arquitetura Microsserviços Corporativo', 'Arquitetura onde o sistema corporativo utiliza microsserviços para gerir o negócio', 3, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
*/
-- Sistema Corporativo
/*
INSERT INTO Sistema_Corporativo (id, nome, sigla, area_responsavel, criticidade, status, arquitetura_atual, data_criacao, data_atualizacao)
    VALUES (1, 'Sistema de Pagamentos', 'SISPG', 'CEPAG', 1, 1, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO Sistema_Corporativo (id, nome, sigla, area_responsavel, criticidade, status, arquitetura_atual, data_criacao, data_atualizacao)
    VALUES (2, 'Sistema de Crédito', 'SISCR', 'CECRE', 2, 1, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO Sistema_Corporativo (id, nome, sigla, area_responsavel, criticidade, status, arquitetura_atual, data_criacao, data_atualizacao)
    VALUES (3, 'Sistema de Cobrança', 'SISCO', 'CECOB', 2, 1, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO Sistema_Corporativo (id, nome, sigla, area_responsavel, criticidade, status, arquitetura_atual, data_criacao, data_atualizacao)
    VALUES (4, 'Sistema de Avaliação de Riscos', 'SISAR', 'CEAVR', 1, 1, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO Sistema_Corporativo (id, nome, sigla, area_responsavel, criticidade, status, arquitetura_atual, data_criacao, data_atualizacao)
    VALUES (5, 'Sistema de Cobrança Bancária', 'SISBC', 'CECOB', 2, 2, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
*/
-- Arquitetura_Tecnologia
/*
INSERT INTO Arquitetura_Tecnologia (id_arquitetura, id_tecnologia) VALUES (1, 1);
INSERT INTO Arquitetura_Tecnologia (id_arquitetura, id_tecnologia) VALUES (1, 5);
INSERT INTO Arquitetura_Tecnologia (id_arquitetura, id_tecnologia) VALUES (2, 3);
INSERT INTO Arquitetura_Tecnologia (id_arquitetura, id_tecnologia) VALUES (3, 1);
INSERT INTO Arquitetura_Tecnologia (id_arquitetura, id_tecnologia) VALUES (3, 5);
INSERT INTO Arquitetura_Tecnologia (id_arquitetura, id_tecnologia) VALUES (4, 1);
INSERT INTO Arquitetura_Tecnologia (id_arquitetura, id_tecnologia) VALUES (4, 5);
INSERT INTO Arquitetura_Tecnologia (id_arquitetura, id_tecnologia) VALUES (6, 2);
INSERT INTO Arquitetura_Tecnologia (id_arquitetura, id_tecnologia) VALUES (7, 1);
INSERT INTO Arquitetura_Tecnologia (id_arquitetura, id_tecnologia) VALUES (7, 2);
INSERT INTO Arquitetura_Tecnologia (id_arquitetura, id_tecnologia) VALUES (7, 5);
*/
-- Classificacao Arquietural
/*
INSERT INTO Classificacao_Arquitetural (id, id_sistema, id_arquitetura, id_nivel_aderencia, justificativa, responsavel_avaliacao, data_avaliacao)
    VALUES (1, 1, 1, 1, NULL, 'Jonas', CURRENT_TIMESTAMP);
INSERT INTO classificacao_Arquitetural (id, id_sistema, id_arquitetura, id_nivel_aderencia, justificativa, responsavel_avaliacao, data_avaliacao)
    VALUES (2, 2, 2, 2, 'Alguns módulos ainda não migrados', 'Jose', CURRENT_TIMESTAMP);
INSERT INTO classificacao_Arquitetural (id, id_sistema, id_arquitetura, id_nivel_aderencia, justificativa, responsavel_avaliacao, data_avaliacao)
    VALUES (3, 3, 3, 3, 'Arquitetura legada não aderente ao padrão atual', 'Maria', CURRENT_TIMESTAMP);
*/