package juego;

import notificaciones.abstraccion.Notificacion;
import notificaciones.abstraccion.NotificacionBasica;
import notificaciones.abstraccion.NotificacionUrgente;
import notificaciones.canales.CanalConsola;
import notificaciones.canales.CanalCorreo;
import notificaciones.implementacion.CanalNotificacion;
import contexto.InstanciaElemento;
import fabrica.FabricaElementosArena;
import base.RegistroCombate;
import extensiones.Exportable;
import extensiones.Imprimible;
import extensiones.InformeRecompensa;
import roles.RolAlquimista;
import roles.RolCombatiente;
import roles.RolEstratega;
import delegado.DelegadoNegocioClasificacion;
import delegado.LocalizadorServicioNegocio;
import simulacion.ServicioClasificacionSimulado;
import simulacion.ServicioClasificacionSimulado.EntradaClasificacion;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BossRush {
    private final Scanner entrada;
    private final Cazador cazador;
    private final List<Jefe> jefes;
    private final CanalNotificacion canalConsola = new CanalConsola();
    private final CanalNotificacion canalCorreo = new CanalCorreo("gremio-bravo@bossrush.local");
    private final FabricaElementosArena fabricaArena = new FabricaElementosArena();
    private final ServicioClasificacionSimulado servicioClasificacion =
            new ServicioClasificacionSimulado();
    private final DelegadoNegocioClasificacion delegadoClasificacion =
            new DelegadoNegocioClasificacion(
                    new LocalizadorServicioNegocio(servicioClasificacion), 1);

    public BossRush(Scanner entrada, Cazador cazador) {
        this.entrada = entrada;
        this.cazador = cazador;
        this.jefes = new ArrayList<>();
        jefes.add(new Jefe("Centinela de Hierro", 110));
        jefes.add(new Jefe("Bruja del Eclipse", 150));
        jefes.add(new Jefe("Dragón del Último Amanecer", 190));
    }

    public void iniciar() {
        System.out.println("\n=== BOSS RUSH: TORNEO DE LAS TRES CORONAS ===");
        cazador.obtenerPersona().asignarRol(new RolCombatiente());
        cazador.obtenerPersona().asignarRol(new RolEstratega());
        cazador.obtenerPersona().asignarRol(new RolAlquimista());
        System.out.println("Roles iniciales activos: Combatiente, Estratega y Alquimista.");
        Notificacion bienvenida = new NotificacionBasica(canalConsola);
        bienvenida.enviar("Bienvenido, " + cazador.obtenerNombre() + ". El gremio ya registra tu intento.");

        int victorias = 0;
        for (Jefe jefe : jefes) {
            if (!combateContra(jefe)) {
                NotificacionUrgente aviso = new NotificacionUrgente(canalConsola);
                aviso.enviar("Derrota final. " + cazador.obtenerNombre() + " será recordado como aspirante.");
                new NotificacionBasica(canalCorreo).enviar(
                        "Reporte de intento: el cazador " + cazador.obtenerNombre() + " cayó ante " + jefe.obtenerNombre() + ".");
                mostrarResultadoClasificacion(
                        delegadoClasificacion.consultarClasificacion());
                return;
            }
            victorias++;
        }
        NotificacionBasica victoria = new NotificacionBasica(canalConsola);
        victoria.enviar("VICTORIA TOTAL. " + cazador.obtenerNombre() + " derrotó a los tres jefes.");
        NotificacionBasica correoVictoria = new NotificacionBasica(canalCorreo);
        correoVictoria.enviar("¡Nuevo récord del cazador " + cazador.obtenerNombre() +
                "! Ruta completada con " + victorias + " victorias.");
        mostrarResultadoClasificacion(delegadoClasificacion.consultarClasificacion());
    }

    private boolean combateContra(Jefe jefe) {
        System.out.println("\n------------------------------------------------");
        System.out.println("APARECE: " + jefe.obtenerNombre() + " (vida " + jefe.obtenerVida() + ")");
        mostrarArena(jefe);
        int rondas = 0;
        RegistroCombate registro = new RegistroCombate(
                "COM-" + (jefes.indexOf(jefe) + 1),
                cazador.obtenerNombre(),
                jefe.obtenerNombre(),
                0,
                false);
        registro.registrarExtension(Exportable.class,
                new InformeRecompensa("Recompensa disponible al completar " + jefe.obtenerNombre() + "."));
        if (jefes.indexOf(jefe) == 1) {
            registro.registrarExtension(Imprimible.class,
                    new InformeRecompensa("Consejo táctico: usa pociones antes de fase crítica."));
        }
        while (cazador.estaVivo() && jefe.estaVivo()) {
            rondas++;
            mostrarEstado(jefe);
            System.out.println("1. Ataque normal");
            System.out.println("2. Ataque especial (necesita 100 de energía)");
            System.out.println("3. Usar poción");
            System.out.println("4. Consultar extensiones del registro de combate");
            System.out.println("5. Consultar y gestionar roles activos");
            System.out.println("6. Ejecutar operaciones de los roles activos");
            System.out.println("7. Consultar o probar el servicio de clasificación");
            System.out.print("Elige una acción: ");
            String opcion = entrada.nextLine().trim();

            if ("1".equals(opcion)) {
                jefe.recibirDanio(cazador.atacar());
                new NotificacionBasica(canalConsola).enviar(
                        cazador.obtenerNombre() + " golpea a " + jefe.obtenerNombre() + ".");
            } else if ("2".equals(opcion)) {
                int dano = cazador.ataqueEspecial();
                if (dano == 0) {
                    new NotificacionUrgente(canalConsola).enviar(
                            "Ataque especial bloqueado: energía insuficiente.");
                    continue;
                }
                jefe.recibirDanio(dano);
                new NotificacionUrgente(canalCorreo).enviar(
                        cazador.obtenerNombre() + " ejecutó el ataque especial contra " + jefe.obtenerNombre() + ".");
            } else if ("3".equals(opcion)) {
                if (!cazador.usarPocion()) {
                    new NotificacionUrgente(canalConsola).enviar(
                            "No puedes usar poción ahora.");
                    continue;
                }
                new NotificacionBasica(canalCorreo).enviar(
                        cazador.obtenerNombre() + " usó una poción de gremio.");
            } else if ("4".equals(opcion)) {
                registro.obtenerExtension(Exportable.class).ifPresentOrElse(
                        exportable -> System.out.println("Registro disponible: " + exportable.exportar()),
                        () -> System.out.println("Extensión Exportable no disponible."));
                registro.obtenerExtension(Imprimible.class).ifPresentOrElse(
                        imprimible -> imprimible.imprimirEnConsola(),
                        () -> System.out.println("Extensión Imprimible no disponible en este registro."));
                continue;
            } else if ("5".equals(opcion)) {
                gestionarRoles();
                continue;
            } else if ("6".equals(opcion)) {
                ejecutarOperacionesDeRoles(jefe);
                continue;
            } else if ("7".equals(opcion)) {
                gestionarServicioClasificacion();
                continue;
            } else {
                new NotificacionUrgente(canalConsola).enviar("Acción no válida.");
                continue;
            }

            if (jefe.pasoAFaseCritica()) {
                new NotificacionUrgente(canalConsola).enviar(
                        jefe.obtenerNombre() + " entró en fase crítica.");
                new NotificacionUrgente(canalCorreo).enviar(
                        "Fase crítica detectada en " + jefe.obtenerNombre() + ". El gremio está alerta.");
                mostrarArena(jefe);
            }

            if (jefe.estaVivo()) {
                int dano = jefe.atacar();
                if (jefe.puedeUsarAtaqueDefinitivo() && jefe.obtenerVida() > 0) {
                    dano += 12;
                    new NotificacionUrgente(canalConsola).enviar(
                            "¡ATAQUE DEFINITIVO! " + jefe.obtenerNombre() + " desata toda su furia.");
                    new NotificacionUrgente(canalCorreo).enviar(
                            "Ataque definitivo de " + jefe.obtenerNombre() + " registrado por el mensajero.");
                }
                cazador.recibirDanio(dano);
            }
        }

        if (jefe.estaVivo()) {
            return false;
        }
        RegistroCombate victoriaCombate = new RegistroCombate(
                "COM-" + (jefes.indexOf(jefe) + 1),
                cazador.obtenerNombre(),
                jefe.obtenerNombre(),
                rondas,
                true);
        victoriaCombate.registrarExtension(Exportable.class,
                new InformeRecompensa("Victoria confirmada tras " + rondas + " rondas."));
        System.out.println(victoriaCombate.obtenerResumenPrincipal());
        victoriaCombate.obtenerExtension(Exportable.class).ifPresent(
                exportable -> System.out.println("Exportación disponible: " + exportable.exportar()));
        int puntuacion = Math.max(100, 1000 - (rondas * 25) + cazador.obtenerVida());
        mostrarResultadoClasificacion(delegadoClasificacion.registrarDerrotaJefe(
                cazador.obtenerNombre(), jefe.obtenerNombre(), rondas, puntuacion));
        new NotificacionBasica(canalConsola).enviar(
                "Victoria sobre " + jefe.obtenerNombre() + ".");
        new NotificacionBasica(canalCorreo).enviar(
                "El gremio confirma la victoria sobre " + jefe.obtenerNombre() + ".");
        return true;
    }

    private void gestionarRoles() {
        System.out.println("\nRoles activos:");
        cazador.obtenerPersona().obtenerRoles().forEach(rol ->
                System.out.println("- " + rol.obtenerNombre()));
        System.out.println("1. Añadir/alternar Combatiente");
        System.out.println("2. Añadir/alternar Estratega");
        System.out.println("3. Añadir/alternar Alquimista");
        System.out.println("4. Retirar un rol");
        System.out.println("5. Volver");
        System.out.print("Elige una operación: ");
        String opcion = entrada.nextLine().trim();
        if ("1".equals(opcion)) {
            cazador.obtenerPersona().asignarRol(new RolCombatiente());
            System.out.println("Combatiente activo.");
        } else if ("2".equals(opcion)) {
            cazador.obtenerPersona().asignarRol(new RolEstratega());
            System.out.println("Estratega activo.");
        } else if ("3".equals(opcion)) {
            cazador.obtenerPersona().asignarRol(new RolAlquimista());
            System.out.println("Alquimista activo.");
        } else if ("4".equals(opcion)) {
            System.out.print("Retirar (1) Combatiente, (2) Estratega o (3) Alquimista: ");
            String rol = entrada.nextLine().trim();
            boolean retirado = false;
            if ("1".equals(rol)) {
                retirado = cazador.obtenerPersona().quitarRol(RolCombatiente.class);
            } else if ("2".equals(rol)) {
                retirado = cazador.obtenerPersona().quitarRol(RolEstratega.class);
            } else if ("3".equals(rol)) {
                retirado = cazador.obtenerPersona().quitarRol(RolAlquimista.class);
            }
            System.out.println(retirado ? "Rol retirado." : "Ese rol no estaba activo.");
        }
    }

    private void ejecutarOperacionesDeRoles(Jefe jefe) {
        System.out.println("\nEjecutando operaciones de roles activos:");
        cazador.obtenerPersona().obtenerRol(RolCombatiente.class).ifPresentOrElse(
                rol -> {
                    int dano = rol.ejecutarDuelo(cazador, jefe);
                    System.out.println("Combatiente ejecuta Duelo: " + dano + " de daño.");
                },
                () -> System.out.println("Combatiente no activo."));
        cazador.obtenerPersona().obtenerRol(RolEstratega.class).ifPresentOrElse(
                rol -> System.out.println("Estratega analiza: " + rol.analizarPatron(jefe)),
                () -> System.out.println("Estratega no activo."));
        cazador.obtenerPersona().obtenerRol(RolAlquimista.class).ifPresentOrElse(
                rol -> {
                    if (rol.prepararPocion(cazador)) {
                        System.out.println("Alquimista usa una poción y restaura vida.");
                    } else {
                        System.out.println("Alquimista no puede usar una poción ahora.");
                    }
                },
                () -> System.out.println("Alquimista no activo."));
    }

    private void gestionarServicioClasificacion() {
        System.out.println("\nServicio local de clasificación:");
        System.out.println("1. Registrar una marca válida");
        System.out.println("2. Consultar clasificación");
        System.out.println("3. Simular servicio indisponible");
        System.out.println("4. Simular falla interna");
        System.out.println("5. Restablecer servicio disponible");
        System.out.print("Elige una operación: ");
        String opcion = entrada.nextLine().trim();

        if ("1".equals(opcion)) {
            String marca = "OFICIAL-" + cazador.obtenerNombre().toUpperCase()
                    + "-" + System.currentTimeMillis();
            mostrarResultadoClasificacion(
                    delegadoClasificacion.validarMarcaOficial(marca));
            System.out.println("Marca probada: " + marca);
        } else if ("2".equals(opcion)) {
            mostrarResultadoClasificacion(
                    delegadoClasificacion.consultarClasificacion());
        } else if ("3".equals(opcion)) {
            servicioClasificacion.configurarModo(
                    ServicioClasificacionSimulado.ModoServicio.INDISPONIBLE);
            mostrarResultadoClasificacion(
                    delegadoClasificacion.consultarClasificacion());
        } else if ("4".equals(opcion)) {
            servicioClasificacion.configurarModo(
                    ServicioClasificacionSimulado.ModoServicio.FALLA);
            mostrarResultadoClasificacion(
                    delegadoClasificacion.consultarClasificacion());
        } else if ("5".equals(opcion)) {
            servicioClasificacion.configurarModo(
                    ServicioClasificacionSimulado.ModoServicio.DISPONIBLE);
            System.out.println("Servicio restablecido: disponible.");
        } else {
            System.out.println("Operación cancelada.");
        }
    }

    private void mostrarResultadoClasificacion(
            DelegadoNegocioClasificacion.ResultadoDelDelegado resultado) {
        if (resultado.exitoso()) {
            System.out.println("[SERVICIO OK] " + resultado.mensaje());
            if (resultado.datos() instanceof List<?> entradas) {
                entradas.forEach(entrada ->
                        System.out.println("- " + entrada));
            }
        } else {
            System.out.println("[SERVICIO ERROR CONTROLADO] " + resultado.mensaje());
        }
    }

    private void mostrarEstado(Jefe jefe) {
        System.out.println("\nCazador: " + cazador.obtenerNombre()
                + " | Vida " + cazador.obtenerVida()
                + " | Energía " + cazador.obtenerEnergiaEspecial()
                + " | Pociones " + cazador.obtenerPociones());
        System.out.println("Jefe: " + jefe.obtenerNombre()
                + " | Vida " + jefe.obtenerVida());
    }

    private void mostrarArena(Jefe jefe) {
        List<InstanciaElemento> elementos = new ArrayList<>();
        String[] tipos = {"Pilar", "Antorcha", "Runa", "Pinchos"};
        for (int indice = 0; indice < 24; indice++) {
            String tipo = tipos[indice % tipos.length];
            int x = 2 + (indice % 8) * 9;
            int y = 2 + (indice / 8) * 3;
            elementos.add(new InstanciaElemento(
                    fabricaArena.obtener(tipo),
                    x,
                    y,
                    indice % 5 == 0));
        }
        System.out.println("\nArena reutilizando el patrón Flyweight:");
        elementos.forEach(elemento -> elemento.renderizar());
        System.out.println("Instancias únicas compartidas: "
                + fabricaArena.obtenerConteoInstanciasUnicas()
                + " | Referencias de escenario: " + elementos.size()
                + " | Jefe: " + jefe.obtenerNombre());
    }
}
