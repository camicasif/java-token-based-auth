package com.bnb.util;


public class StringUtils {

    /**
     * Comprueba si un texto tiene longitud y no está vacío.
     *
     * @param text el texto a comprobar
     * @return true si el texto tiene longitud y no está vacío
     */
    public static boolean hasText(String text) {
        return (text != null && !text.trim().isEmpty());
    }

    /**
     * Recorta el texto, si es nulo retorna una cadena vacía.
     *
     * @param text el texto a recortar
     * @return el texto recortado o una cadena vacía si el texto es nulo
     */
    public static String trimToEmpty(String text) {
        return (text == null ? "" : text.trim());
    }

    // Otros métodos útiles se pueden agregar aquí
}
