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
data class OpphoerAvNaturalytelse(

        /** Type Naturalytelse som faller bort i stønadsperioden og som ikke blir erstattet skal meldes inn.  */
        @JsonProperty("naturalytelse")
        val naturalytelse: Naturalytelse? = null,

        /** Må oppgis dersom naturalytelsestype angis. Fra og med dato naturalytelsen bortfaller, dvs. den datoen NAV skal
         * erstatte den bortfalte ytelsen.  */
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        @JsonProperty("fom")
        val fom: LocalDate? = null,

        /** Må oppgis dersom naturalytelsestype angis. Beløpet for naturalytelsen som faller bort. Beløpet oppgis som
         * månedsbeløp.
         */
        @field: JsonSerialize(using = PengeSerialiserer::class)
        @JsonProperty("beloepPrMnd")
        val beloepPrMnd: BigDecimal? = null

)
