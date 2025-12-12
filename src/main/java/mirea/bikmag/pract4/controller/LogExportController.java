package mirea.bikmag.pract4.controller;

import lombok.RequiredArgsConstructor;
import mirea.bikmag.pract4.service.LogExportService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/logs")
@RequiredArgsConstructor
public class LogExportController {
    private final LogExportService logExportService;

    @GetMapping("/export")
    public ResponseEntity<String> export(@RequestParam(defaultValue = "ERROR,DETAIL,STATEMENT") String query,
                                         @RequestParam(defaultValue = "3600") int range,
                                         @RequestParam(defaultValue = "500") int limit) {
        String csv = logExportService.exportCsv(query, limit, range);
        HttpHeaders headers = new HttpHeaders();
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=graylog_export.csv");
        return ResponseEntity.ok().headers(headers).contentType(MediaType.valueOf("text/csv")).body(csv);
    }
}
