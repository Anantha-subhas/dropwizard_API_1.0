import javax.ws.rs.*
import javax.ws.rs.core.MediaType
import javax.ws.rs.core.Response

@Path("/employees")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
class EmployeeResource {

    @GET
    fun getAllEmployees(): List<Employee> = EmployeeStore.employees

    @POST
    fun addEmployee(data: EmployeeRequest): Response {
        val newEmployee = Employee(
            firstName = data.firstName,
            lastName = data.lastName,
            role = data.role,
            reportTo = data.reportTo,
            department = data.department
        )
        /*
        {
  "firstName": "Subhas",
  "lastName": "A",
  "role": "DEVELOPER",
  "reportTo": "MANAGER",
  "department": "IT"
}
       */
        EmployeeStore.employees.add(newEmployee)
        // 201 Created then serialized to json, then return that JSON
        println("Employee created: $newEmployee")
        return Response.status(Response.Status.CREATED).entity(newEmployee).build()
    }
    @PUT
    @Path("/{id}")
    fun updateEmployeeById(@PathParam("id") id: String,
        data: EmployeeRequest): Response {
        val employee = EmployeeStore.employees.find { it.id == id }

        if (employee == null) {
            return Response.status(Response.Status.NOT_FOUND)
                .entity(mapOf("error" to "Employee with ID $id not found"))
                .build()
        }

        // Update fields
        employee.firstName = data.firstName
        employee.lastName = data.lastName
        employee.role = data.role
        employee.reportTo = data.reportTo
        employee.department = data.department

        return Response.ok(employee).build()
    }

}

data class EmployeeRequest(
    var firstName: String,
    var lastName: String,
    var role: Role,
    var reportTo: SupervisorRole,
    var department: Department
)
