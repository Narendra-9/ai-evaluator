# AI Evaluator

**Reviews a whole coding project against your own rubric, and explains every mark.**

🏆 Second place, regional Speed Coding Challenge, 2025

`LLM as a judge` · `GPT-4` · `GPT-3.5` · `Java` · `Spring WebFlux` · `React` · `PostgreSQL`

---

## The problem

Reviewing code by hand is slow, and it isn't always fair. Marking a batch of coding assignments can take days, and two reviewers can score the same work differently. People wait for feedback, then can't always see why they got the mark.

## The solution

AI Evaluator is a reviewer that follows **the manager's standards, not its own**.

The manager sets the task, the rubric and what good work looks like. People upload their project as a ZIP file. The AI scores it on each point of that rubric and gives a reason for each score, turning days of marking into minutes.

| For managers and trainers | For the people being reviewed |
| --- | --- |
| Set a task, a due date and a rubric | See assigned tasks in one place |
| Describe what good work looks like | Upload a whole project at once |
| See everyone's results for a task | Get a score, a reason for each mark, and overall feedback |

## How it works

The hard part was size. GPT-3.5 and GPT-4 could read only a limited amount at a time, so sending a whole project and asking for a score wasn't an option. The work is split into two stages: **read everything first, then judge the whole picture.**

```mermaid
flowchart TD
    A[Project ZIP] --> B[Pick out the code and<br/>split it into small parts]
    B --> C[GPT-3.5 reads all parts in parallel<br/>and takes notes, without scoring]
    R[Task, rubric and<br/>what good work looks like] --> D
    C --> D[GPT-4 judges the whole project]
    D --> E[Report with a score and<br/>a reason for each criterion]
```

It reads Java, JavaScript, React, SQL and Python files.

### What a review looks like

An illustration, using the rubric from the sample task "Online Exam Portal":

| Criterion | Score | Why |
| --- | --- | --- |
| Exam Functionality | 9 / 10 | Students can start and submit an exam, and see their result straight away. |
| Score Handling | 8 / 10 | Scores are calculated on the server and saved. Unanswered questions aren't handled. |
| Security & Validation | 4 / 10 | Input is checked, but a student can open another student's result. |

## Engineering decisions

**The right model for each job.** Reading is simple and there is a lot of it, so the lighter GPT-3.5 does it. GPT-4 is stronger and costs more, so it is saved for the judging.

**Reading and scoring are kept apart.** The reading stage is told not to score. Marks are given once, with the whole project in view, instead of being added up from isolated pieces.

**Parallel, not one by one.** The parts are read in parallel, so a bigger project doesn't mean a much longer wait.

**Relevance before quality.** The judge is told to check that the work answers the task before scoring anything. Well-written code for the wrong problem should score zero.

**Results a system can use.** The judge must answer in a fixed format, so each score and comment can be stored and shown in a report, not lost in a chat.

**Consistency by design.** Everyone is measured against the same rubric, and the models run on their most predictable setting so scores vary as little as possible.

**A person makes the final call.** The AI does the reading and explains its marks. The reviewer stays responsible for the decision.

## Built with

| Part | Technology |
| --- | --- |
| Web app | React 19, Vite, Bootstrap, Chart.js |
| Backend | Java 17, Spring Boot 3, Spring WebFlux |
| Data | PostgreSQL, R2DBC, Flyway |
| AI | OpenAI API: GPT-3.5 to read, GPT-4 to judge |

```text
AIE Web/   the web app
AIE Api/   the backend, AI review and database setup
```

## Run it locally

You need Java 17, Node.js, PostgreSQL and an OpenAI API key.

**1. Create the database**

```bash
createdb -U postgres AIE
psql -U postgres -d AIE -c "CREATE SCHEMA development;"
```

**2. Start the backend**

```bash
cd "AIE Api"
cp src/main/resources/application-local.properties.example src/main/resources/application-local.properties
export DB_PASSWORD="your-postgres-password"
export OPENAI_API_KEY="your-openai-key"
sh mvnw spring-boot:run
```

The tables and sample data are created on the first start.

**3. Start the web app** in a second terminal, from the project's main folder

```bash
cd "AIE Web"
cp .env.example .env
npm ci
npm run dev
```

Open the address it prints. Sample manager and employee accounts are in the [sample data file](AIE%20Api/src/main/resources/db/migration/V2__insert_data.sql). All the people in it are made up.

<details>
<summary>On Windows (PowerShell)</summary>

Use `Copy-Item` instead of `cp`, `$env:NAME = "value"` instead of `export`, and `.\mvnw.cmd spring-boot:run` to start the backend.

</details>

> This version is meant to run on your own machine, with sample accounts. Add full authentication and upload checks before putting it on the internet.
