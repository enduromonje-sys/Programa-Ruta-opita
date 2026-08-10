package com.mycompany.prueba.principal;

import com.mycompany.prueba.dao.LugarDAO;
import com.mycompany.prueba.dao.UsuarioDAO;
import com.mycompany.prueba.modelo.Lugar;
import com.mycompany.prueba.modelo.Usuario;

public class Main {

    public static void main(String[] args) {

        LugarDAO lugarDAO = new LugarDAO();
        UsuarioDAO usuarioDAO = new UsuarioDAO();

        // =====================================================
        //                 PRUEBAS DE LUGARES
        // =====================================================

        System.out.println();
        System.out.println("==============================================");
        System.out.println("              CRUD DE LUGARES");
        System.out.println("==============================================");

        // 1. LISTAR LUGARES

        System.out.println();
        System.out.println("--------------- LISTAR LUGARES ---------------");

        for (Lugar lugar : lugarDAO.listar()) {

            System.out.println("ID: " + lugar.getId());
            System.out.println("Nombre: " + lugar.getNombre());
            System.out.println("Municipio: " + lugar.getMunicipio());
            System.out.println("Categoría: " + lugar.getCategoria());
            System.out.println("Descripción: " + lugar.getDescripcion());
            System.out.println("----------------------------------------------");
        }

        // 2. AGREGAR LUGAR

        System.out.println();
        System.out.println("--------------- AGREGAR LUGAR ----------------");

        Lugar nuevoLugar = new Lugar(
                "Parque Natural Tayrona",
                "Santa Marta",
                "Naturaleza",
                "Parque natural ubicado en la costa Caribe de Colombia."
        );

        lugarDAO.guardar(nuevoLugar);

        // 3. BUSCAR LUGAR

        System.out.println();
        System.out.println("--------------- BUSCAR LUGAR -----------------");

        Lugar lugarEncontrado = lugarDAO.buscarPorId(2);

        if (lugarEncontrado != null) {

            System.out.println("Lugar encontrado:");
            System.out.println(lugarEncontrado);

        } else {

            System.out.println("Lugar no encontrado.");
        }

        // 4. ACTUALIZAR LUGAR

        System.out.println();
        System.out.println("--------------- ACTUALIZAR LUGAR -------------");

        Lugar lugarActualizar = lugarDAO.buscarPorId(2);

        if (lugarActualizar != null) {

            lugarActualizar.setNombre("Termales de Rivera - Actualizado");
            lugarActualizar.setMunicipio("Rivera");
            lugarActualizar.setCategoria("Turismo");
            lugarActualizar.setDescripcion(
                    "Destino turístico del Huila reconocido por sus aguas termales."
            );

            lugarDAO.actualizar(lugarActualizar);

        } else {

            System.out.println("No se encontró el lugar para actualizar.");
        }

        // 5. COMPROBAR ACTUALIZACIÓN

        System.out.println();
        System.out.println("----------- COMPROBAR ACTUALIZACIÓN -----------");

        Lugar lugarActualizado = lugarDAO.buscarPorId(2);

        if (lugarActualizado != null) {

            System.out.println(lugarActualizado);

        } else {

            System.out.println("No se encontró el lugar actualizado.");
        }

        // 6. ELIMINAR LUGAR

        System.out.println();
        System.out.println("--------------- ELIMINAR LUGAR ----------------");

        lugarDAO.eliminar(2);

        // 7. COMPROBAR ELIMINACIÓN

        System.out.println();
        System.out.println("--------- COMPROBAR ELIMINACIÓN ----------------");

        Lugar lugarEliminado = lugarDAO.buscarPorId(2);

        if (lugarEliminado == null) {

            System.out.println("El lugar fue eliminado correctamente.");

        } else {

            System.out.println("El lugar todavía existe.");
        }

        // =====================================================
        //                 PRUEBAS DE USUARIOS
        // =====================================================

        System.out.println();
        System.out.println("==============================================");
        System.out.println("              CRUD DE USUARIOS");
        System.out.println("==============================================");

        // 8. LISTAR USUARIOS

        System.out.println();
        System.out.println("--------------- LISTAR USUARIOS --------------");

        for (Usuario usuario : usuarioDAO.listar()) {

            System.out.println("Nombre: " + usuario.getNombre());
            System.out.println("Clave: " + usuario.getClave());
            System.out.println("----------------------------------------------");
        }

        // 9. AGREGAR USUARIO

        System.out.println();
        System.out.println("--------------- AGREGAR USUARIO ---------------");

        Usuario nuevoUsuario = new Usuario(
                "felipe",
                "12345"
        );

        usuarioDAO.guardar(nuevoUsuario);

        // 10. BUSCAR USUARIO

        System.out.println();
        System.out.println("--------------- BUSCAR USUARIO ----------------");

        Usuario usuarioEncontrado =
                usuarioDAO.buscarPorNombre("felipe");

        if (usuarioEncontrado != null) {

            System.out.println("Usuario encontrado:");
            System.out.println("Nombre: " + usuarioEncontrado.getNombre());
            System.out.println("Clave: " + usuarioEncontrado.getClave());

        } else {

            System.out.println("Usuario no encontrado.");
        }

        // 11. ACTUALIZAR USUARIO

        System.out.println();
        System.out.println("--------------- ACTUALIZAR USUARIO -------------");

        Usuario usuarioActualizado = new Usuario(
                "felipe_actualizado",
                "67890"
        );

        usuarioDAO.actualizar(
                "felipe",
                usuarioActualizado
        );

        // 12. COMPROBAR ACTUALIZACIÓN

        System.out.println();
        System.out.println("---------- COMPROBAR ACTUALIZACIÓN -------------");

        Usuario usuarioVerificado =
                usuarioDAO.buscarPorNombre("felipe_actualizado");

        if (usuarioVerificado != null) {

            System.out.println("Usuario encontrado:");
            System.out.println("Nombre: " + usuarioVerificado.getNombre());
            System.out.println("Clave: " + usuarioVerificado.getClave());

        } else {

            System.out.println("Usuario actualizado no encontrado.");
        }

        // 13. ELIMINAR USUARIO

        System.out.println();
        System.out.println("--------------- ELIMINAR USUARIO ----------------");

        usuarioDAO.eliminar("felipe_actualizado");

        // 14. COMPROBAR ELIMINACIÓN

        System.out.println();
        System.out.println("--------- COMPROBAR ELIMINACIÓN ----------------");

        Usuario usuarioEliminado =
                usuarioDAO.buscarPorNombre("felipe_actualizado");

        if (usuarioEliminado == null) {

            System.out.println(
                    "El usuario fue eliminado correctamente."
            );

        } else {

            System.out.println(
                    "El usuario todavía existe."
            );
        }

        // =====================================================
        //                    FINAL
        // =====================================================

        System.out.println();
        System.out.println("==============================================");
        System.out.println("          TODAS LAS PRUEBAS FINALIZADAS");
        System.out.println("==============================================");
    }
}