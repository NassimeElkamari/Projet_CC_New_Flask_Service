import socket
import requests

EUREKA_SERVER_URL = "http://localhost:8761/eureka"
APP_NAME = "MATCH-SERVICE"
INSTANCE_PORT = 5001

HOSTNAME = socket.gethostname()
IP_ADDRESS = socket.gethostbyname(HOSTNAME)

def register_to_eureka():
    instance_id = f"{APP_NAME}:{IP_ADDRESS}:{INSTANCE_PORT}"

    payload = {
        "instance": {
            "instanceId": instance_id,
            "hostName": HOSTNAME,
            "app": APP_NAME,
            "ipAddr": IP_ADDRESS,
            "status": "UP",
            "port": {
                "$": INSTANCE_PORT,
                "@enabled": "true"
            },
            "vipAddress": APP_NAME,
            "secureVipAddress": APP_NAME,
            "healthCheckUrl": f"http://{IP_ADDRESS}:{INSTANCE_PORT}/health",
            "statusPageUrl": f"http://{IP_ADDRESS}:{INSTANCE_PORT}",
            "homePageUrl": f"http://{IP_ADDRESS}:{INSTANCE_PORT}",
            "dataCenterInfo": {
                "@class": "com.netflix.appinfo.InstanceInfo$DefaultDataCenterInfo",
                "name": "MyOwn"
            }
        }
    }

    url = f"{EUREKA_SERVER_URL}/apps/{APP_NAME}"
    headers = {"Content-Type": "application/json"}

    print(f"Registering to Eureka at {url} with instanceId={instance_id}")
    response = requests.post(url, json=payload, headers=headers)

    print("Eureka response status:", response.status_code)
    if not (200 <= response.status_code < 300):
        print("Eureka response body:", response.text)
