package com.dotin.integration;

import io.cucumber.datatable.DataTable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * @author h.ghahramanzadeh on  12/26/2025 
 */
public class TestUtils {

    public static Map<String, String> convertDataTableToMap(DataTable dataTable) {
        List<String> keys = dataTable.row(0);
        List<String> values = dataTable.row(1);
        Map<String, String> res = new LinkedHashMap<>();
        for (int i = 0; i < keys.size(); i++) {
            res.put(keys.get(i), values.get(i));
        }
        return res;
    }

    public static Map<String, List<String>> convertDataTableToMultiValueMap(DataTable dataTable) {
        List<List<String>> rows = dataTable.asLists();
        List<String> keys = rows.getFirst();

        Map<String, List<String>> bodyParams = new LinkedHashMap<>();

        rows.stream()
                .skip(1)
                .forEach(row -> {
                    for (int i = 0; i < keys.size(); i++) {
                        String value = row.get(i);
                        if (value != null && !value.isBlank()) {
                            bodyParams.computeIfAbsent(keys.get(i), k -> new ArrayList<>())
                                    .add(value);
                        }
                    }
                });

        return bodyParams;
    }
}
