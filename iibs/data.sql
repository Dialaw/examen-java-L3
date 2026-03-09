-- Insérer des départements
INSERT INTO Department (name, budget) VALUES ('Philo', 20000.00);
INSERT INTO Department (name, budget) VALUES ('Anglais', 20000.00);
INSERT INTO Department (name, budget) VALUES ('Mathématiques', 25000.00);

-- Insérer des services (après avoir les départements)
INSERT INTO Service (name, department_id, chief_id) VALUES ('Correcteur', 1, NULL);
INSERT INTO Service (name, department_id, chief_id) VALUES ('Traducteur', 2, NULL);
INSERT INTO Service (name, department_id, chief_id) VALUES ('Professeur', 3, NULL);

-- Insérer des employés (après avoir les services)
INSERT INTO Employee (registrationNumber, firstName, lastName, email, gender, salary, service_id, manager_id) VALUES ('001', 'Thioro', 'Dieng', 'diengthioro@gmail.com', 'F', 2000.00, 1, NULL);
INSERT INTO Employee (registrationNumber, firstName, lastName, email, gender, salary, service_id, manager_id) VALUES ('002', 'Jean', 'Dupont', 'jean.dupont@email.com', 'M', 2500.00, 1, 1);
INSERT INTO Employee (registrationNumber, firstName, lastName, email, gender, salary, service_id, manager_id) VALUES ('003', 'Marie', 'Martin', 'marie.martin@email.com', 'F', 2200.00, 2, NULL);
INSERT INTO Employee (registrationNumber, firstName, lastName, email, gender, salary, service_id, manager_id) VALUES ('004', 'Pierre', 'Durand', 'pierre.durand@email.com', 'M', 2800.00, 3, 3);

-- Mettre à jour les chefs de service (après avoir les employés)
UPDATE Service SET chief_id = 1 WHERE id = 1;
UPDATE Service SET chief_id = 3 WHERE id = 2;
UPDATE Service SET chief_id = 4 WHERE id = 3;

-- CONTRAINTE DE VALIDATION (à exécuter séparement si nécessaire)
-- ALTER TABLE Employee ADD CONSTRAINT chk_not_own_manager CHECK (id != manager_id);
-- ALTER TABLE Department ADD CONSTRAINT chk_budget_positive CHECK (budget > 0);
-- ALTER TABLE Employee ADD CONSTRAINT chk_salary_positive CHECK (salary > 0);