import com.fasterxml.jackson.module.kotlin.KotlinModule
import io.dropwizard.Application
import io.dropwizard.setup.Environment

class EmployeeApplication : Application<Configuration>() {

    override fun run(configuration: Configuration, environment: Environment) {
        environment.jersey().register(EmployeeResource())
        environment.objectMapper.registerModule(KotlinModule())
    }
}


fun main(args: Array<String>) {
    EmployeeApplication().run(*args)
}
