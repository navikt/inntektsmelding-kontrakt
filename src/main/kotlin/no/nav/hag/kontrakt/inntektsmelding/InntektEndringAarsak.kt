@file:UseSerializers(LocalDateSerializer::class)

package no.nav.hag.kontrakt.inntektsmelding

import com.fasterxml.jackson.annotation.JsonProperty
import kotlinx.serialization.Serializable
import kotlinx.serialization.UseSerializers
import no.nav.helsearbeidsgiver.utils.json.serializer.LocalDateSerializer
import java.time.LocalDate

@Serializable
data class InntektEndringAarsak(
    @JsonProperty("aarsak")
    val aarsak : String,
    @JsonProperty("perioder")
    val perioder : List<Periode>? = null,
    @JsonProperty("gjelderFra")
    val gjelderFra : LocalDate? = null,
    @JsonProperty("bleKjent")
    val bleKjent: LocalDate? = null
)
