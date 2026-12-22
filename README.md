# ShopCalc - CSC418 Final Lab (SP23-BSE-143)

Personalised CI/CD and monitoring platform for N = 143.

## My personal values
- Application port: 8143 (8000 + 143)
- Formula: score(x) = 10x, because K = (143 mod 9) + 2 = 10 and C = 143 mod 13 = 0
- HighCPU threshold: 75% (60 + 5 x (143 mod 4))
- Prometheus scrape interval: 20s (143 mod 3 = 2)
- Image and container name: shopcalc-143

## What is in this repo
- Java 17 Maven app with /, /health, /add, /subtract, /multiply, /divide, /score and /metrics
- Dockerfile running the JAR on a Java 17 runtime, container port 8080
- GitHub Actions workflow: mvn test, then amd64 + arm64 image build on every push to main
- Declarative Jenkinsfile: Poll SCM, build, test with JUnit report, package with JAR artifact,
  Docker image tagged with the build number, manual approval with timeout, deploy, smoke test
- Ansible playbook (localhost) installing node_exporter and Prometheus as systemd services,
  prometheus.yml and alert rules from Jinja2 templates, checked with promtool, handler restart

## Endpoints
- GET /score?x=5 returns 50
- GET /score?x=7 returns 70
- GET /score with missing or non-numeric x returns HTTP 400
- GET /metrics returns Prometheus counters
