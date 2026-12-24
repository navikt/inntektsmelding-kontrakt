@file:UseSerializers(LocalDateSerializer::class)

package no.nav.hag.kontrakt.inntektsmelding

import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import kotlinx.serialization.Serializable
import kotlinx.serialization.UseSerializers
import no.nav.helsearbeidsgiver.utils.json.serializer.LocalDateSerializer
import java.time.LocalDate

@Serializable
data class Periode
    @JsonCreator
    constructor(
        @JsonProperty("fom")
        val fom: LocalDate,
        @JsonProperty("tom")
        val tom: LocalDate,
    )
