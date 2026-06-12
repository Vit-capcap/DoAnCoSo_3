package com.example.doan

import android.content.Context
import android.graphics.*
import android.graphics.pdf.PdfDocument
import android.os.Environment
import android.widget.Toast
import androidx.core.content.ContextCompat
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

fun generateInvoicePdf(context: Context) {
    val pdfDocument = PdfDocument()
    val pageInfo = PdfDocument.PageInfo.Builder(300, 600, 1).create()
    val page = pdfDocument.startPage(pageInfo)
    val canvas = page.canvas

    val paint = Paint().apply {
        color = Color.BLACK
        textSize = 12f
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }

    var y = 25

    fun drawLine(text: String) {
        canvas.drawText(text, 10f, y.toFloat(), paint)
        y += 20
    }

    // Nội dung hóa đơn
    drawLine("CỬA HÀNG CÔNG NGHỆ ABC")
    drawLine("-------------------------------")
    drawLine("Mã HĐ: HD001")
    drawLine("Ngày: 15/05/2025")
    drawLine("Khách hàng: Nguyễn Văn A")
    drawLine("-------------------------------")
    drawLine("Laptop Dell           15.000.000đ")
    drawLine("Chuột không dây         300.000đ")
    drawLine("Tai nghe Bluetooth      500.000đ")
    drawLine("-------------------------------")
    drawLine("Tổng cộng:           15.800.000đ")
    drawLine("Thanh toán:          15.800.000đ")
    drawLine("-------------------------------")
    drawLine("CẢM ƠN QUÝ KHÁCH!")

    pdfDocument.finishPage(page)

    // Đường dẫn lưu file PDF
    val directory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
    val file = File(directory, "hoa_don_HD001.pdf")

    try {
        pdfDocument.writeTo(FileOutputStream(file))
        Toast.makeText(context, "Đã lưu hóa đơn vào: ${file.absolutePath}", Toast.LENGTH_LONG).show()
    } catch (e: IOException) {
        e.printStackTrace()
        Toast.makeText(context, "Lỗi khi lưu hóa đơn: ${e.message}", Toast.LENGTH_LONG).show()
    }

    pdfDocument.close()
}
