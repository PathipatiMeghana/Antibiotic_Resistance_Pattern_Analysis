package com.simats.antibiotic_resistance_pattern_analysis.data

import androidx.compose.runtime.mutableStateListOf

data class PersonalInfo(
    val patientName: String,
    val patientId: String,
    val gender: String,
    val age: String,
    val addressLine: String,
    val city: String,
    val state: String,
    val zipCode: String
)

data class HospitalInfo(
    val hospitalName: String,
    val department: String,
    val labName: String,
    val labNumber: String,
    val testName: String,
    val referringDoctor: String
)

data class SampleInfo(
    val sampleType: String,
    val specimenId: String,
    val collectionDate: String,
    val notes: String
)

data class PatientRecord(
    val personal: PersonalInfo,
    val hospital: HospitalInfo,
    val sample: SampleInfo
)

object Repository {
    private val patients = mutableStateListOf<PatientRecord>()
    fun addPatient(record: PatientRecord) {
        patients.add(record)
    }
    fun getPatients(): List<PatientRecord> = patients
}
