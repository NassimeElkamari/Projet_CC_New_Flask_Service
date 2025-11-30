import requests

GATEWAY_URL = "http://localhost:8888"
EQUIPE_SERVICE_NAME = "EQUIPESERVICE"


def check_equipe_exists(equipe_id):
    try:
        url = f"{GATEWAY_URL}/{EQUIPE_SERVICE_NAME}/v1/equipes"
        resp = requests.get(url)

        if resp.status_code != 200:
            return False

        for eq in resp.json():
            if eq.get("id") == equipe_id:
                return True

        return False

    except Exception:
        return False
