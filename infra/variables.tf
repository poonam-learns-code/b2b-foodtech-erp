variable "aws_region" {
  description = "AWS region for EKS deployment"
  type        = string
  default     = "ap-south-1"
}

variable "cluster_name" {
  description = "Name of the EKS cluster"
  type        = string
  default     = "foodtech-erp-eks"
}