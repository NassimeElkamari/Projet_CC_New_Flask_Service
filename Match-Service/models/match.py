from flask_sqlalchemy import SQLAlchemy

db = SQLAlchemy()


class Match(db.Model):
    __tablename__ = "matches"

    id = db.Column(db.Integer, primary_key=True)
    equipeAId = db.Column(db.Integer, nullable=False)
    equipeBId = db.Column(db.Integer, nullable=False)
    dateMatch = db.Column(db.String(50), nullable=False)
    scoreEquipeA = db.Column(db.Integer)
    scoreEquipeB = db.Column(db.Integer)
    stade = db.Column(db.String(100))
    ville = db.Column(db.String(100))

    def to_dict(self):
        return {
            "id": self.id,
            "equipeAId": self.equipeAId,
            "equipeBId": self.equipeBId,
            "dateMatch": self.dateMatch,
            "scoreEquipeA": self.scoreEquipeA,
            "scoreEquipeB": self.scoreEquipeB,
            "stade": self.stade,
            "ville": self.ville,
        }
