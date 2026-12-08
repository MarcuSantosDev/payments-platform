
#!/bin/bash

set -e

KAFKA_BROKER="localhost:9092"

echo "Creating Kafka topics..."

kafka-topics.sh \
  --bootstrap-server "$KAFKA_BROKER" \
  --create \
  --if-not-exists \
  --topic payments.events \
  --partitions 3 \
  --replication-factor 1

kafka-topics.sh \
  --bootstrap-server "$KAFKA_BROKER" \
  --create \
  --if-not-exists \
  --topic orders.events \
  --partitions 3 \
  --replication-factor 1

echo "Kafka topics created successfully!"

kafka-topics.sh \
  --bootstrap-server "$KAFKA_BROKER" \
  --list
