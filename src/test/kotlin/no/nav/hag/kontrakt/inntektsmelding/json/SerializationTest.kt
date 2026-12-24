package no.nav.hag.kontrakt.inntektsmelding.json

import no.nav.hag.kontrakt.inntektsmelding.Arbeidsgivertype
import no.nav.hag.kontrakt.inntektsmelding.ArsakTilInnsending
import no.nav.hag.kontrakt.inntektsmelding.AvsenderSystem
import no.nav.hag.kontrakt.inntektsmelding.EndringIRefusjon
import no.nav.hag.kontrakt.inntektsmelding.Format
import no.nav.hag.kontrakt.inntektsmelding.GjenopptakelseNaturalytelse
import no.nav.hag.kontrakt.inntektsmelding.InntektEndringAarsak
import no.nav.hag.kontrakt.inntektsmelding.Inntektsmelding
import no.nav.hag.kontrakt.inntektsmelding.MottaksKanal
import no.nav.hag.kontrakt.inntektsmelding.Naturalytelse
import no.nav.hag.kontrakt.inntektsmelding.OpphoerAvNaturalytelse
import no.nav.hag.kontrakt.inntektsmelding.Periode
import no.nav.hag.kontrakt.inntektsmelding.Refusjon
import no.nav.hag.kontrakt.inntektsmelding.Status
import no.nav.helsearbeidsgiver.utils.json.fromJson
import no.nav.helsearbeidsgiver.utils.json.toJson
import no.nav.helsearbeidsgiver.utils.test.date.april
import no.nav.helsearbeidsgiver.utils.test.date.august
import no.nav.helsearbeidsgiver.utils.test.date.desember
import no.nav.helsearbeidsgiver.utils.test.date.februar
import no.nav.helsearbeidsgiver.utils.test.date.januar
import no.nav.helsearbeidsgiver.utils.test.date.juli
import no.nav.helsearbeidsgiver.utils.test.date.juni
import no.nav.helsearbeidsgiver.utils.test.date.mai
import no.nav.helsearbeidsgiver.utils.test.date.mars
import no.nav.helsearbeidsgiver.utils.test.date.oktober
import no.nav.helsearbeidsgiver.utils.test.date.september
import no.nav.helsearbeidsgiver.utils.test.wrapper.genererGyldig
import no.nav.helsearbeidsgiver.utils.wrapper.Fnr
import no.nav.helsearbeidsgiver.utils.wrapper.Orgnr
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import java.util.UUID
import kotlin.math.pow
import kotlin.random.Random

class SerializationTest {
    @Test
    fun `serialiserer og deserialiserer uten feil`() {
        val inntektsmeldingUtgangspunkt = mockInntektsmelding()

        val inntektsmeldingFraJson =
            assertDoesNotThrow {
                val json = inntektsmeldingUtgangspunkt.toJson(Inntektsmelding.serializer()).toString()

                json.fromJson(Inntektsmelding.serializer())
            }

        assertEquals(inntektsmeldingUtgangspunkt, inntektsmeldingFraJson)
    }
}

private fun mockInntektsmelding(): Inntektsmelding =
    Inntektsmelding(
        inntektsmeldingId = UUID.randomUUID().toString(),
        vedtaksperiodeId = UUID.randomUUID(),
        arbeidstakerFnr = Fnr.genererGyldig().verdi,
        arbeidstakerAktorId = randomDigitString(13),
        virksomhetsnummer = Orgnr.genererGyldig().verdi,
        arbeidsgiverFnr = Fnr.genererGyldig().verdi,
        arbeidsgiverAktorId = randomDigitString(13),
        innsenderFulltNavn = "Per Poseidon",
        innsenderTelefon = randomDigitString(8),
        begrunnelseForReduksjonEllerIkkeUtbetalt = "ManglerOpptjening",
        bruttoUtbetalt = 30_000.0.toBigDecimal(),
        arbeidsgivertype = Arbeidsgivertype.VIRKSOMHET,
        arbeidsforholdId = UUID.randomUUID().toString(),
        beregnetInntekt = 50_000.0.toBigDecimal(),
        inntektsdato = 6.juni,
        refusjon =
            Refusjon(
                beloepPrMnd = 25_000.0.toBigDecimal(),
                opphoersdato = 1.desember,
            ),
        endringIRefusjoner =
            listOf(
                EndringIRefusjon(
                    endringsdato = 1.september,
                    beloep = 20_000.0.toBigDecimal(),
                ),
                EndringIRefusjon(
                    endringsdato = 1.oktober,
                    beloep = 10_000.0.toBigDecimal(),
                ),
            ),
        opphoerAvNaturalytelser =
            listOf(
                OpphoerAvNaturalytelse(
                    naturalytelse = Naturalytelse.BEDRIFTSBARNEHAGEPLASS,
                    fom = 1.juni,
                    beloepPrMnd = 5.0.toBigDecimal(),
                ),
                OpphoerAvNaturalytelse(
                    naturalytelse = Naturalytelse.BESOEKSREISERHJEMMETANNET,
                    fom = 7.juli,
                    beloepPrMnd = 10_000.0.toBigDecimal(),
                ),
            ),
        gjenopptakelseNaturalytelser =
            listOf(
                GjenopptakelseNaturalytelse(
                    naturalytelse = Naturalytelse.BESOEKSREISERHJEMMETANNET,
                    fom = 8.august,
                    beloepPrMnd = 10_000.0.toBigDecimal(),
                ),
            ),
        arbeidsgiverperioder =
            listOf(
                Periode(
                    fom = 27.mai,
                    tom = 31.mai,
                ),
                Periode(
                    fom = 6.juni,
                    tom = 16.juni,
                ),
            ),
        status = Status.GYLDIG,
        arkivreferanse = randomDigitString(6),
        ferieperioder =
            listOf(
                Periode(
                    fom = 1.mars,
                    tom = 10.mars,
                ),
                Periode(
                    fom = 26.mars,
                    tom = 4.april,
                ),
            ),
        foersteFravaersdag = 6.juni,
        mottattDato = 15.juli.atTime(12, 0),
        naerRelasjon = false,
        avsenderSystem =
            AvsenderSystem(
                navn = "Skynet",
                versjon = "1.2.3",
            ),
        inntektEndringAarsaker =
            listOf(
                InntektEndringAarsak(
                    aarsak = "Stivbeint type",
                    perioder =
                        listOf(
                            Periode(
                                fom = 1.januar,
                                tom = 31.januar,
                            ),
                        ),
                    gjelderFra = null,
                    bleKjent = null,
                ),
                InntektEndringAarsak(
                    aarsak = "Lettbeint type",
                    perioder = emptyList(),
                    gjelderFra = 1.januar,
                    bleKjent = null,
                ),
                InntektEndringAarsak(
                    aarsak = "Hjulbeint type",
                    perioder = emptyList(),
                    gjelderFra = null,
                    bleKjent = 1.februar,
                ),
            ),
        arsakTilInnsending = ArsakTilInnsending.Ny,
        mottaksKanal = MottaksKanal.NAV_NO,
        format = Format.Inntektsmelding,
        forespurt = true,
        harFlereArbeidsforhold = false,
    )

private fun randomDigitString(length: Int): String {
    val max = 10.0.pow(length).toInt()
    return Random.nextInt(max).toString().padStart(length, '0')
}
