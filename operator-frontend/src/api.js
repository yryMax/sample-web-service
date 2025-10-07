// src/api.js
const API_URL = 'http://localhost:8081/api';

export const uploadPrisonInfo = (prisonData) => {
  console.log(prisonData);
  return fetch(`${API_URL}/prison/upload`, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json'
    },
    body: JSON.stringify(prisonData)
  });
};

const API_AE_URL = 'http://localhost:8082/api'
export const uploadPrisonDescription = (prisonDescription) => {
    console.log(prisonDescription);
    return fetch(`${API_AE_URL}/llmAssist`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(prisonDescription)
    });
}