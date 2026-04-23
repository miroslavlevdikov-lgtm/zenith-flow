package com.zenithflow.app.data.repository

import com.zenithflow.app.R
import com.zenithflow.app.data.model.ServiceModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ZNFLServiceRepository {
    private val services: List<ServiceModel> = listOf(
        ServiceModel(
            id = 1,
            name = "Cybersecurity Consulting",
            description = "Comprehensive cybersecurity assessment, threat modelling and strategic risk management. We evaluate your existing security posture, identify vulnerabilities across networks and applications, and deliver a prioritised remediation roadmap aligned with ISO 27001 and NCSC guidelines.",
            price = 350.0,
            category = "Cybersecurity",
            durationMinutes = 90,
            features = listOf(
                "Network and application vulnerability assessment",
                "Penetration testing and red team exercises",
                "Security policy and governance review",
                "Incident response planning",
                "Staff security awareness training",
            ),
            imageRes = R.drawable.service_1,
        ),
        ServiceModel(
            id = 2,
            name = "Cloud Solutions Architecture",
            description = "Expert cloud strategy, architecture design and migration support for AWS, Azure and Google Cloud. We help organisations move workloads securely, optimise cloud spend and build scalable, resilient infrastructure that supports business growth.",
            price = 480.0,
            category = "Cloud Solutions",
            durationMinutes = 120,
            features = listOf(
                "Cloud readiness and workload assessment",
                "Multi-cloud and hybrid architecture design",
                "Cost optimisation and FinOps strategy",
                "Cloud security and compliance framework",
                "Migration planning and execution support",
            ),
            imageRes = R.drawable.service_2,
        ),
        ServiceModel(
            id = 3,
            name = "Business Process Optimisation",
            description = "Systematic analysis and improvement of core business processes using Lean, Six Sigma and automation frameworks. We map your current workflows, identify inefficiencies and design streamlined digital processes that reduce costs and improve throughput.",
            price = 380.0,
            category = "Process Optimisation",
            durationMinutes = 90,
            features = listOf(
                "End-to-end process mapping and analysis",
                "KPI definition and performance benchmarking",
                "Automation opportunity identification (RPA, AI)",
                "Change management and training plan",
                "Process improvement roadmap with ROI model",
            ),
            imageRes = R.drawable.service_3,
        ),
        ServiceModel(
            id = 4,
            name = "Digital Transformation Strategy",
            description = "Holistic digital transformation consulting from strategy through execution. We work with leadership teams to define a transformation vision, select enabling technologies, build organisational digital capability and manage change at scale.",
            price = 520.0,
            category = "Digital Strategy",
            durationMinutes = 150,
            features = listOf(
                "Digital maturity assessment",
                "Technology roadmap and vendor evaluation",
                "Agile transformation framework",
                "Data strategy and AI readiness",
                "Executive alignment and stakeholder management",
            ),
            imageRes = R.drawable.service_4,
        ),
        ServiceModel(
            id = 5,
            name = "IT Infrastructure Audit",
            description = "Independent technical audit of your IT infrastructure covering hardware, networks, servers, storage and disaster recovery. We produce a detailed report with risk ratings and a prioritised action plan to improve reliability, security and performance.",
            price = 420.0,
            category = "Cybersecurity",
            durationMinutes = 120,
            features = listOf(
                "Hardware and network topology review",
                "Server and storage capacity analysis",
                "Backup and disaster recovery assessment",
                "Patch management and lifecycle review",
                "Compliance gap analysis (ISO 27001, Cyber Essentials)",
            ),
            imageRes = R.drawable.service_5,
        ),
        ServiceModel(
            id = 6,
            name = "Software Development Consulting",
            description = "Technical advisory and hands-on consulting for software engineering teams. We review architecture, code quality, DevOps practices and team processes, then provide expert guidance to accelerate delivery, reduce technical debt and improve software quality.",
            price = 400.0,
            category = "Digital Strategy",
            durationMinutes = 90,
            features = listOf(
                "Architecture and code quality review",
                "DevOps pipeline and CI/CD assessment",
                "API design and integration strategy",
                "Team structure and agile process coaching",
                "Technology selection and build-vs-buy analysis",
            ),
            imageRes = R.drawable.service_6,
        ),
        ServiceModel(
            id = 7,
            name = "Data Analytics Strategy",
            description = "Data strategy consulting to help organisations become truly data-driven. We assess your data architecture, governance and analytics capabilities, then design a target state that enables real-time reporting, advanced analytics and AI-powered decision making.",
            price = 450.0,
            category = "Process Optimisation",
            durationMinutes = 120,
            features = listOf(
                "Data maturity and governance assessment",
                "Data architecture and lakehouse design",
                "BI tooling evaluation and selection",
                "Machine learning and AI opportunity mapping",
                "Data literacy and self-service analytics plan",
            ),
            imageRes = R.drawable.service_7,
        ),
        ServiceModel(
            id = 8,
            name = "Enterprise Architecture Planning",
            description = "TOGAF-aligned enterprise architecture consulting to align IT with business strategy. We develop target architecture blueprints, define transition roadmaps and establish governance frameworks that ensure coherent, cost-effective technology investment.",
            price = 580.0,
            category = "Cloud Solutions",
            durationMinutes = 150,
            features = listOf(
                "Business and IT capability mapping",
                "TOGAF / ArchiMate architecture modelling",
                "Current-to-target state gap analysis",
                "Technology investment prioritisation",
                "EA governance framework and tooling",
            ),
            imageRes = R.drawable.service_8,
        ),
    )

    fun observeAll(): Flow<List<ServiceModel>> = flowOf(services)
    fun observeById(id: Int): Flow<ServiceModel?> = flowOf(services.firstOrNull { it.id == id })
    fun getById(id: Int): ServiceModel? = services.firstOrNull { it.id == id }
}
