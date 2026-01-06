package com.splash.livecodingtemplate.base.network

import com.squareup.moshi.JsonAdapter
import com.squareup.moshi.JsonReader
import com.squareup.moshi.JsonWriter
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

class LocalDateTimeJsonAdapter : JsonAdapter<LocalDateTime?>() {

    private val formatter by lazy { DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'") }

    override fun fromJson(reader: JsonReader): LocalDateTime? {
        if (reader.peek() == JsonReader.Token.NULL) {
            return reader.nextNull()
        }

        if (reader.peek() == JsonReader.Token.STRING) {
            return LocalDateTime.parse(reader.nextString(), formatter)
                .atZone(ZoneOffset.UTC).withZoneSameInstant(ZoneId.systemDefault())
                .toLocalDateTime()
        }

        if (reader.peek() == JsonReader.Token.NUMBER) {
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(reader.nextLong()), ZoneId.systemDefault())
        }

        return null
    }

    override fun toJson(writer: JsonWriter, value: LocalDateTime?) {
        if (value == null) {
            writer.nullValue()
        } else {
            val string = value.atZone(ZoneId.systemDefault()).withZoneSameInstant(ZoneOffset.UTC).format(formatter)
            writer.value(string)
        }
    }
}
