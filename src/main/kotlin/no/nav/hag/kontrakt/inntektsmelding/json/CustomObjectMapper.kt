package no.nav.hag.kontrakt.inntektsmelding.json

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.SerializationFeature
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule

fun customObjectMapper(): ObjectMapper =
    ObjectMapper().also {
        it.registerModule(Jdk8Module())
        it.registerModule(JavaTimeModule())
        it.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
        it.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
        it.setDefaultPropertyInclusion(JsonInclude.Include.NON_NULL)
    }
