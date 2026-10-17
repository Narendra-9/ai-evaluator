# AI Evaluator

AI Evaluator is a web application for reviewing coding task submissions against a defined rubric. Managers create tasks with scoring criteria. Employees upload their work as a ZIP file and receive a score and feedback generated with the OpenAI API. Both sides can review the resulting reports in the web app.

## What the project does

- **Task creation:** Managers define a task, due date, reference summary, and rubric items with maximum scores.
- **Submission and evaluation:** Employees view tasks and upload a ZIP of their code. The API reads supported source files, summarizes them in chunks, and evaluates the summaries against the task rubric.
- **Results:** The application stores an overall score, AI feedback, and a score and comment for each criterion. Employees can view their results; managers can review results by task.
- **Role-based screens:** The frontend provides separate views for `USER` and `MANAGER` accounts.

The evaluation currently reads `.java`, `.js`, `.jsx`, `.sql`, and `.py` files from uploaded ZIP archives. AI-generated scores and feedback should be reviewed by a person before they are used for consequential decisions.

## How it works

1. A manager creates a task and its scoring rubric.
2. An employee opens the task and uploads a ZIP file containing their solution.
3. The Spring Boot API extracts supported files and sends code summaries and rubric context to OpenAI.
4. The API saves the overall evaluation and criterion scores in PostgreSQL.
5. The employee and manager view the stored results in the React app.

## Technology

| Layer | Technology |
| --- | --- |
| Frontend | React 19, Vite, React Router, Bootstrap |
| API | Java 17, Spring Boot 3, Spring WebFlux |
| Data | PostgreSQL, Spring Data R2DBC, Flyway |
| Evaluation | OpenAI API |

## Repository layout

```text
AIE Web/   # React frontend
AIE Api/   # Spring Boot API and database migrations
```

## Run locally

You need Java 17, Node.js with npm, PostgreSQL, and an OpenAI API key. The sample backend configuration expects a PostgreSQL database named `AIE` and a schema named `development` on `localhost:5432`. Create both before starting the API. Adjust the sample configuration if your database uses different connection details.

In a PowerShell terminal, copy the backend configuration template, set your credentials, and start the API:

```powershell
cd 'AIE Api'
Copy-Item 'src/main/resources/application-local.properties.example' 'src/main/resources/application-local.properties'
$env:DB_PASSWORD = '<your-postgres-password>'
$env:OPENAI_API_KEY = '<your-api-key>'
.\mvnw.cmd spring-boot:run
```

The API runs at `http://localhost:8085` and uses the `local` Spring profile by default. It reads the OpenAI key from `OPENAI_API_KEY` and the sample database password from `DB_PASSWORD`. The actual local properties file is ignored by Git.

In a second terminal, start the frontend:

```powershell
cd 'AIE Web'
Copy-Item '.env.example' '.env'
npm ci
npm run dev
```

Open the URL printed by Vite. The frontend's `.env` points `VITE_API_BASE_URL` to `http://localhost:8085/api`. Run `npm run build` in `AIE Web` to create a production frontend bundle.

## Main API routes

| Method | Route | Purpose |
| --- | --- | --- |
| `POST` | `/api/user/login` | Sign in |
| `GET`, `POST` | `/api/tasks` | List or create tasks |
| `GET` | `/api/tasks/{taskId}` | Get a task and its rubric |
| `GET` | `/api/tasks/employee/{employeeId}` | List an employee's tasks |
| `POST` | `/api/evaluate/upload` | Upload a submission for evaluation |
| `GET` | `/api/evaluations/employee/{employeeId}` | View employee results |
| `GET` | `/api/evaluations/task/{taskId}` | View results for a task |
| `GET` | `/api/evaluations/{id}/withCriteria` | View a result with criterion scores |

## Credential handling

Keep OpenAI keys on the backend in `OPENAI_API_KEY`. Do not commit keys or passwords to source control or add them to frontend variables prefixed `VITE_`, because those values are included in browser code. If a key has been committed or shared, revoke it and use a new one.
