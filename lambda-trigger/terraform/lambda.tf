resource "aws_lambda_function" "trigger" {

  function_name = var.lambda_name

  filename = "../lambda.zip"

  source_code_hash = filebase64sha256("../lambda.zip")

  role = aws_iam_role.lambda_role.arn

  handler = "lambda_function.lambda_handler"

  runtime = "python3.12"

  timeout = 30

  environment {

    variables = {

      SPRING_BOOT_API = var.spring_boot_api

    }
  }
}

