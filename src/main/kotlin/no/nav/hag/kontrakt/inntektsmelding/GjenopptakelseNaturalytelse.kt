@file:UseSerializers(LocalDateSerializer::class, BigDecimalSerializer::class)

package no.nav.hag.kontrakt.inntektsmelding

import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.annotation.JsonProperty
import kotlinx.serialization.Serializable
import kotlinx.serialization.UseSerializers
import no.nav.hag.kontrakt.inntektsmelding.json.BigDecimalSerializer
import no.nav.hag.kontrakt.inntektsmelding.json.PengeSerialiserer
import no.nav.helsearbeidsgiver.utils.json.serializer.LocalDateSerializer
import tools.jackson.databind.annotation.JsonSerialize
import java.math.BigDecimal
import java.time.LocalDate

@Serializable
data class GjenopptakelseNaturalytelse(

        /** Hvis arbeidstaker igjen skulle motta naturalytelsen så skal det oppgis hvilken naturalytelse dette gjelder.  */
        @JsonProperty("naturalYtelse")
        val naturalytelse: Naturalytelse? = null,

        /** Må oppgis dersom naturalytelsestype angis. Fra og med dato arbeidstaker igjen mottar naturalytelsen, dvs. den
         * datoen NAV ikke lengre skal erstatte den bortfalte ytelsen.  */
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        @JsonProperty("fom")
        val fom: LocalDate? = null,

        /** ???  */
        @field: JsonSerialize(using = PengeSerialiserer::class)
        @JsonProperty("beloepPrMnd")
        val beloepPrMnd: BigDecimal? = null


)