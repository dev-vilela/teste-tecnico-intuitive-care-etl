package br.com.ansetl.reader;

import br.com.ansetl.model.Despesa;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {
    public static List<Despesa> read(String path,
                                     String trimestre,
                                     String ano) {

        List<Despesa> list = new ArrayList<>();

        try {

            Workbook workbook =
                    WorkbookFactory.create(
                            new FileInputStream(path));

            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                String cnpj = row.getCell(0).toString();
                String razao = row.getCell(1).toString();
                double valor =
                        row.getCell(2).getNumericCellValue();

                list.add(new Despesa(
                        cnpj, razao, trimestre, ano, valor));
            }

            workbook.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
