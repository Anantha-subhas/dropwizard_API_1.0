data class Employee(
    val id: String = generateId(),
    var firstName: String,
    var lastName: String,
    var role: Role,
    var reportTo: SupervisorRole,
    var department: Department
)
{
    companion object {
        private var idCounter = 1

        fun generateId(): String {
            return "E" + idCounter++.toString().padStart(3, '0')
        }
    }
}

