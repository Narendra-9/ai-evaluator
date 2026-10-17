# AI Evaluator frontend

This is the React and Vite frontend for AI Evaluator. See the [project README](../README.md) for database and API setup.

```powershell
Copy-Item '.env.example' '.env'
npm ci
npm run dev
```

The `.env` file sets `VITE_API_BASE_URL` to the local API at `http://localhost:8085/api`. Do not put secrets in variables prefixed `VITE_`; Vite makes those values available to browser code.

Run `npm run build` to generate a production bundle.
