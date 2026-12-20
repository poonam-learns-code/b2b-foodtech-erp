# B2B FoodTech ERP — Cloud Restaurant Supply & Kitchen Inventory Platform

A production-grade, multi-microservice B2B Restaurant Supply ERP built with **Spring Boot**, **React 18 (Vite + TailwindCSS)**, **MongoDB**, **Docker**, **Jenkins CI/CD**, **Terraform**, and **AWS EKS**.

## Live Demo
- **Frontend Dashboard (Vercel):** https://b2b-foodtech-erp.vercel.app/
- **GitHub Repository:** https://github.com/poonam-learns-code/b2b-foodtech-erp

## Live Dashboard Preview
![B2B FoodTech ERP Dashboard](./screenshots/05b-frontend-dashboard.png)

## Project Screenshots
- **Step 1:** ![Step 1](./screenshots/01-screenshot.png)
- **Step 2:** ![Step 2](./screenshots/02-screenshot.png)
- **Step 3:** ![Step 3](./screenshots/03-screenshot.png)
- **Step 4:** ![Step 4](./screenshots/04-screenshot.png)
- **Step 5 (Frontend Dashboard):** ![Frontend Dashboard](./screenshots/05b-frontend-dashboard.png)
- **Step 6:** ![Step 6](./screenshots/06-screenshot.png)
- **Step 7:** ![Step 7](./screenshots/07-screenshot.png)
- **Step 8 (AWS EKS Deployment):** ![EKS Deployment Success](./screenshots/08-eks-deploy-success.png)

## Architecture
- **user-service** (`8081`): JWT authentication, role-based access (`ADMIN`, `VENDOR`, `RESTAURANT`) & MongoDB (`users_db`).
- **product-service** (`8082`): Wholesale catalog, low-stock & batch expiry alerts, stock reserve/release APIs (`products_db`).
- **order-service** (`8083`): Bulk orders, auto-generated invoices (`INV-...`), WebClient inter-service stock reservation, order lifecycle (`orders_db`).
- **frontend** (`5173` dev / `3000` Docker): React 18 + TypeScript + Vite + TailwindCSS role-based dashboard.

## DevOps & Cloud Stack
- **Containerization:** Multi-stage Dockerfiles + `docker-compose.yml`
- **CI/CD Pipeline:** Jenkins (`jenkins/Jenkinsfile`) with Maven Build, SonarCloud code quality analysis, Trivy filesystem scan, and Docker Hub push
- **Infrastructure as Code:** Terraform (`infra/`) provisioning AWS VPC & EKS (`v1.31` + `AL2023`) in `ap-south-1`
- **Orchestration:** Kubernetes manifests (`k8s/`) for all services & MongoDB

## Quick Start (Local with Docker Compose)
```bash
docker compose up --build -d
```
Access frontend at `http://localhost:3000`.

## AWS EKS Deployment (Terraform)
```bash
cd infra
terraform init
terraform apply
kubectl apply -f ../k8s/
```
> **Cost Control:** Always run `terraform destroy` after demos to avoid AWS billing.