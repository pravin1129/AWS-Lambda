import json
import os
import urllib3

http = urllib3.PoolManager()

API_URL = os.environ["SPRING_BOOT_API"]

def lambda_handler(event, context):
    print('triggered')
    body = {
        "message": "Triggered from Lambda"
    }

    response = http.request(
        "POST",
        API_URL,
        body=json.dumps(body),
        headers={
            "Content-Type": "application/json"
        }
    )

    return {
        "statusCode": response.status,
        "body": response.data.decode("utf-8")
    }