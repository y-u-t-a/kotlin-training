package training

import tools.jackson.core.JsonGenerator
import tools.jackson.core.JsonParser
import tools.jackson.databind.DeserializationContext
import tools.jackson.databind.SerializationContext
import tools.jackson.databind.annotation.JsonDeserialize
import tools.jackson.databind.annotation.JsonSerialize
import tools.jackson.databind.deser.std.StdDeserializer
import tools.jackson.databind.ser.std.StdSerializer

@JsonDeserialize(using = DeserializableEnumJacksonDeserializer::class)
@JsonSerialize(using = DeserializableEnumJacksonSerializer::class)
enum class DeserializableEnumJackson(val code: String) {
    ONE("01"),
    TWO("02"),
    THREE("03"),
    OTHER("-")
    ;
    companion object {
        fun fromCode(code: String): DeserializableEnumJackson {
            return DeserializableEnumJackson.values()
                .firstOrNull { it.code == code }
                ?: OTHER
        }
    }
}

object DeserializableEnumJacksonSerializer : StdSerializer<DeserializableEnumJackson>(DeserializableEnumJackson::class.java) {
    override fun serialize(
        value: DeserializableEnumJackson?,
        gen: JsonGenerator?,
        ctx: SerializationContext?
    ) {
        gen?.writeString(value?.code)
    }
}

object DeserializableEnumJacksonDeserializer : StdDeserializer<DeserializableEnumJackson>(DeserializableEnumJackson::class.java) {
    override fun deserialize(
        p: JsonParser?,
        ctx: DeserializationContext?
    ): DeserializableEnumJackson {
        val jsonNode = ctx?.readTree(p)
        val code = jsonNode?.asString() ?: ""
        return DeserializableEnumJackson.fromCode(code)
    }
}