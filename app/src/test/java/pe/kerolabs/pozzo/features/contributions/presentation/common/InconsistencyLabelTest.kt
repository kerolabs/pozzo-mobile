package pe.kerolabs.pozzo.features.contributions.presentation.common

import org.junit.Assert.assertEquals
import org.junit.Test

/** What the member and the organizer read for each field of a receipt that did not pass. */
class InconsistencyLabelTest {

    @Test
    fun `names each field that does not match`() {
        assertEquals("Monto distinto", inconsistencyLabel("AMOUNT"))
        assertEquals("Destinatario", inconsistencyLabel("PAYEE"))
        assertEquals("Fuera de fecha", inconsistencyLabel("DATE"))
    }

    @Test
    fun `names each field corrected after Pozzo read it`() {
        assertEquals("Monto corregido a mano", inconsistencyLabel("EDITED_AMOUNT"))
        assertEquals("Operación corregida a mano", inconsistencyLabel("EDITED_OPERATION"))
    }

    @Test
    fun `names the data typed by hand without Pozzo reading the receipt`() {
        assertEquals("Datos ingresados a mano", inconsistencyLabel("TYPED_BY_HAND"))
    }
}
