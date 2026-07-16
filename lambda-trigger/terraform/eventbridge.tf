resource "aws_cloudwatch_event_rule" "schedule" {

  name = "trigger-api"

  schedule_expression = "cron(0 7 * * ? *)"
}

resource "aws_cloudwatch_event_target" "lambda" {

  rule = aws_cloudwatch_event_rule.schedule.name

  arn = aws_lambda_function.trigger.arn
}

resource "aws_lambda_permission" "allow" {

  statement_id = "AllowExecution"

  action = "lambda:InvokeFunction"

  function_name = aws_lambda_function.trigger.function_name

  principal = "events.amazonaws.com"

  source_arn = aws_cloudwatch_event_rule.schedule.arn
}