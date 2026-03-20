UPDATE ACCOUNT_SESSION
SET
    SPRINT_DTO = '{
  "startDate" : "2026-03-04",
  "endDate" : "2026-05-04",
  "tgId" : 945546751,
  "sprintGoals" : [ {
    "description" : "Заработать 30000 рублей",
    "requiredSteps" : 30000
  }, {
    "description" : "30 Тренировок",
    "requiredSteps" : 30
  } ]
}',
    SPRINT_GOAL = NULL,
    STATUS = 'SHOW_ALL_GOAL'
WHERE ID = 1;