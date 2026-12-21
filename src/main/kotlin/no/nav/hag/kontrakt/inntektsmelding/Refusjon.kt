@file:UseSerializers(LocalDateSerializer::class, BigDecimalSerializer::class)

package no.nav.hag.kontrakt.inntektsmelding

import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.annotation.JsonProperty
import kotlinx.serialization.Serializable
import kotlinx.serialization.UseSerializers
import no.nav.hag.kontrakt.inntektsmelding.json.BigDecimalSerializer
import no.nav.hag.kontrakt.inntektsmelding.json.PengeSerialiserer
import no.nav.helsearbeidsgiver.utils.json.serializer.LocalDateSerializer
import no.nav.helsearbeidsgiver.utils.json.serializer.LocalDateTimeSerializer
import no.nav.helsearbeidsgiver.utils.json.serializer.UuidSerializer
import tools.jackson.databind.annotation.JsonSerialize
import java.math.BigDecimal
import java.time.LocalDate

@Serializable
data class Refusjon(

        /** Dersom arbeidsgiver krever refusjon angis refusjonsbeløpet. Beløpet oppgis som månedsbeløp. Refusjonsbeløpet må
         * være likt eller mindre enn den beregnede inntekten per måned. Refusjonsbeløpet skal ikke reduseres i henhold til
         * sykemeldingsgrad eller ved gradert uttak på foreldrepenger, dette gjør NAV. Hvis ytelse er omsorgspenger settes
         * refusjonsbeløpet alltid likt med den beregnede inntekten per måned dersom det kreves refusjon.  */
        @field: JsonSerialize(using = PengeSerialiserer::class)
        @JsonProperty("beloepPrMnd")
        val beloepPrMnd: BigDecimal? = null,

        /** Dersom refusjonen opphører i stønadsperioden angis siste dag det søkes om refusjon for.  */
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        @JsonProperty("opphoersdato")
        val opphoersdato: LocalDate? = null
)