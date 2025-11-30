from flask import Blueprint, request, jsonify, make_response
from models.match import Match, db
from sqlalchemy import or_
from services.equipe_service import check_equipe_exists

match_bp = Blueprint("match_bp", __name__)


@match_bp.route("/matches", methods=["GET"])
def get_matches():
    """Retourne la liste de tous les matchs."""
    matches = Match.query.all()
    return jsonify([m.to_dict() for m in matches])


@match_bp.route("/matches/<int:match_id>", methods=["GET"])
def get_match_by_id(match_id):
    """Retourne un match par son id."""
    match = Match.query.get(match_id)
    if not match:
        return make_response(jsonify({"message": "Match non trouvé"}), 404)
    return jsonify(match.to_dict())


@match_bp.route("/matches", methods=["POST"])
def create_match():
    """Crée un nouveau match."""
    data = request.get_json()

    if not data:
        return make_response(jsonify({"message": "Corps de requête manquant ou invalide"}), 400)

    # Champs obligatoires
    required_fields = ["equipeAId", "equipeBId", "dateMatch"]
    missing = [field for field in required_fields if field not in data]

    if missing:
        return make_response(
            jsonify({"message": f"Champs manquants : {', '.join(missing)}"}),
            400
        )

    equipeA_id = data["equipeAId"]
    equipeB_id = data["equipeBId"]

    # empêcher equipeAId == equipeBId
    if equipeA_id == equipeB_id:
        return make_response(
            jsonify({"message": "Les deux équipes doivent être différentes"}),
            400
        )

    # 🔎 Vérifier que les équipes existent via Equipe-Service (via Gateway)
    if not check_equipe_exists(equipeA_id):
        return make_response(
            jsonify({"message": f"EquipeA avec id {equipeA_id} n'existe pas"}),
            400
        )

    if not check_equipe_exists(equipeB_id):
        return make_response(
            jsonify({"message": f"EquipeB avec id {equipeB_id} n'existe pas"}),
            400
        )

    # Si tout est bon, on enregistre le match en BD
    new_match = Match(
        equipeAId=equipeA_id,
        equipeBId=equipeB_id,
        dateMatch=data["dateMatch"],
        scoreEquipeA=data.get("scoreEquipeA"),
        scoreEquipeB=data.get("scoreEquipeB"),
        stade=data.get("stade"),
        ville=data.get("ville")
    )

    db.session.add(new_match)
    db.session.commit()

    return make_response(jsonify(new_match.to_dict()), 201)




@match_bp.route("/matches/<int:match_id>", methods=["PUT"])
def update_match(match_id):
    """Met à jour un match existant."""
    match = Match.query.get(match_id)
    if not match:
        return make_response(jsonify({"message": "Match non trouvé"}), 404)

    data = request.get_json()

    if not data:
        return make_response(jsonify({"message": "Corps de requête manquant ou invalide"}), 400)

    # Mise à jour des champs s'ils sont présents
    if "equipeAId" in data:
        match.equipeAId = data["equipeAId"]
    if "equipeBId" in data:
        match.equipeBId = data["equipeBId"]
    if "dateMatch" in data:
        match.dateMatch = data["dateMatch"]
    if "scoreEquipeA" in data:
        match.scoreEquipeA = data["scoreEquipeA"]
    if "scoreEquipeB" in data:
        match.scoreEquipeB = data["scoreEquipeB"]
    if "stade" in data:
        match.stade = data["stade"]
    if "ville" in data:
        match.ville = data["ville"]

    # Re-valider que les équipes sont différentes
    if match.equipeAId == match.equipeBId:
        return make_response(
            jsonify({"message": "Les deux équipes doivent être différentes"}),
            400
        )

    db.session.commit()

    return jsonify(match.to_dict())


@match_bp.route("/matches/<int:match_id>", methods=["DELETE"])
def delete_match(match_id):
    """Supprime un match."""
    match = Match.query.get(match_id)
    if not match:
        return make_response(jsonify({"message": "Match non trouvé"}), 404)

    db.session.delete(match)
    db.session.commit()

    return make_response(jsonify({"message": "Match supprimé avec succès"}), 200)


@match_bp.route("/health", methods=["GET"])
def health():
    return jsonify({"status": "UP"})


# ================== ENDPOINTS BONUS ==================

@match_bp.route("/equipes/<int:equipe_id>/matches", methods=["GET"])
def get_matches_by_team(equipe_id):
    """Retourne tous les matchs où l'équipe donnée participe (A ou B)."""
    matches = Match.query.filter(
        or_(Match.equipeAId == equipe_id, Match.equipeBId == equipe_id)
    ).all()
    return jsonify([m.to_dict() for m in matches])


@match_bp.route("/matches/played", methods=["GET"])
def get_played_matches():
    """Retourne les matchs déjà joués (les deux scores non nuls)."""
    matches = Match.query.filter(
        Match.scoreEquipeA.isnot(None),
        Match.scoreEquipeB.isnot(None)
    ).all()
    return jsonify([m.to_dict() for m in matches])


@match_bp.route("/matches/upcoming", methods=["GET"])
def get_upcoming_matches():
    """Retourne les matchs dont les scores ne sont pas encore renseignés."""
    matches = Match.query.filter(
        Match.scoreEquipeA.is_(None),
        Match.scoreEquipeB.is_(None)
    ).all()
    return jsonify([m.to_dict() for m in matches])
