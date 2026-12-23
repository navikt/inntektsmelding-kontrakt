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
data class EndringIRefusjon(

    /** Dersom arbeidsgiver krever refusjon og refusjonsbeløpet er lavere enn den beregnede månedsinntekten, skal
     * arbeidsgiver opplyse beløpet per måned samt en fra og med dato refusjonsbeløpet gjelder fra. Dette og feltet
     * nedenfor skal brukes i de tilfellene hvor man ønsker å trappe ned refusjonskravet. For ytelsen foreldrepenger må
     * endringsdato være minst en dag etter startdatoForeldrepengeperiode (startdato for foreldrepenger).   */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @JsonProperty("endringsdato")
    val endringsdato: LocalDate? = null,

    /** Dersom arbeidsgiver krever refusjon og refusjonsbeløpet er lavere enn den beregnede månedsinntekten, skal
     * arbeidsgiver opplyse beløpet per måned samt en fra og med dato refusjonsbeløpet gjelder fra. Dette og feltet
     * ovenfor skal brukes i de tilfellene hvor man ønsker å trappe ned refusjonskravet. Merk at dette feltet skal ikke
     * brukes ved endringer knyttet til sykemeldingsgrad. Endring i refusjon er knyttet til for eksempel
     * stillingsendringer.
     */
    @field: JsonSerialize(using = PengeSerialiserer::class)
    @JsonProperty("beloep")
    val beloep: BigDecimal? = null

)