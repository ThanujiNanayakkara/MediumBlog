package com.example.mediumblog.service;


import com.example.mediumblog.dto.GetDownloadList;
import com.example.mediumblog.dto.PostExcelDTO;
import com.example.mediumblog.util.Constants;
import com.example.mediumblog.util.ExcelFileTypes;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Component
public class ExcelFileGenerator {

        private SXSSFWorkbook workbook;
        private SXSSFSheet sheet;



        public ExcelFileGenerator() {
            workbook = new SXSSFWorkbook();
        }

        public void writeHeaderLine(String[] headerValues, String sheetName) {
            sheet = workbook.createSheet(sheetName);
            Row rowHeading = sheet.createRow(0);
            CellStyle styleHeading = workbook.createCellStyle();
            XSSFFont fontHeading = (XSSFFont) workbook.createFont();
            fontHeading.setBold(true);
            fontHeading.setFontHeight(10);
            styleHeading.setFont(fontHeading);
            for (int i=0;i<headerValues.length;i++){
                sheet.setColumnWidth(i,7680);
                createCell(rowHeading , i, headerValues[i], styleHeading);
            }

        }

        public void writeDataChunks(int rowPointer, List<?> valueList, ExcelFileTypes excelFileTypes) throws IOException {

            int currentRow = ((rowPointer-1)* (Constants.DATA_CHUNK_SIZE) +1);
            if(currentRow==1){
                writeHeaderLine(excelFileTypes.headerValues().split(","), excelFileTypes.sheetName());
            }
            CellStyle style = workbook.createCellStyle();
            XSSFFont font = (XSSFFont) workbook.createFont();
            font.setFontHeight(10);
            style.setFont(font);
            switch(excelFileTypes.excelType()){
                case Constants.DATA:
                    writeDownloadList(style,valueList,currentRow);
                    break;
                default:
                    break;
            }
        }


        private void createCell(Row row, int columnCount, Object value, CellStyle style) {
            Cell cell = row.createCell(columnCount);
            if (value instanceof Integer) {
                cell.setCellValue((Integer) value);
            } else if (value instanceof Boolean) {
                cell.setCellValue((Boolean) value);
            }else {
                cell.setCellValue((String) value);
            }
            cell.setCellStyle(style);
        }

        public byte[] exportExcel() throws IOException {

            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            workbook.write(byteArrayOutputStream);
            workbook.close();
            return byteArrayOutputStream.toByteArray();
        }


        private void writeDownloadList(CellStyle style, List<?> valueList, int currentRow) {
            for (Object jsonObject : valueList) {
                PostExcelDTO data = (PostExcelDTO) jsonObject;
                int columnCount =0 ;
                Row row = sheet.createRow(currentRow++);
                createCell(row, columnCount++, data.getId().toString(), style);
                createCell(row, columnCount++, data.getTitle(), style);
                createCell(row, columnCount, data.getContent(), style);
            }
        }

}
