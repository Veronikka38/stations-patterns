package com.bsut.stations.report;

import com.bsut.stations.model.Station;

import java.util.List;

/**
 * Отчёт о станциях в форматах text, csv, html.
 * Сейчас — цепочка if. На этапе 4 заменим на Strategy.
 */
public class ReportPrinter {

    public String print(List<Station> stations, String format) {
        if ("text".equals(format)) {
            StringBuilder sb = new StringBuilder("Stations:\n");
            for (Station s : stations) {
                sb.append(s.getName()).append(" (").append(s.getType())
                        .append(", tracks=").append(s.getTracks()).append(")\n");
            }
            return sb.toString();
        } else if ("csv".equals(format)) {
            StringBuilder sb = new StringBuilder("name,type,tracks\n");
            for (Station s : stations) {
                sb.append(s.getName()).append(",").append(s.getType())
                        .append(",").append(s.getTracks()).append("\n");
            }
            return sb.toString();
        } else if ("html".equals(format)) {
            StringBuilder sb = new StringBuilder("<table>");
            for (Station s : stations) {
                sb.append("<tr><td>").append(s.getName())
                        .append("</td><td>").append(s.getType())
                        .append("</td><td>").append(s.getTracks()).append("</td></tr>");
            }
            sb.append("</table>");
            return sb.toString();
        }
        throw new IllegalArgumentException("Unknown format: " + format);
    }
}