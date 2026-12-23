package no.nav.hag.kontrakt.inntektsmelding

import com.fasterxml.jackson.annotation.JsonProperty
import kotlinx.serialization.Serializable

@Serializable
data class AvsenderSystem(
    @JsonProperty("navn")
    val navn: String? = null,
    @JsonProperty("versjon")
    val versjon: String? = null,
)
