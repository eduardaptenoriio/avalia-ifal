-- Estrutura do banco do AvaliaIFAL (sem dados pessoais)
CREATE DATABASE IF NOT EXISTS avalia_ifal_demo CHARACTER SET utf8mb4;
USE avalia_ifal_demo;

CREATE TABLE `avaliacao` (
  `id` int(11) NOT NULL,
  `titulo` varchar(150) NOT NULL,
  `id_disciplina` int(11) NOT NULL,
  `id_turma` int(11) NOT NULL,
  `id_professor` int(11) NOT NULL,
  `data_inicio` datetime NOT NULL,
  `data_fim` datetime NOT NULL,
  `ativo` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE `avaliacao_questao` (
  `id_avaliacao` int(11) NOT NULL,
  `id_questao` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE `disciplina` (
  `id` int(11) NOT NULL,
  `codigo` varchar(6) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `carga_horaria` int(11) NOT NULL,
  `ativo` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE `estudante` (
  `id` int(11) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `matricula` varchar(8) NOT NULL,
  `senha` varchar(100) NOT NULL,
  `ativo` tinyint(1) DEFAULT 1,
  `turma` varchar(50) DEFAULT NULL,
  `cpf` varchar(14) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE `professor` (
  `id` int(11) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `siape` varchar(8) NOT NULL,
  `senha` varchar(100) NOT NULL,
  `ativo` tinyint(1) DEFAULT 1,
  `cpf` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE `professor_disciplina` (
  `id_professor` int(11) NOT NULL,
  `id_disciplina` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE `questao` (
  `id` int(11) NOT NULL,
  `enunciado` text NOT NULL,
  `alternativa_a` text NOT NULL,
  `alternativa_b` text NOT NULL,
  `alternativa_c` text NOT NULL,
  `alternativa_d` text NOT NULL,
  `alternativa_e` text NOT NULL,
  `resposta_correta` varchar(5) NOT NULL,
  `professor` varchar(100) DEFAULT NULL,
  `disciplina` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE `resultado` (
  `id` int(11) NOT NULL,
  `id_avaliacao` int(11) NOT NULL,
  `id_estudante` int(11) NOT NULL,
  `acertos` int(11) NOT NULL,
  `total_questoes` int(11) NOT NULL,
  `data_realizacao` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE `turma` (
  `id` int(11) NOT NULL,
  `nome` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

ALTER TABLE `avaliacao`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idx_avaliacao_turma` (`id_turma`),
  ADD KEY `idx_avaliacao_professor` (`id_professor`),
  ADD KEY `idx_avaliacao_disciplina` (`id_disciplina`);

ALTER TABLE `avaliacao_questao`
  ADD PRIMARY KEY (`id_avaliacao`,`id_questao`),
  ADD KEY `id_questao` (`id_questao`);

ALTER TABLE `disciplina`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `codigo` (`codigo`);

ALTER TABLE `estudante`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `matricula` (`matricula`),
  ADD UNIQUE KEY `uk_cpf` (`cpf`);

ALTER TABLE `professor`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `siape` (`siape`),
  ADD UNIQUE KEY `uk_cpf` (`cpf`);

ALTER TABLE `professor_disciplina`
  ADD PRIMARY KEY (`id_professor`,`id_disciplina`),
  ADD KEY `id_disciplina` (`id_disciplina`);

ALTER TABLE `questao`
  ADD PRIMARY KEY (`id`);

ALTER TABLE `resultado`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `uk_resultado_aluno_avaliacao` (`id_avaliacao`,`id_estudante`),
  ADD KEY `id_estudante` (`id_estudante`);

ALTER TABLE `turma`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `nome` (`nome`);

ALTER TABLE `avaliacao`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

ALTER TABLE `disciplina`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

ALTER TABLE `estudante`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

ALTER TABLE `professor`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

ALTER TABLE `questao`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

ALTER TABLE `resultado`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

ALTER TABLE `turma`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

ALTER TABLE `avaliacao`
  ADD CONSTRAINT `avaliacao_ibfk_1` FOREIGN KEY (`id_disciplina`) REFERENCES `disciplina` (`id`),
  ADD CONSTRAINT `avaliacao_ibfk_2` FOREIGN KEY (`id_turma`) REFERENCES `turma` (`id`),
  ADD CONSTRAINT `avaliacao_ibfk_3` FOREIGN KEY (`id_professor`) REFERENCES `professor` (`id`);

ALTER TABLE `avaliacao_questao`
  ADD CONSTRAINT `avaliacao_questao_ibfk_1` FOREIGN KEY (`id_avaliacao`) REFERENCES `avaliacao` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `avaliacao_questao_ibfk_2` FOREIGN KEY (`id_questao`) REFERENCES `questao` (`id`);

ALTER TABLE `professor_disciplina`
  ADD CONSTRAINT `professor_disciplina_ibfk_1` FOREIGN KEY (`id_professor`) REFERENCES `professor` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `professor_disciplina_ibfk_2` FOREIGN KEY (`id_disciplina`) REFERENCES `disciplina` (`id`) ON DELETE CASCADE;

ALTER TABLE `resultado`
  ADD CONSTRAINT `resultado_ibfk_1` FOREIGN KEY (`id_avaliacao`) REFERENCES `avaliacao` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `resultado_ibfk_2` FOREIGN KEY (`id_estudante`) REFERENCES `estudante` (`id`) ON DELETE CASCADE;

-- Turmas
INSERT INTO `turma` (`id`, `nome`) VALUES
(4, '1A-DS'),
(2, '2A-DS'),
(1, '2B-DS'),
(3, '3A-DS'),
(5, '3B-GT');
