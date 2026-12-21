package no.nav.hag.kontrakt.inntektsmelding.json

import tools.jackson.core.JacksonException
import tools.jackson.core.JsonGenerator
import tools.jackson.databind.SerializationContext
import tools.jackson.databind.ValueSerializer
import java.io.IOException
import java.math.BigDecimal
import java.math.RoundingMode

class PengeSerialiserer : ValueSerializer<BigDecimal>() {
    /** Implement your desired money style here. */
    @Throws(IOException::class, JacksonException::class)
    override fun serialize(value: BigDecimal, jgen: JsonGenerator, provider: SerializationContext) {
        jgen.writeString(value.setScale(2, RoundingMode.HALF_UP).toString())
    }
}