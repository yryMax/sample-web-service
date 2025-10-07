import requests
import json
import copy
import re

api_key = 'sk-Cnm3kxPihOOlsABfJPId7ZwpjKeZKqwf7HZzxdHloRkf7zrf'
url = 'https://api.chatanywhere.tech/v1/chat/completions'

headers = {
    'Authorization': f'Bearer {api_key}',
    'Content-Type': 'application/json',
}


f_data = {
    'model': 'gpt-4o-mini',
    'messages': [
        {'role': 'system', 'content': 'You are a helpful assistant.'},
        {'role': 'user', 'content': """
    Please help me extract the key information and fill in the following json, Remove comments!!!!!:
'''
{
    "name": "",
    "coordinates": "",
    "genderRestriction": "", // Male | Female | No Restriction
    "securityLevel": "",  // Low | Medium | High
    "customized features" : {   } // you can add features like above here 
}
'''
article is here:
"""}
    ],
    'max_tokens': 500
}

def get_feature(data):
    sent_data = copy.deepcopy(f_data)
    sent_data['messages'][1]['content'] += data["description"]

    response = requests.post(url, headers=headers, data=json.dumps(sent_data))
    response_data = response.json()
    response_text = response_data['choices'][0]['message']['content']

    r_pattern = re.compile(r'```json\s*([\s\S]*?)```')
    feature = r_pattern.findall(response_text)[0]
    return json.loads(feature)