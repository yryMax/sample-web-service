from flask import Flask, request, jsonify
from llm import get_feature

from flask import Flask, request, jsonify
from flask_cors import CORS  # 导入 CORS

app = Flask(__name__)
CORS(app, resources={r"/api/*": {"origins": "http://localhost:8080"}})  # 允许来自8080的请求

@app.route('/api/llmAssist', methods=['POST'])
def receive():
    data = request.get_json()    
    print(data)
    return get_feature(data=data)

if __name__ == '__main__':
    app.run(port=8082)
