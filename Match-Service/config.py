import pymysql

DB_USER = "match_user"
DB_PASSWORD = "match_password"
DB_HOST = "localhost"
DB_PORT = 3306
DB_NAME = "match_service_db"


def init_database():
    try:
        connection = pymysql.connect(
            host=DB_HOST,
            user=DB_USER,
            password=DB_PASSWORD,
            port=DB_PORT,
            autocommit=True,
        )

        with connection.cursor() as cursor:
            cursor.execute(
                f"CREATE DATABASE IF NOT EXISTS {DB_NAME} "
                "CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"
            )

        print(f"Base '{DB_NAME}' vérifiée/créée.")
        connection.close()

    except Exception as e:
        print("Erreur création base :", e)
