package com.example.demo.controller;

import com.example.demo.ItemVenda;
import com.example.demo.Produto;
import com.example.demo.Venda;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

@Service
public class FaturaService {

    // Gera um PDF da fatura com base nos dados da venda recebida
    public ByteArrayInputStream gerarFaturaPDF(Venda venda) {
        Document doc = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            // Prepara o documento para escrita em PDF
            PdfWriter.getInstance(doc, out);
            doc.open();

            // Título da fatura
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Paragraph title = new Paragraph("Fatura - Loja de Produtos Alimentares", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            doc.add(title);
            doc.add(Chunk.NEWLINE);

            // Dados do utilizador e da data da venda
            doc.add(new Paragraph("Utilizador: " + venda.getUtilizador().getUsername()));
            doc.add(new Paragraph("Data: " + venda.getData()));
            doc.add(Chunk.NEWLINE);

            // Tabela com produtos vendidos
            PdfPTable table = new PdfPTable(3);
            table.setWidthPercentage(100);
            table.addCell("Produto");
            table.addCell("Quantidade");
            table.addCell("Preço Total");

            double total = 0.0;

            // Adiciona cada item vendido na tabela e soma o total
            for (ItemVenda item : venda.getItens()) {
                Produto p = item.getProduto();
                double subtotal = p.getPreco() * item.getQuantidade();

                table.addCell(p.getNome());
                table.addCell(String.valueOf(item.getQuantidade()));
                table.addCell(String.format("%.2f €", subtotal));

                total += subtotal;
            }

            doc.add(table);
            doc.add(Chunk.NEWLINE);

            // Total final da fatura
            Paragraph totalPara = new Paragraph("Total: " + String.format("%.2f €", total));
            totalPara.setAlignment(Element.ALIGN_RIGHT);
            doc.add(totalPara);

            doc.close();
        } catch (DocumentException e) {
            e.printStackTrace();
        }

        // Retorna o conteúdo do PDF como um fluxo de bytes (para download ou envio via API)
        return new ByteArrayInputStream(out.toByteArray());
    }
}
