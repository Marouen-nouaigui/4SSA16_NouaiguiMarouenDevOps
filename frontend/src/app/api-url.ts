// Kubernetes serves the frontend on port 30080 and the API on 30081/api.
// Every other case (ng serve, Docker) uses the API on port 8089.
export const API_URL =
  window.location.port === '30080'
    ? 'http://localhost:30081/api'
    : 'http://localhost:8089';
// Pipeline test
// Pipeline test
