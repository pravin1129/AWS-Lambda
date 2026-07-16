#!/bin/bash

echo "Packaging Lambda..."

cd lambda
./package.sh

echo "Deploying Terraform..."

cd ../terraform

terraform init

terraform plan

terraform apply