package com.example.agenda_de_contactos

class Agenda {
    private val contactos: MutableList<Contacto> = mutableListOf();


    fun agregarContacto(nombre: String, telefono: String) {
        if(nombre.isEmpty() || telefono.isEmpty()){
            println("El nombre y telefono no pueden estar vacios")
        }
        else{
            contactos.add(Contacto(nombre,telefono));
        }
    }

    fun mostrarTodosLosContactos(){
        if(contactos.isEmpty()){
            println("Sin contactos");
        }
        else{
            println("Contactos: ");
            contactos.forEach{ println("${it.nombre} - ${it.telefono}")};
        }
    }

    fun buscarContactos(nombre: String):Contacto?{
        return contactos.find { it.nombre.equals(nombre, ignoreCase = true) };
    }
}