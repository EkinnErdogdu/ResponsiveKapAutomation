package utils;


import org.json.JSONArray;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

public class CompanySorter {
    public static void sortAndWrite() throws Exception {

        InputStream inputStream = CompanySorter.class.getClassLoader().getResourceAsStream("kap_data.json");
        if (inputStream == null) {
            throw new FileNotFoundException("kap_data.json bulunamadı. resources klasörüne koyduğundan emin ol.");
        }

        String jsonData = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        JSONArray array = new JSONArray(jsonData);

        List<Object> sortedByName = array.toList().stream()
                .sorted(Comparator.comparing(o -> ((Map<?, ?>) o).get("kapTitle").toString()))
                .collect(Collectors.toList());


        List<Object> sortedByDate = array.toList().stream()
                .sorted(Comparator.comparing(o -> ((Map<?, ?>) o).get("publishDate").toString()))
                .collect(Collectors.toList());


        List<Object> sortedByIndex = array.toList().stream()
                .sorted(Comparator.comparing(o -> Long.parseLong(((Map<?, ?>) o).get("disclosureIndex").toString())))
                .collect(Collectors.toList());

        StringBuilder sb = new StringBuilder();
        sb.append("===== A-Z Şirket ismine göre =====\n");
        for (Object o : sortedByName) {
            sb.append(((Map<?, ?>) o).get("kapTitle")).append("\n");
        }

        sb.append("\n===== Tarihe Göre (Eski -> Yeni) =====\n");
        for (Object o : sortedByDate) {
            sb.append(((Map<?, ?>) o).get("publishDate")).append(" - ").append(((Map<?, ?>) o).get("kapTitle")).append("\n");
        }

        sb.append("\n===== Endeks Numara Artan Şekilde =====\n");
        for (Object o : sortedByIndex) {
            sb.append(((Map<?, ?>) o).get("disclosureIndex")).append(" - ").append(((Map<?, ?>) o).get("kapTitle")).append("\n");
        }


        String outputPath = "src/test/resources/sorted_output.txt";
        Files.write(Paths.get(outputPath), sb.toString().getBytes(StandardCharsets.UTF_8));

        System.out.println("Sıralama tamamlandı, dosya: " + outputPath);
    }
}
