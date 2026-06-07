-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1
-- Généré le : mar. 13 jan. 2026 à 00:27
-- Version du serveur : 10.4.32-MariaDB
-- Version de PHP : 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `bibliotheque`
--

-- --------------------------------------------------------

--
-- Structure de la table `authentification`
--

CREATE TABLE `authentification` (
  `id_auth` int(11) NOT NULL,
  `nom_prenom` varchar(100) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `matricule` varchar(50) DEFAULT NULL,
  `mot_de_passe` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `authentification`
--

INSERT INTO `authentification` (`id_auth`, `nom_prenom`, `email`, `matricule`, `mot_de_passe`) VALUES
(1, 'ndiaye', 'ndiaye', '1234', 'ndhdjek'),
(2, 'youssoupha', 'mbaye@gmail.com', '12345', 'mbaye'),
(3, 'Marie', 'Marie@gmail.com', '098', '123');

-- --------------------------------------------------------

--
-- Structure de la table `emprunts`
--

CREATE TABLE `emprunts` (
  `id_emprunt` int(11) NOT NULL,
  `id_utilisateur` int(11) DEFAULT NULL,
  `id_livre` int(11) DEFAULT NULL,
  `date_emprunt` date NOT NULL,
  `date_retour_prevue` date NOT NULL,
  `date_retour_effective` date DEFAULT NULL,
  `penalite` decimal(10,2) DEFAULT 0.00
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `emprunts`
--

INSERT INTO `emprunts` (`id_emprunt`, `id_utilisateur`, `id_livre`, `date_emprunt`, `date_retour_prevue`, `date_retour_effective`, `penalite`) VALUES
(1, 1, 1, '2026-01-04', '2026-01-19', '2026-01-12', 0.00),
(2, 1, 3, '2026-01-04', '2026-01-19', NULL, 0.00),
(3, 1, 4, '2026-01-04', '2026-01-19', NULL, 0.00),
(4, 3, 1, '2026-01-04', '2026-01-19', NULL, 0.00),
(5, 3, 1, '2026-01-05', '2026-01-20', NULL, 0.00),
(19, 3, 1, '2026-01-11', '2026-01-26', NULL, 0.00),
(20, 9, 3, '2026-01-11', '2026-01-26', NULL, 0.00),
(21, 9, 2, '2026-01-11', '2026-01-26', NULL, 0.00),
(22, 17, 27, '2026-01-12', '2026-01-27', NULL, 0.00);

-- --------------------------------------------------------

--
-- Structure de la table `livres`
--

CREATE TABLE `livres` (
  `id_livre` int(11) NOT NULL,
  `titre` varchar(100) NOT NULL,
  `auteur` varchar(100) DEFAULT NULL,
  `isbn` varchar(30) NOT NULL,
  `quantite_totale` int(11) NOT NULL,
  `quantite_disponible` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `livres`
--

INSERT INTO `livres` (`id_livre`, `titre`, `auteur`, `isbn`, `quantite_totale`, `quantite_disponible`) VALUES
(1, 'Le Petit Prince', 'Antoine de Saint-Exupéry', '978-2-07-061275-8', 9, 4),
(2, '1984', 'George Orwell', '978-0-452-28423-4', 3, 2),
(3, 'L\'Étranger', 'Albert Camus', '978-2-07-036002-4', 4, 2),
(4, 'Harry Potter à l\'école des sorciers', 'J.K. Rowling', '978-2-07-054120-6', 6, 5),
(5, 'Sapiens', 'Yuval Noah Harari', '978-0-062-31609-7', 2, 2),
(6, 'Les Misérables', 'Victor Hugo', '978-2-253-09633-4', 3, 3),
(7, 'Le Seigneur des Anneaux', 'J.R.R. Tolkien', '978-2-266-15410-7', 4, 4),
(8, 'Une si longue lettre', 'Mariama Bâ', '978-2-290-33801-5', 5, 5),
(9, 'L\'Aventure ambiguë', 'Cheikh Hamidou Kane', '978-2-264-00018-9', 3, 3),
(10, 'Clean Code', 'Robert C. Martin', '978-0-132-35088-4', 2, 2),
(11, 'Le Comte de Monte-Cristo', 'Alexandre Dumas', '978-2-253-09811-6', 4, 4),
(12, 'Madame Bovary', 'Gustave Flaubert', '978-2-253-08231-3', 3, 3),
(13, 'Candide', 'Voltaire', '978-2-253-00352-3', 5, 5),
(14, 'Germinal', 'Émile Zola', '978-2-253-00429-2', 3, 3),
(15, 'Le Rouge et le Noir', 'Stendhal', '978-2-253-09829-1', 2, 2),
(16, 'To Kill a Mockingbird', 'Harper Lee', '978-0-061-12008-4', 4, 4),
(17, 'Pride and Prejudice', 'Jane Austen', '978-0-141-43951-8', 3, 3),
(18, 'The Great Gatsby', 'F. Scott Fitzgerald', '978-0-743-27356-5', 5, 5),
(19, 'Animal Farm', 'George Orwell', '978-0-452-28424-1', 4, 4),
(20, 'Lord of the Flies', 'William Golding', '978-0-399-50148-7', 3, 3),
(21, 'Things Fall Apart', 'Chinua Achebe', '978-0-385-47454-2', 4, 4),
(22, 'So Long a Letter', 'Mariama Bâ', '978-0-435-90989-2', 3, 3),
(23, 'Purple Hibiscus', 'Chimamanda Ngozi Adichie', '978-1-616-20220-5', 5, 5),
(24, 'Half of a Yellow Sun', 'Chimamanda Ngozi Adichie', '978-0-007-20028-3', 4, 4),
(25, 'Americanah', 'Chimamanda Ngozi Adichie', '978-0-307-45591-7', 6, 6),
(26, 'Les Soleils des indépendances', 'Ahmadou Kourouma', '978-2-020-02306-8', 3, 3),
(27, 'Allah n\'est pas obligé', 'Ahmadou Kourouma', '978-2-020-37731-4', 4, 3),
(28, 'Dune', 'Frank Herbert', '978-0-441-17271-9', 5, 5),
(29, 'Foundation', 'Isaac Asimov', '978-0-553-29335-1', 3, 3),
(30, 'Neuromancer', 'William Gibson', '978-0-441-56956-9', 2, 2),
(31, 'The Hitchhiker\'s Guide to the Galaxy', 'Douglas Adams', '978-0-345-39180-3', 4, 4),
(32, 'Ender\'s Game', 'Orson Scott Card', '978-0-812-55070-6', 3, 3),
(33, 'Atomic Habits', 'James Clear', '978-0-735-21129-2', 7, 7),
(34, 'The Lean Startup', 'Eric Ries', '978-0-307-88791-7', 4, 4),
(35, 'Thinking, Fast and Slow', 'Daniel Kahneman', '978-0-374-53355-7', 3, 3),
(36, 'The Pragmatic Programmer', 'Andrew Hunt', '978-0-135-95705-9', 5, 3),
(37, 'Design Patterns', 'Gang of Four', '978-0-201-63361-0', 3, 3),
(38, 'Introduction to Algorithms', 'Cormen, Leiserson', '978-0-262-03384-8', 4, 4),
(39, 'You Don\'t Know JS', 'Kyle Simpson', '978-1-491-92415-4', 6, 6),
(40, 'Eloquent JavaScript', 'Marijn Haverbeke', '978-1-593-27950-3', 5, 5);

-- --------------------------------------------------------

--
-- Structure de la table `utilisateurs`
--

CREATE TABLE `utilisateurs` (
  `id_utilisateur` int(11) NOT NULL,
  `nom` varchar(50) DEFAULT NULL,
  `prenom` varchar(50) DEFAULT NULL,
  `matricule` varchar(20) NOT NULL,
  `type_utilisateur` enum('ETUDIANT','ENSEIGNANT') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `utilisateurs`
--

INSERT INTO `utilisateurs` (`id_utilisateur`, `nom`, `prenom`, `matricule`, `type_utilisateur`) VALUES
(1, 'ndiaye', 'mbaye', '1234', 'ENSEIGNANT'),
(3, 'ndiaye', 'mbaye', 'you', 'ETUDIANT'),
(5, 'ndiaye', 'mbaye', 'you2', 'ETUDIANT'),
(9, 'ndiaye', 'mbaye', 'you4', 'ETUDIANT'),
(13, 'ndiaye', 'mbaye', '12345', 'ENSEIGNANT'),
(17, 'mbaye', 'youssou', '23412', 'ENSEIGNANT'),
(18, 'mbodji', 'Marie', '456', 'ENSEIGNANT');

--
-- Index pour les tables déchargées
--

--
-- Index pour la table `authentification`
--
ALTER TABLE `authentification`
  ADD PRIMARY KEY (`id_auth`),
  ADD UNIQUE KEY `matricule` (`matricule`);

--
-- Index pour la table `emprunts`
--
ALTER TABLE `emprunts`
  ADD PRIMARY KEY (`id_emprunt`),
  ADD KEY `id_utilisateur` (`id_utilisateur`),
  ADD KEY `id_livre` (`id_livre`);

--
-- Index pour la table `livres`
--
ALTER TABLE `livres`
  ADD PRIMARY KEY (`id_livre`),
  ADD UNIQUE KEY `isbn` (`isbn`);

--
-- Index pour la table `utilisateurs`
--
ALTER TABLE `utilisateurs`
  ADD PRIMARY KEY (`id_utilisateur`),
  ADD UNIQUE KEY `matricule` (`matricule`);

--
-- AUTO_INCREMENT pour les tables déchargées
--

--
-- AUTO_INCREMENT pour la table `authentification`
--
ALTER TABLE `authentification`
  MODIFY `id_auth` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT pour la table `emprunts`
--
ALTER TABLE `emprunts`
  MODIFY `id_emprunt` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=23;

--
-- AUTO_INCREMENT pour la table `livres`
--
ALTER TABLE `livres`
  MODIFY `id_livre` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=43;

--
-- AUTO_INCREMENT pour la table `utilisateurs`
--
ALTER TABLE `utilisateurs`
  MODIFY `id_utilisateur` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=19;

--
-- Contraintes pour les tables déchargées
--

--
-- Contraintes pour la table `emprunts`
--
ALTER TABLE `emprunts`
  ADD CONSTRAINT `emprunts_ibfk_1` FOREIGN KEY (`id_utilisateur`) REFERENCES `utilisateurs` (`id_utilisateur`),
  ADD CONSTRAINT `emprunts_ibfk_2` FOREIGN KEY (`id_livre`) REFERENCES `livres` (`id_livre`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
