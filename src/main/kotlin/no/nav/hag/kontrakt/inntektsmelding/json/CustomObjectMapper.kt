package no.nav.hag.kontrakt.inntektsmelding.json

import com.fasterxml.jackson.annotation.JsonInclude
import tools.jackson.databind.ObjectMapper
import tools.jackson.databind.json.JsonMapper

fun customObjectMapper(): ObjectMapper =
    JsonMapper
        .builder()
        .changeDefaultPropertyInclusion {
            it.withValueInclusion(JsonInclude.Include.NON_NULL)
        }.build()
