package com.example.firstrentmirror.data.sample

import org.junit.Assert.assertEquals
import org.junit.Test

class SampleDataTest {

    @Test
    fun sampleReportHasSixFindingsAndExpectedRiskDistribution() {
        val report = SampleData.sampleReport

        assertEquals(6, report.findings.size)
        assertEquals(2, report.highCount)
        assertEquals(3, report.mediumCount)
        assertEquals(1, report.lowCount)
    }
}
