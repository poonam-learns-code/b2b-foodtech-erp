# B2B FoodTech ERP — Cloud Restaurant Supply & Kitchen Inventory Platform

A production-grade, multi-microservice B2B Restaurant Supply ERP built with **Spring Boot**, **React 18 (Vite + TailwindCSS)**, **MongoDB**, **Docker**, **Jenkins CI/CD**, **Terraform**, and **AWS EKS**.

## Live Demo
- **Frontend Dashboard (Vercel):** https://b2b-foodtech-erp.vercel.app/
- **GitHub Repository:** https://github.com/poonam-learns-code/b2b-foodtech-erp

## Live Dashboard Preview
![B2B FoodTech ERP Dashboard](./screenshots/05b-frontend-dashboard.png)

## Architecture

```mermaid
flowchart LR
    U[User / Restaurant / Vendor] --> FE[React Frontend - Vercel]
    FE --> US[user-service :8081]
    FE --> PS[product-service :8082]
    FE --> OS[order-service :8083]
    OS -- WebClient --> PS
    US --> DB1[(MongoDB: users_db)]
    PS --> DB2[(MongoDB: products_db)]
    OS --> DB3[(MongoDB: orders_db)]
```

- **user-service** (`8081`): JWT authentication, role-based access (`ADMIN`, `VENDOR`, `RESTAURANT`) & MongoDB (`users_db`).
- **product-service** (`8082`): Wholesale catalog, low-stock & batch expiry alerts, stock reserve/release APIs (`products_db`).
- **order-service** (`8083`): Bulk orders, auto-generated invoices (`INV-...`), WebClient inter-service stock reservation, order lifecycle (`orders_db`).
- **frontend** (`5173` dev / `3000` Docker): React 18 + TypeScript + Vite + TailwindCSS role-based dashboard.

## Project Screenshots
- **1. Project Folder Structure:**
  ![Project Folder Structure](./screenshots/01-project-folder-structure.png)
- **2. User Service Structure:**
  ![User Service Structure](./screenshots/02-user-service-structure.png)
- **3. Product Service Structure:**
  ![Product Service Structure](./screenshots/03-product-service-structure.png)
- **4. Order Service Structure:**
  ![Order Service Structure](./screenshots/04-order-service-structure.png)
- **5. Frontend Structure:**
  ![Frontend Structure](./screenshots/05-frontend-structure.png)
- **6. Docker Compose Setup:**
  ![Docker Compose Setup](./screenshots/06-docker-compose-setup.png)
- **7. Jenkinsfile CI/CD Setup:**
  ![Jenkinsfile CI/CD Setup](./screenshots/07-jenkinsfile-setup.png)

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
