import org.apache.kafka.clients.consumer.ConsumerConfig
import org.apache.kafka.clients.consumer.ConsumerRecords
import org.apache.kafka.clients.consumer.KafkaConsumer
import org.apache.kafka.common.serialization.StringDeserializer

Properties props = new Properties()

props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092")
props.put(ConsumerConfig.GROUP_ID_CONFIG, "test-group")
props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName())
props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName())

KafkaConsumer consumer = new KafkaConsumer(props)

consumer.subscribe(Arrays.asList("test-topic"))

println("Waiting message...")

ConsumerRecords records = consumer.poll(java.time.Duration.ofSeconds(10))

records.forEach {
    println("Message: " + it.value())
}

consumer.close()