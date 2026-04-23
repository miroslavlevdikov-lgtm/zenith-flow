package com.zenithflow.app.data.repository

import com.zenithflow.app.R
import com.zenithflow.app.data.model.ServiceModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ZNFLServiceRepository {
    private val services: List<ServiceModel> = listOf(
        ServiceModel(
            id = 1,
            name = "Generative AI Integration",
            description = "End-to-end advisory for embedding large language models and generative AI into your product. We scope use-cases, evaluate model providers, design prompt-engineering frameworks, and implement RAG pipelines with robust evaluation harnesses for production-grade reliability.",
            price = 480.0,
            category = "AI & ML",
            durationMinutes = 120,
            features = listOf(
                "LLM provider evaluation and selection",
                "RAG architecture and vector-store design",
                "Prompt engineering and output evaluation",
                "Responsible AI governance framework",
                "Cost and latency optimisation strategy",
            ),
            imageRes = R.drawable.service_1,
        ),
        ServiceModel(
            id = 2,
            name = "Serverless Cloud Architecture",
            description = "Design and implementation of event-driven serverless systems on AWS Lambda, Azure Functions, or Google Cloud Run. We build scalable, cost-effective back-ends using fully managed services — eliminating infrastructure overhead while maintaining enterprise-grade resilience.",
            price = 520.0,
            category = "Cloud & Infrastructure",
            durationMinutes = 120,
            features = listOf(
                "Serverless maturity and readiness assessment",
                "Event-driven architecture and messaging design",
                "Cold-start optimisation and concurrency tuning",
                "Observability and distributed tracing setup",
                "FinOps cost modelling and budget guardrails",
            ),
            imageRes = R.drawable.service_2,
        ),
        ServiceModel(
            id = 3,
            name = "Agile Delivery Optimisation",
            description = "Systematic improvement of software delivery cycles using lean principles, flow metrics, and continuous deployment practices. We analyse your value stream, remove bottlenecks, and introduce engineering practices that cut lead time and increase release frequency.",
            price = 360.0,
            category = "Process Excellence",
            durationMinutes = 90,
            features = listOf(
                "Value stream mapping and flow analysis",
                "DORA metrics baselining and improvement plan",
                "CI/CD pipeline review and optimisation",
                "Team topology and squad structure design",
                "Quarterly delivery roadmap with OKRs",
            ),
            imageRes = R.drawable.service_3,
        ),
        ServiceModel(
            id = 4,
            name = "Product Vision Sprint",
            description = "Intensive strategy session for technology leaders launching or repositioning a digital product. We facilitate discovery workshops, competitive landscape analysis, and Jobs-to-be-Done research to crystallise your product vision into a prioritised 12-month roadmap.",
            price = 560.0,
            category = "Product Strategy",
            durationMinutes = 150,
            features = listOf(
                "Discovery workshop and stakeholder alignment",
                "Market positioning and competitor analysis",
                "Jobs-to-be-Done customer research synthesis",
                "Feature prioritisation using RICE framework",
                "12-month product roadmap and OKR definition",
            ),
            imageRes = R.drawable.service_4,
        ),
        ServiceModel(
            id = 5,
            name = "Zero-Trust Security Audit",
            description = "Comprehensive security review built on zero-trust principles. We assess identity and access management, network segmentation, endpoint posture, and data classification — producing a prioritised remediation plan aligned with NIST CSF and UK Cyber Essentials+.",
            price = 440.0,
            category = "Security & DevOps",
            durationMinutes = 120,
            features = listOf(
                "Identity and access management review",
                "Network micro-segmentation assessment",
                "Secrets management and key rotation audit",
                "SAST/DAST pipeline integration review",
                "NIST CSF and Cyber Essentials+ gap report",
            ),
            imageRes = R.drawable.service_5,
        ),
        ServiceModel(
            id = 6,
            name = "ML Platform Engineering",
            description = "Architecture and build of internal ML platforms covering data ingestion, feature stores, model training pipelines, and serving infrastructure. We standardise MLOps practices across teams, reducing time-to-production for new models from weeks to days.",
            price = 420.0,
            category = "AI & ML",
            durationMinutes = 90,
            features = listOf(
                "Feature store design and implementation",
                "Training pipeline orchestration (Kubeflow/Vertex)",
                "Model registry and versioning strategy",
                "A/B testing and shadow deployment setup",
                "Drift detection and retraining automation",
            ),
            imageRes = R.drawable.service_6,
        ),
        ServiceModel(
            id = 7,
            name = "Data Mesh Implementation",
            description = "Advisory for organisations adopting data mesh architecture — decentralised domain ownership, federated governance, and self-serve data infrastructure. We define domain boundaries, data contracts, and the platform capabilities needed to scale data as a product.",
            price = 490.0,
            category = "Process Excellence",
            durationMinutes = 120,
            features = listOf(
                "Domain identification and ownership mapping",
                "Data product design and contract definition",
                "Federated governance and cataloguing strategy",
                "Self-serve platform capability assessment",
                "Migration roadmap from centralised data lake",
            ),
            imageRes = R.drawable.service_7,
        ),
        ServiceModel(
            id = 8,
            name = "Kubernetes Platform Design",
            description = "End-to-end design of production-grade Kubernetes platforms on EKS, AKS, or GKE. We cover cluster topology, multi-tenancy, GitOps workflows, policy enforcement, and developer experience tooling — giving your teams a reliable, scalable container platform.",
            price = 580.0,
            category = "Cloud & Infrastructure",
            durationMinutes = 150,
            features = listOf(
                "Cluster topology and node group strategy",
                "Multi-tenancy and namespace isolation design",
                "GitOps workflow with ArgoCD or Flux",
                "Policy-as-code with OPA / Kyverno",
                "Developer self-service portal and golden paths",
            ),
            imageRes = R.drawable.service_8,
        ),
    )

    fun observeAll(): Flow<List<ServiceModel>> = flowOf(services)
    fun observeById(id: Int): Flow<ServiceModel?> = flowOf(services.firstOrNull { it.id == id })
    fun getById(id: Int): ServiceModel? = services.firstOrNull { it.id == id }
}
