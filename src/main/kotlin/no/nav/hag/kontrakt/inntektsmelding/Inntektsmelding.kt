@file:UseSerializers(UuidSerializer::class, LocalDateSerializer::class, LocalDateTimeSerializer::class, BigDecimalSerializer::class)

package no.nav.hag.kontrakt.inntektsmelding

import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.Pattern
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
import java.time.LocalDateTime
import java.util.UUID

@Serializable
data class Inntektsmelding
    @JsonCreator
    constructor(
        /** UUID Generert av inntektsmelding mottak*/
        @JsonProperty("inntektsmeldingId")
        val inntektsmeldingId: String,
        /** UUID - vedtaksperiodeID fra vedtaksløsningen - kan være null for selvbestemt / arbeidsgiverInitiert IM */
        @JsonProperty("vedtaksperiodeId")
        val vedtaksperiodeId: UUID? = null,
        /** Arbeidstakers fødselsnummer/dnr */
        @Pattern(regexp = "[0-9]{11}")
        @JsonProperty("arbeidstakerFnr")
        val arbeidstakerFnr: String,
        /** Arbeidstakers aktørId */
        @Pattern(regexp = "[0-9]{13}")
        @JsonProperty("arbeidstakerAktorId")
        val arbeidstakerAktorId: String,
        /** Virksomhetsnummer for den virksomheten arbeidstaker er knyttet til (har arbeidsforhold hos)
         * Denne skal ha verdi hvis arbeidsgivertype er virksomhet */
        @Pattern(regexp = "[0-9]{9}")
        @JsonProperty("virksomhetsnummer")
        val virksomhetsnummer: String? = null,
        /** Arbeidsgivers fødselsnummer/dnr
         * Denne skal ha verdi hvis arbeidsgiver er en privatperson */
        @Pattern(regexp = "[0-9]{11}")
        @JsonProperty("arbeidsgiverFnr")
        val arbeidsgiverFnr: String? = null,
        /** Arbeidsgivers aktørId
         * Denne skal ha verdi hvis arbeidsgiver er en privatperson */
        @Pattern(regexp = "[0-9]{13}")
        @JsonProperty("arbeidsgiverAktorId")
        val arbeidsgiverAktorId: String? = null,
        /** Innsenderens (Kontaktperson hos arbeidsgiver) navn */
        @JsonProperty("innsenderFulltNavn")
        val innsenderFulltNavn: String,
        /** Innsenderens (Kontaktperson hos arbeidsgiver) telefonnummer */
        @JsonProperty("innsenderTelefon")
        val innsenderTelefon: String,
        /** Eventuell begrunnelse for hvorfor det ikke er utbetalt, eller beløpet er redusert */
        @JsonProperty("begrunnelseForReduksjonEllerIkkeUtbetalt")
        val begrunnelseForReduksjonEllerIkkeUtbetalt: String? = null,
        /** Beløpet som ble utbetalt i arbeidsgiverperioden hvis ikke full lønn */
        @field:JsonSerialize(using = PengeSerialiserer::class)
        @JsonProperty("bruttoUtbetalt")
        val bruttoUtbetalt: BigDecimal? = null,
        /** Er arbeidsgiver en organisasjon (identifisert med virksomhetsnummer), eller en privatperson (identifisert med fnr/aktørId) */
        @JsonProperty("arbeidsgivertype")
        val arbeidsgivertype: Arbeidsgivertype,
        /** ArbeidsforholdId skal oppgis når en arbeidstaker har flere arbeidsforhold hos den samme virksomheten slik at det
         * må sendes inn flere inntektsmeldinger for en arbeidstaker Det skal benyttes samme arbeidsforholdId som sendes inn
         * til a-ordningen og arbeidstakerregisteret. */
        @JsonProperty("arbeidsforholdId")
        val arbeidsforholdId: String? = null,
        /** Oppgi inntekt som samsvarer med folketrygdloven § 8-28. Oppgis som månedsbeløp. Beløp med to desimaler.
         * Det skal alltid opplyses full lønn. */
        @field:JsonSerialize(using = PengeSerialiserer::class)
        @JsonProperty("beregnetInntekt")
        val beregnetInntekt: BigDecimal? = null,
        /** Datoen inntekten er gjeldende for. Brukes også til å bestemme hvilke inntektsmåneder som ble foreslått i
         * skjemaet (de tre foregående). Også kjent som skjæringstidspunkt. */
        @JsonProperty("inntektsdato")
        val inntektsdato: LocalDate? = null,
        /** Inneholder opplysninger om refusjon */
        @JsonProperty("refusjon")
        val refusjon: Refusjon,
        /** Inneholder opplysninger om endring i krav om refusjon i fraværsperioden. */
        @JsonProperty("endringIRefusjoner")
        val endringIRefusjoner: List<EndringIRefusjon>,
        /** Inneholder opplysninger om opphør av naturalytelse. */
        @JsonProperty("opphoerAvNaturalytelser")
        val opphoerAvNaturalytelser: List<OpphoerAvNaturalytelse>,
        /** Inneholder opplysninger om gjenopptakelse av naturalytelse */
        @JsonProperty("gjenopptakelseNaturalytelser")
        val gjenopptakelseNaturalytelser: List<GjenopptakelseNaturalytelse>,
        /** Liste av perioder dekket av arbeidsgiver*/
        @JsonProperty("arbeidsgiverperioder")
        val arbeidsgiverperioder: List<Periode>,
        /** Om inntektsmeldingen har kjente mangler eller anses som å være gyldig */
        @JsonProperty("status")
        val status: Status,
        /** Arkivreferanse fra altinn */
        @JsonProperty("arkivreferanse")
        val arkivreferanse: String,
        /** Liste av perioder med ferie */
        @JsonProperty("ferieperioder")
        val ferieperioder: List<Periode>,
        /** Første fraværsdag */
        @JsonProperty("foersteFravaersdag")
        val foersteFravaersdag: LocalDate?,
        /** Når vi mottok inntektsmeldingen fra Altinn */
        @JsonProperty("mottattDato")
        val mottattDato: LocalDateTime,
        /** Nær relasjon */
        @JsonProperty("naerRelasjon")
        val naerRelasjon: Boolean?,
        /** Systemet som har sendt inntektsmeldingen */
        @JsonProperty("avsenderSystem")
        val avsenderSystem: AvsenderSystem? = null,
        /** Liste av årsaker til at arbeidsgiver endrer foreslått inntekt */
        @JsonProperty("inntektEndringAarsaker")
        val inntektEndringAarsaker: List<InntektEndringAarsak>? = null,
        /** Årsak for innsending (i praksis Ny eller Endring, men OBS; er definert som String i gammelt XML-format)
         *  Setter derfor defaultverdi til Ny */
        @JsonProperty("arsakTilInnsending")
        val arsakTilInnsending: ArsakTilInnsending = ArsakTilInnsending.Ny,
        /** Hvilken mottakskanal nav har mottatt inntektsmeldingen fra feks NAV_NO eller ALTINN **/
        @JsonProperty("mottaksKanal")
        val mottaksKanal: MottaksKanal? = null,
        /** Hvilken type inntektsmelding det er snakk om hvis gammelt format (Fra Altinn med xml kontrakt) Inntektsmelding hvis nytt format (Simba / domene modell json kontrakt) Arbeidsgiveropplysninger */
        @JsonProperty("format")
        val format: Format? = null,
        /** Hvorvidt inntektsmeldingen er forespurt eller selvbestemt. Hvis forespurt true ellers false */
        @JsonProperty("forespurt")
        val forespurt: Boolean = false,
        /** Hvorvidt inntektsmeldingen inneholder flere arbeidsforhold */
        @JsonProperty("harFlereArbeidsforhold")
        val harFlereArbeidsforhold: Boolean = false,
    )
