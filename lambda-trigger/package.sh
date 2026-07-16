#!/bin/bash

rm -rf package lambda.zip
mkdir package

pip install -r requirements.txt -t package

cp src/lambda_function.py package/

powershell.exe -Command "Compress-Archive -Path package\* -DestinationPath lambda.zip -Force"