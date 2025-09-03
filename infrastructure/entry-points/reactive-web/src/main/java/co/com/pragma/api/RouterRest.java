package co.com.pragma.api;

import co.com.pragma.api.dto.LoanDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

    private static final String APPLICATION_PATH = "/api/v1/solicitud";

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = APPLICATION_PATH,
                    method = RequestMethod.POST,
                    beanClass = Handler.class,        // <—
                    beanMethod = "listenCreateApplication",        // <—
                    operation = @Operation(
                            operationId = "createApplication",   // <—
                            summary = "Crear un nuevo usuario",
                            requestBody = @RequestBody(
                                    content = @Content(schema = @Schema(implementation = LoanDto.class))
                            ),
                            responses = {
                                    @ApiResponse(responseCode = "201", description = "Solicitud creada exitosamente",
                                            content = @Content(schema = @Schema(implementation = LoanDto.class))),
                                    @ApiResponse(responseCode = "400", description = "Datos inválidos",
                                            content = @Content(schema = @Schema())),
                                    @ApiResponse(responseCode = "500", description = "Error interno",
                                            content = @Content(schema = @Schema()))
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> routerFunction(Handler handler) {
        return route(POST(APPLICATION_PATH), handler::listenCreateApplication);

    }
}
