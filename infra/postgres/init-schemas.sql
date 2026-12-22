-- Enable pgvector extension for policy PDF embeddings
CREATE EXTENSION IF NOT EXISTS vector;

-- Create isolated schemas for each microservice
CREATE SCHEMA IF NOT EXISTS identity_schema;
CREATE SCHEMA IF NOT EXISTS expense_schema;
CREATE SCHEMA IF NOT EXISTS ai_schema;