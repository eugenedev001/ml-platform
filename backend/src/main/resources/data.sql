-- Données de démonstration insérées automatiquement au démarrage (H2 en mémoire)

INSERT INTO dataset (nom, description, source, nombre_observations, format, date_ajout) VALUES
 ('MNIST', 'Chiffres manuscrits 28x28 en niveaux de gris', 'http://yann.lecun.com/exdb/mnist/', 70000, 'IMAGES', '2026-01-10'),
 ('IMDB Reviews', 'Critiques de films étiquetées positives/négatives', 'Kaggle', 50000, 'TEXTE', '2026-02-03'),
 ('Titanic', 'Passagers du Titanic avec survie ou non', 'Kaggle', 891, 'CSV', '2026-02-20'),
 ('COCO Detection', 'Images annotées pour la détection d''objets', 'cocodataset.org', 123287, 'IMAGES', '2026-03-05');

INSERT INTO modele_ml (nom, type, algorithme, version, date_creation) VALUES
 ('ClassifChiffres', 'CLASSIFICATION', 'CNN (LeNet-5)', '1.0.0', '2026-01-15'),
 ('AnalyseSentiment', 'CLASSIFICATION', 'LSTM', '2.1.0', '2026-02-10'),
 ('PredictionSurvie', 'CLASSIFICATION', 'Random Forest', '1.2.0', '2026-02-25'),
 ('SegmentationClients', 'CLUSTERING', 'K-Means', '1.0.0', '2026-03-01');

INSERT INTO experimentation (dataset_id, modele_id, accuracy, f1_score, duree_entrainement, date_execution) VALUES
 (1, 1, 0.98, 0.97, 45, '2026-01-20'),
 (2, 2, 0.87, 0.86, 120, '2026-02-15'),
 (3, 3, 0.81, 0.78, 5, '2026-03-01'),
 (1, 1, 0.99, 0.98, 60, '2026-03-10');
