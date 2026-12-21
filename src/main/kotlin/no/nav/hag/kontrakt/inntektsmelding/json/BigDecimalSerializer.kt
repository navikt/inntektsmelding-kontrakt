package no.nav.hag.kontrakt.inntektsmelding.json

import kotlinx.serialization.KSerializer
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import java.math.BigDecimal
import java.math.RoundingMode

object BigDecimalSerializer : KSerializer<BigDecimal> {
    override val descriptor: SerialDescriptor =
        PrimitiveSerialDescriptor("helsearbeidsgiver.math.BigDecimalSerializer", PrimitiveKind.DOUBLE)

    override fun serialize(
        encoder: Encoder,
        value: BigDecimal,
    ) {
        value
            .setScale(2, RoundingMode.HALF_UP)
            .toString()
            .let(encoder::encodeString)
    }

    override fun deserialize(decoder: Decoder): BigDecimal =
        decoder
            .decodeDouble()
            .toBigDecimal()
}
