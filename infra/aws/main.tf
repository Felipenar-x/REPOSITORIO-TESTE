terraform {
  required_version = ">= 1.6.0"

  required_providers {
    aws = {
      source  = "hashicorp/aws"
      version = "~> 5.0"
    }
  }
}

provider "aws" {
  region = "us-east-1"
}

resource "aws_s3_bucket" "web_portal" {
  bucket = "support-desk-lite-web-test"
}

resource "aws_lb" "api" {
  name               = "support-desk-api"
  load_balancer_type = "application"
  subnets            = ["subnet-public-a", "subnet-public-b"]
}

resource "aws_ecs_cluster" "main" {
  name = "support-desk-lite"
}

resource "aws_ecs_service" "ticket_service" {
  name            = "ticket-service"
  cluster         = aws_ecs_cluster.main.id
  task_definition = "ticket-service:1"
  desired_count   = 3
}

resource "aws_ecs_service" "notification_worker" {
  name            = "notification-worker"
  cluster         = aws_ecs_cluster.main.id
  task_definition = "notification-worker:1"
  desired_count   = 2
}

resource "aws_db_instance" "postgres" {
  identifier        = "support-desk-postgres"
  engine            = "postgres"
  instance_class    = "db.t4g.micro"
  allocated_storage = 20
  username          = "supportdesk"
  password          = "replace-me-in-secrets-manager"
}

resource "aws_elasticache_cluster" "redis" {
  cluster_id           = "support-desk-redis"
  engine               = "redis"
  node_type            = "cache.t4g.micro"
  num_cache_nodes      = 1
  parameter_group_name = "default.redis7"
}

resource "aws_sns_topic" "notifications" {
  name = "support-desk-notifications"
}

