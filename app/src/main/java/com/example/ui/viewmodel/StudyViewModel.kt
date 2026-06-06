package com.example.ui.viewmodel

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.example.ui.models.Chapter
import com.example.ui.models.QuizQuestion
import com.example.ui.models.Subject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class StudyViewModel : ViewModel() {

    private val _unlockedSubjects = MutableStateFlow<Set<String>>(setOf("math"))
    val unlockedSubjects: StateFlow<Set<String>> = _unlockedSubjects.asStateFlow()

    private val _selectedSubject = MutableStateFlow<Subject?>(null)
    val selectedSubject: StateFlow<Subject?> = _selectedSubject.asStateFlow()

    private val _selectedChapter = MutableStateFlow<Chapter?>(null)
    val selectedChapter: StateFlow<Chapter?> = _selectedChapter.asStateFlow()

    // Control modern simulation-ad overlay state
    private val _currentAdSubject = MutableStateFlow<Subject?>(null)
    val currentAdSubject: StateFlow<Subject?> = _currentAdSubject.asStateFlow()

    // Floating Tab Selection: 0 = Dashboard, 1 = My Library, 2 = Achievements
    private val _currentTab = MutableStateFlow<Int>(0)
    val currentTab: StateFlow<Int> = _currentTab.asStateFlow()

    // Completed Quizzes score tracking
    private val _correctAnswersCount = MutableStateFlow<Int>(0)
    val correctAnswersCount: StateFlow<Int> = _correctAnswersCount.asStateFlow()

    val subjects = listOf(
        Subject(
            id = "math",
            title = "Higher Mathematics",
            description = "Explore Advanced Calculus, Complex Probability, and Multi-variable Vectors.",
            iconRes = "math",
            accentColor = Color(0xFF00F0FF), // Neon Cyan
            totalChapters = 3,
            isInitiallyLocked = false,
            chapters = listOf(
                Chapter(
                    id = "math_integrals",
                    title = "Integrals & Calculus",
                    duration = "2 hrs study time",
                    rating = "4.9 ★",
                    highlight = "High-Yield Formula Set",
                    summary = "Definite integrals find precise area boundaries by dividing curved regions into infinitely thin strips. Understand fundamental theorems, limit sums, and integration methods by substitution & parts, widely applied in quantum mechanics and celestial physics models.",
                    formulas = listOf(
                        "∫ (u * dv) = u * v - ∫ (v * du)",
                        "∫ sin(x) dx = -cos(x) + C",
                        "∫ (1 / x) dx = ln|x| + C",
                        "Fundamental Thm: ∫_a^b f(x) dx = F(b) - F(a)"
                    ),
                    quizes = listOf(
                        QuizQuestion(
                            question = "What is the result of ∫e^x dx?",
                            options = listOf("e^x + C", "x * e^x", "ln(x) + C", "1/x"),
                            correctAnswerIndex = 0
                        ),
                        QuizQuestion(
                            question = "What is the derivative of cos(x), key to integration?",
                            options = listOf("sin(x)", "-sin(x)", "tan(x)", "sec^2(x)"),
                            correctAnswerIndex = 1
                        )
                    )
                ),
                Chapter(
                    id = "math_probability",
                    title = "Complex Probability",
                    duration = "45 mins study time",
                    rating = "4.8 ★",
                    highlight = "Bayes Theorem Core",
                    summary = "Deep dive into conditional probability distributions. Bayes Theorem allows updating hypothesis likelihood values using incoming evidence. Crucial for advanced scientific modeling, machine learning nodes, and risk assessment strategies.",
                    formulas = listOf(
                        "P(A|B) = [ P(B|A) * P(A) ] / P(B)",
                        "P(A ∩ B) = P(A) * P(B|A)",
                        "Total Probability sum: P(B) = ∑ P(B|Ai) * P(Ai)"
                    ),
                    quizes = listOf(
                        QuizQuestion(
                            question = "If A and B are independent events, P(A ∩ B) equals:",
                            options = listOf("P(A) + P(B)", "P(A) * P(B)", "P(A) / P(B)", "0"),
                            correctAnswerIndex = 1
                        )
                    )
                ),
                Chapter(
                    id = "math_relations",
                    title = "Relations and Functions",
                    duration = "1 hr study time",
                    rating = "4.7 ★",
                    highlight = "Mapping Matrices",
                    summary = "Underlying framework of mathematical mappings. Understand reflexive, symmetric, and transitive relations. Distinguish injective (one-to-one), surjective (onto), and bijective (both) mappings forming fundamental math lattices.",
                    formulas = listOf(
                        "Injective: f(x) = f(y) ⟹ x = y",
                        "Surjective: Range of function = Codomain",
                        "Composition of functions: (g ∘ f)(x) = g(f(x))"
                    ),
                    quizes = listOf(
                        QuizQuestion(
                            question = "A function is bijective if and only if it is:",
                            options = listOf("Reflexive only", "Injective only", "Surjective only", "Both Injective and Surjective"),
                            correctAnswerIndex = 3
                        )
                    )
                )
            )
        ),
        Subject(
            id = "physics",
            title = "Modern Quantum Physics",
            description = "Unravel Wave Optics, Electrostatics, Electromagnetism, and Atomic Energy.",
            iconRes = "physics",
            accentColor = Color(0xFFC121FF), // Lavender/Deep Purple
            totalChapters = 3,
            isInitiallyLocked = true,
            chapters = listOf(
                Chapter(
                    id = "phys_electro",
                    title = "Electrostatics & Fields",
                    duration = "3 hrs study time",
                    rating = "5.0 ★",
                    highlight = "Gauss's Law Core",
                    summary = "Fields generated by stationary electric charges. Coulomb's inverse square law defines interactions, while Gauss's flux law relates spatial electric flux integrals directly to bounded enclosed charges, utilizing Gaussian spheres.",
                    formulas = listOf(
                        "Coulomb: F = k * |q1*q2| / r^2",
                        "Electric Flux: Φ = ∫ E · dA = Q_encl / ε0",
                        "Potential Diff: V = W / q"
                    ),
                    quizes = listOf(
                        QuizQuestion(
                            question = "What is the electric field inside a perfectly conducting sphere?",
                            options = listOf("Maximum", "Infinite", "Exactly Zero", "Varies linearly with r"),
                            correctAnswerIndex = 2
                        )
                    )
                ),
                Chapter(
                    id = "phys_ac",
                    title = "Alternating Current",
                    duration = "2.5 hrs study time",
                    rating = "4.8 ★",
                    highlight = "Impedance Dynamics",
                    summary = "Analyze periodic sinusoidal wave energy. Discover impedance matching, inductance reactant curves, capacitors filtering frequencies, and resonance peaks in LCR series wiring systems.",
                    formulas = listOf(
                        "Impedance: Z = √[ R^2 + (XL - XC)^2 ]",
                        "Resonant Freq: fd = 1 / [ 2π * √(L * C) ]",
                        "Power Factor: cos(φ) = R / Z"
                    ),
                    quizes = listOf(
                        QuizQuestion(
                            question = "At resonance, what is the value of phase angle φ?",
                            options = listOf("90 degrees", "0 degrees", "180 degrees", "45 degrees"),
                            correctAnswerIndex = 1
                        )
                    )
                ),
                Chapter(
                    id = "phys_wave",
                    title = "Wave Optics & Interference",
                    duration = "1.5 hrs study time",
                    rating = "4.9 ★",
                    highlight = "Young's Slit Physics",
                    summary = "Explore physical light propagation. Young's double-slit experiment interference demonstrates light's dual wave nature, introducing coherent sources, path differences, and constructive phase overlaps.",
                    formulas = listOf(
                        "Fringe Width: β = λD / d",
                        "Intensity: I = I1 + I2 + 2√(I1*I2) * cos(φ)",
                        "Brewster's Angle: n = tan(ip)"
                    ),
                    quizes = listOf(
                        QuizQuestion(
                            question = "Which phenomenon confirms light as a transverse wave?",
                            options = listOf("Refraction", "Polarization", "Interference", "Diffraction"),
                            correctAnswerIndex = 1
                        )
                    )
                )
            )
        ),
        Subject(
            id = "chemistry",
            title = "Organic Chemistry",
            description = "Master Complex Reactants, Chemical Kinetics, and Coordination Complexes.",
            iconRes = "chemistry",
            accentColor = Color(0xFFFF0D87), // Vibrant Pink/Magenta
            totalChapters = 3,
            isInitiallyLocked = true,
            chapters = listOf(
                Chapter(
                    id = "chem_kinetics",
                    title = "Chemical Kinetics",
                    duration = "1.5 hrs study time",
                    rating = "4.7 ★",
                    highlight = "Arrhenius Equations",
                    summary = "Reaction speeds and physical mechanism paths. First-order equations yield logarithmic half-lives independent of concentration, while the Arrhenius energy activation barriers define temp sensitivity.",
                    formulas = listOf(
                        "Integrated Rate (First Order): ln[A] = -k*t + ln[A]0",
                        "Activation Energy Rate: k = A * e^(-Ea / R*T)",
                        "Half Life (First Order): t_1/2 = 0.693 / k"
                    ),
                    quizes = listOf(
                        QuizQuestion(
                            question = "What is the unit of rate constant for a first-order chemical reaction?",
                            options = listOf("M * s^-1", "s^-1", "M^-1 * s^-1", "M^2 * s^-1"),
                            correctAnswerIndex = 1
                        )
                    )
                ),
                Chapter(
                    id = "chem_coordination",
                    title = "Coordination Compounds",
                    duration = "2 hrs study time",
                    rating = "4.6 ★",
                    highlight = "Crystal Field Splitting",
                    summary = "Complex metal-ligand coordination lattices. Understand Werner's coordination vectors, magnetic moment calculations, and Crystal Field Splitting Theory (CFT) explaining stunning deep liquid gemstone colors.",
                    formulas = listOf(
                        "CFSE Octahedral: Δo splitting weightings",
                        "Symmetric Magnetic Moment: μs = √[ n(n + 2) ] Bohr Magnetons"
                    ),
                    quizes = listOf(
                        QuizQuestion(
                            question = "What coordinate shape is represented by dsp2 hybridization?",
                            options = listOf("Tetrahedral", "Square Planar", "Octahedral", "Linear"),
                            correctAnswerIndex = 1
                        )
                    )
                ),
                Chapter(
                    id = "chem_aldehydes",
                    title = "Aldehydes & Carbonyls",
                    duration = "3 hrs study time",
                    rating = "4.9 ★",
                    highlight = "Nucleophilic Additions",
                    summary = "The cornerstone of organic synthesis reactivity. Nucleophilic attack on electrophilic carbonyl carbon double bonds. Learn Aldol condensations, Cannizzaro redox disproportionations, and Grignard reagent pairings.",
                    formulas = listOf(
                        "Nucleophilic Attack: Nu- + R2C=O ⟶ R2C(OH)Nu",
                        "Fehling's red ppt test: R-CHO + 2Cu^2+ + 5OH^- ⟶ R-COO^- + Cu2O(s) + 3H2O"
                    ),
                    quizes = listOf(
                        QuizQuestion(
                            question = "Which compound does NOT undergo Aldol condensation due to lack of alpha-hydrogen?",
                            options = listOf("Acetaldehyde", "Formaldehyde", "Acetone", "Propanal"),
                            correctAnswerIndex = 1
                        )
                    )
                )
            )
        ),
        Subject(
            id = "biology",
            title = "Genetic Bio-Engineering",
            description = "Explore DNA Transcription, Molecular Biotechnology, and Genomics.",
            iconRes = "biology",
            accentColor = Color(0xFF4EEF21), // Glowing Lime/Bio Green
            totalChapters = 3,
            isInitiallyLocked = true,
            chapters = listOf(
                Chapter(
                    id = "bio_genetics",
                    title = "Genetics & Inheritance",
                    duration = "2 hrs study time",
                    rating = "4.9 ★",
                    highlight = "Chromosomal Mapping",
                    summary = "Mendelian genetics, chromosome linkage ratios, and gene cross factors. Learn about mutations, incomplete dominance, sex-linked codominance, pedigree charts, and quantitative molecular inheritance mapping.",
                    formulas = listOf(
                        "Mendelian Dihybrid Ratio: 9:3:3:1",
                        "Recombination Frequency: R = [ Recombinants / Total Offspring ] * 100%"
                    ),
                    quizes = listOf(
                        QuizQuestion(
                            question = "What is the expected genotypic ratio in a standard monohybrid cross?",
                            options = listOf("3:1", "1:2:1", "9:3:3:1", "1:1"),
                            correctAnswerIndex = 1
                        )
                    )
                ),
                Chapter(
                    id = "bio_molecular",
                    title = "Molecular Basis of Life",
                    duration = "3 hrs study time",
                    rating = "5.0 ★",
                    highlight = "DNA Replication Loop",
                    summary = "Deep molecular machinery. View DNA translation ribbons, RNA transcription polymers, genetic codons decoding amino acids, and operon structures regulating microbial enzyme synthesis in vivo.",
                    formulas = listOf(
                        "Chargaff's Base Rule: [A] + [G] = [T] + [C]",
                        "Central Dogma flow: DNA ⟶ RNA ⟶ Protein"
                    ),
                    quizes = listOf(
                        QuizQuestion(
                            question = "Which nitrogenous base is present in RNA instead of Thymine?",
                            options = listOf("Adenine", "Uracil", "Cytosine", "Guanine"),
                            correctAnswerIndex = 1
                        )
                    )
                ),
                Chapter(
                    id = "bio_biotech",
                    title = "Biotechnology Principles",
                    duration = "1.5 hrs study time",
                    rating = "4.8 ★",
                    highlight = "Recombinant Splices",
                    summary = "Recombinant DNA synthesis methods. Explore PCR molecular cycles amplifying genetic markers, restriction endonucleases slicing precision target sites, plasmid insertions, and gel electrophoresis analysis.",
                    formulas = listOf(
                        "PCR amplification formula: DNA Molecules = Initial * 2^Cycles"
                    ),
                    quizes = listOf(
                        QuizQuestion(
                            question = "What thermostable polymerase enzyme is key to PCR cycle amplification?",
                            options = listOf("DNA Ligase", "RNA Polymerase", "Taq Polymerase", "Helicase"),
                            correctAnswerIndex = 2
                        )
                    )
                )
            )
        )
    )

    fun selectSubject(subject: Subject?) {
        _selectedSubject.value = subject
        _selectedChapter.value = null // Reset chapter
    }

    fun selectChapter(chapter: Chapter?) {
        _selectedChapter.value = chapter
    }

    fun selectTab(tabIndex: Int) {
        _currentTab.value = tabIndex
    }

    fun triggerAdSimulation(subject: Subject) {
        _currentAdSubject.value = subject
    }

    fun cancelAdSimulation() {
        _currentAdSubject.value = null
    }

    fun incrementScore() {
        _correctAnswersCount.update { it + 1 }
    }

    fun unlockSubject(subjectId: String) {
        _unlockedSubjects.update { it + subjectId }
        // Select the subject in our active reference if needed
        val match = subjects.firstOrNull { it.id == subjectId }
        if (match != null) {
            _selectedSubject.value = match
        }
    }
}
