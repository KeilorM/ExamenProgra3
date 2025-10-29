/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

/**
 *
 * @author munoz
 */


import java.time.OffsetDateTime;
import java.time.format.DateTimeParseException;

public class Formatter {
    public static String isoDate(String iso) {
        if (iso == null) return "—";
        try { return OffsetDateTime.parse(iso).toLocalDate().toString(); }
        catch (DateTimeParseException e) { return iso; }
    }
}

