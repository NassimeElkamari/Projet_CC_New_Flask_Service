📘 Match-Service (Flask + MySQL + Spring Cloud Integration)

Match-Service est un microservice développé en Python Flask, destiné à gérer les rencontres de football entre équipes.
Il s’intègre parfaitement dans une architecture microservices basée sur Spring Cloud :

🔗 Exchange data with Equipe-Service via API Gateway

📡 Automatic registration in Eureka Discovery Server

🛣 Fully routed through Spring Cloud Gateway

🗄 Persistent storage using MySQL

⚙️ Uses SQLAlchemy ORM

Ce service montre comment une architecture polyglotte (Java + Python) peut fonctionner harmonieusement.

🚀 Fonctionnalités

➕ Créer un match

📄 Récupérer la liste des matchs

🔍 Récupérer un match par ID

✏️ Modifier un match

❌ Supprimer un match

🔎 Lister les matchs d’une équipe

🟢 Lister les matchs joués

🟡 Lister les matchs à venir

🔁 Vérification automatique que les équipes existent (via Equipe-Service → Gateway)

🌐 Enregistrement automatique dans Eureka Discovery Service

🏗 Architecture
+-----------------------+
|   CLIENT / POSTMAN    |
+-----------+-----------+
|
v
+------------+------------+
|   Spring Cloud Gateway  |
+------------+------------+
|
+-----------------+-------------------+
|                                     |
v                                     v
+------+----------+              +------------+----------------+
| EQUIPE-SERVICE  |              | MATCH-SERVICE (Flask + Py) |
| (Spring Boot)   |              | + MySQL                    |
+-----------------+              +-----------------------------+
^                                    |
|                                    v
+----------- Eureka Discovery --------+

📦 Technologies utilisées

Python 3.10+

Flask

Flask SQLAlchemy

MySQL / MariaDB

PyMySQL

Requests (HTTP client)

Spring Cloud Gateway

Eureka Discovery Server

SQLAlchemy ORM

📁 Structure du projet
match-service/
│
├── app.py                # Code principal du microservice
├── requirements.txt      # Dépendances
├── README.md             # Documentation (ce fichier)
└── venv/                 # Environnement virtuel Python

⚙️ Prérequis

Avant de lancer ce microservice, assure-toi d’avoir :

Python 3.10 ou supérieur

MySQL installé et accessible

Eureka Discovery Server actif

Spring Cloud Gateway actif

Equipe-Service en fonctionnement (ou rendu disponible)

🗄 Configuration de la base MySQL

Créer la base :

CREATE DATABASE match_service_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE USER 'match_user'@'localhost' IDENTIFIED BY 'match_password';

GRANT ALL PRIVILEGES ON match_service_db.* TO 'match_user'@'localhost';
FLUSH PRIVILEGES;


(Les identifiants peuvent être changés dans app.py.)

🔧 Installation & Lancement
1️⃣ Cloner le projet
git clone <URL>
cd match-service

2️⃣ Créer un environnement virtuel
python -m venv venv
source venv/bin/activate          # Mac/Linux
venv\Scripts\activate             # Windows

3️⃣ Installer les dépendances
pip install -r requirements.txt

4️⃣ Lancer le service
python app.py


Le service sera disponible sur :

http://localhost:5001

🔗 Intégration avec Eureka

Le microservice s’enregistre automatiquement auprès de :

http://localhost:8761/eureka


Il apparaîtra sous le nom :

MATCH-SERVICE

🛣 Utilisation via Spring Cloud Gateway

Une fois le Gateway lancé, Match-Service est accessible via :

http://localhost:8888/MATCH-SERVICE/...


Exemples :

GET http://localhost:8888/MATCH-SERVICE/matches

POST http://localhost:8888/MATCH-SERVICE/matches

🧪 API Endpoints
Méthode	Endpoint	Description
GET	/matches	Récupérer tous les matchs
GET	/matches/{id}	Récupérer un match
POST	/matches	Créer un match
PUT	/matches/{id}	Modifier un match
DELETE	/matches/{id}	Supprimer un match
GET	/equipes/{id}/matches	Matches d’une équipe
GET	/matches/played	Matchs joués
GET	/matches/upcoming	Matchs à venir
GET	/health	Statut du service
📤 Exemple : création d’un match
{
"equipeAId": 1,
"equipeBId": 2,
"dateMatch": "2025-04-15T18:00:00",
"scoreEquipeA": null,
"scoreEquipeB": null,
"stade": "Stade Ibn Batouta",
"ville": "Tanger"
}

🔍 Validation d’équipe (inter-microservices)

Avant l’enregistrement, Match-Service appelle via Gateway :

GET http://localhost:8888/EQUIPE-SERVICE/v1/equipes


Si l’équipe n’existe pas → le service renvoie une erreur HTTP 400.