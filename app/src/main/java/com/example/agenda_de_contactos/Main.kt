package com.example.agenda_de_contactos

fun main() {
    val agenda= Agenda();
    var opcion: Int;

    do {
        println("");
        println("1. Agregar nuevo contacto");
        println("2. Mostrar todos los contactos");
        println("3. Buscar contacto");
        println("4. Salir");
        opcion=readLine()?.toIntOrNull()?:0;

        when(opcion){
            1 -> {
                println("Nombre:")
                val nombre=readLine().orEmpty();
                println("Telefono:")
                val telefono=readLine().orEmpty();
                agenda.agregarContacto(nombre,telefono);
            }
            2-> {
                agenda.mostrarTodosLosContactos();
            }
            3-> {
                println("Ingresa el nombre a buscar:");
                val busq =readLine().orEmpty();
                val res = agenda.buscarContactos(busq);
                if(res!=null){
                    println("Contacto: ${res.nombre} + ${res.telefono}");
                }
                else{
                    println("Contacto no encontrado");
                }
            }
            4->{
                println("SALIENDO...");
            }
            else->{
                println("Opcion invalida");
            }
        }
    }while(opcion!=4);

}