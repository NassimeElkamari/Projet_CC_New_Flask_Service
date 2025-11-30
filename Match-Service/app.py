from flask import Flask
from flask_sqlalchemy import SQLAlchemy

from config import DB_USER, DB_PASSWORD, DB_HOST, DB_PORT, DB_NAME, init_database
from models.match import db, Match

from routes.match_routes import match_bp
from utils.eureka import register_to_eureka


app = Flask(__name__)

app.config["SQLALCHEMY_DATABASE_URI"] = (
    f"mysql+pymysql://{DB_USER}:{DB_PASSWORD}@{DB_HOST}:{DB_PORT}/{DB_NAME}"
)
app.config["SQLALCHEMY_TRACK_MODIFICATIONS"] = False

db.init_app(app)

# Blueprint
app.register_blueprint(match_bp)


if __name__ == "__main__":
    init_database()

    with app.app_context():
        db.create_all()

    register_to_eureka()

    app.run(port=5001, debug=True)
