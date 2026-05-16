#!/bin/bash
# Microservice Generator Script
# Usage: ./generate-microservice.sh <service-name> <entity-name> <database>
# Example: ./generate-microservice.sh user-service User mysql

SERVICE_NAME=${1:-example-service}
ENTITY_NAME=${2:-Example}
DATABASE=${3:-mysql}
PACKAGE_NAME="com.microservice.$(echo $SERVICE_NAME | tr '-' '')"

echo "🚀 Generating microservice: $SERVICE_NAME"
echo "📦 Entity: $ENTITY_NAME"
echo "🗄️  Database: $DATABASE"
echo "📂 Package: $PACKAGE_NAME"

# Create directory structure
mkdir -p src/main/java/$(echo $PACKAGE_NAME | tr '.' '/')/{controller,service,repository,model,dto,config,exception}
mkdir -p src/main/resources
mkdir -p src/test/java/$(echo $PACKAGE_NAME | tr '.' '/')
mkdir -p .github/docker

echo "✅ Directory structure created"
echo "📝 Next: Configure pom.xml, create entity classes, and generate REST endpoints"
