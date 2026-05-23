package com.example.demo.controller;

import com.example.demo.ItemVenda;
import com.example.demo.Venda;
import com.example.demo.repository.*;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/api/faturas")
public class FaturaController {

    @Autowired
    private VendaRepository vendaRepository;

    

    // === PDF ===
    // Gera a fatura em formato PDF com base no ID da venda
    @GetMapping("/pdf/{id}")
    public ResponseEntity<byte[]> faturaPdf(@PathVariable Long id) {
        Venda venda = vendaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venda não encontrada"));

        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            Document document = new Document();
            PdfWriter.getInstance(document, out);
            document.open();

            Font fontTitle = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            Font font = FontFactory.getFont(FontFactory.HELVETICA, 12);

            // Cabeçalho do PDF
            document.add(new Paragraph("Fatura Nº " + venda.getId(), fontTitle));
            document.add(new Paragraph("Data: " + venda.getData().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), font));
            document.add(new Paragraph("Utilizador: " + venda.getUtilizador().getUsername(), font));
            document.add(new Paragraph(" "));

            // Tabela de itens da venda
            PdfPTable table = new PdfPTable(3);
            table.setWidthPercentage(100);
            table.addCell("Produto");
            table.addCell("Qtd");
            table.addCell("Preço");

            double total = 0;
            for (ItemVenda item : venda.getItens()) {
                double subtotal = item.getProduto().getPreco() * item.getQuantidade();
                total += subtotal;
                table.addCell(item.getProduto().getNome());
                table.addCell(String.valueOf(item.getQuantidade()));
                table.addCell("€" + String.format("%.2f", subtotal));
            }

            document.add(table);
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Total: €" + String.format("%.2f", total), fontTitle));
            document.close();

            // Configura os headers da resposta HTTP para exibir o PDF no browser
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDisposition(ContentDisposition.inline().filename("fatura_" + id + ".pdf").build());

            return new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.OK);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
