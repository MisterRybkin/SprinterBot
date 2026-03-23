#!/bin/bash
set -e

# ==========================
# Настройки по умолчанию
# ==========================
APP_NAME="sprinter-bot-app"
DOCKER_HUB_USER="mrrybkin"
SERVER="${3:-"firstbyte"}"
SERVER_APP_DIR="${2:-"/home/user/app"}"
COMPOSE_FILE="compose.yaml"

# ==========================
# Аргументы: версия и порт
# ==========================
VERSION="${1:-latest}"       # первый аргумент: версия

echo "==> Deployment version: $VERSION"

# ==========================
# 0. Проверка доступности сервера
# ==========================
if ssh -q $SERVER exit; then
  echo "✅ Server is online"
else
  echo "❌ Cannot connect via SSH"
fi
# ==========================
# 1. Собираем Docker образ под x86_64
# ==========================
IMAGE_NAME="$APP_NAME:$VERSION"
echo "==> Building Docker image for x86_64: $IMAGE_NAME"

# создаём builder, если ещё нет
docker buildx create --use --name buildx_builder || true

# сборка образа под платформу VPS
docker buildx build \
  --platform linux/amd64,linux/arm64 \
  -t "$IMAGE_NAME" \
  --load \
  .

# ==========================
# 2. Тэгируем для Docker Hub
# ==========================
HUB_IMAGE="$DOCKER_HUB_USER/$APP_NAME:$VERSION"
echo "==> Tagging image for Docker Hub: $HUB_IMAGE"
docker tag $IMAGE_NAME $HUB_IMAGE

# ==========================
# 3. Пушим образ на Docker Hub
# ==========================
echo "==> Pushing image to Docker Hub..."
docker push $HUB_IMAGE

# ==========================
# 4. Деплой на сервер
# ==========================
echo "==> Deploying to server..."

# Копируем compose.yaml на сервер, если его там нет
ssh $SERVER "mkdir -p $SERVER_APP_DIR"
scp "$COMPOSE_FILE" "$SERVER:$SERVER_APP_DIR/$COMPOSE_FILE"

ssh $SERVER << EOF
  cd $SERVER_APP_DIR

  echo "==> Pulling image: $HUB_IMAGE"
  docker pull $HUB_IMAGE

  echo "==> Stopping current container and renaming for backup..."
  docker compose stop
  docker rename \$(docker ps -q -f name=sprinter-bot) sprinter-bot_old || true

  echo "==> Updating compose file to use version: $VERSION"
  # предполагаем, что compose использует переменную образа
  sed -i "s|\(image: .*\/$APP_NAME:\).*|\1$VERSION|" $COMPOSE_FILE

  echo "==> Starting new container..."
  docker compose up -d

  echo "==> Showing logs..."
  docker compose logs --tail=100 bot
EOF

echo "✅ Deployment of version $VERSION finished!"
