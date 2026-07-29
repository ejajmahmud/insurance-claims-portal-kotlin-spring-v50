package com.enterprise

fun main() {
    println("Starting insurance-claims-portal-kotlin-spring-v50...")
    val engine = EnterpriseService("insurance-claims-portal-kotlin-spring-v50", "Insurance Claims Management System", "Kotlin / Spring Boot")
    engine.bootstrap()
}

data class EnterpriseService(
    val name: String,
    val category: String,
    val techStack: String
) {
    fun bootstrap() {
        println("[$name] Enterprise engine online.")
        println("Category: $category | Stack: $techStack")
    }
}
