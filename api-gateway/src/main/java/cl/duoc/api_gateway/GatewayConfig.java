package cl.duoc.api_gateway;

import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RequestPredicates;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

@Configuration
public class GatewayConfig {

    @Bean
    public RouterFunction<ServerResponse> inventarioRoute() {
        return GatewayRouterFunctions.route("inventario")
                .route(RequestPredicates.path("/api/v1/inventario/**"),
                        HandlerFunctions.http("http://localhost:8803"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> usuariosRoute() {
        return GatewayRouterFunctions.route("usuarios")
                .route(RequestPredicates.path("/api/v1/usuarios/**"),
                        HandlerFunctions.http("http://localhost:8801"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> catalogoRoute() {
        return GatewayRouterFunctions.route("catalogo")
                .route(RequestPredicates.path("/api/v1/catalogo/**"),
                        HandlerFunctions.http("http://localhost:8802"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> marcasRoute() {
        return GatewayRouterFunctions.route("marcas")
                .route(RequestPredicates.path("/api/v1/marcas/**"),
                        HandlerFunctions.http("http://localhost:8802"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> ordenesRoute() {
        return GatewayRouterFunctions.route("ordenes")
                .route(RequestPredicates.path("/api/v1/ordenes/**"),
                        HandlerFunctions.http("http://localhost:8804"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> pagosRoute() {
        return GatewayRouterFunctions.route("pagos")
                .route(RequestPredicates.path("/api/v1/pagos/**"),
                        HandlerFunctions.http("http://localhost:8805"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> enviosRoute() {
        return GatewayRouterFunctions.route("envios")
                .route(RequestPredicates.path("/api/v1/envios/**"),
                        HandlerFunctions.http("http://localhost:8806"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> tallerRoute() {
        return GatewayRouterFunctions.route("taller")
                .route(RequestPredicates.path("/api/v1/taller/**"),
                        HandlerFunctions.http("http://localhost:8807"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> notificacionesRoute() {
        return GatewayRouterFunctions.route("notificaciones")
                .route(RequestPredicates.path("/api/v1/notificaciones/**"),
                        HandlerFunctions.http("http://localhost:8808"))
                .build();
    }
}