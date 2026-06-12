package com.example.doan.Revenue

class Fun_Check_Data {

    fun check_Day(day: String): Boolean {
        return try {
            val d = day.toInt()
            d in 1..31 // ngày hợp lệ từ 1 đến 31
        } catch (e: NumberFormatException) {
            false // nếu không phải số nguyên
        }
    }

    fun check_Month(month: String): Boolean {
        return try {
            val m = month.toInt()
            m in 1..12 // ngày hợp lệ từ 1 đến 31
        } catch (e: NumberFormatException) {
            false // nếu không phải số nguyên
        }
    }

    fun check_Year(year: String): Boolean {
        return try {
            val y = year.toInt()
            y > 0
        } catch (e: NumberFormatException) {
            false
        }
    }

    fun check_Day_Month(day: String, month: String): Boolean {
        return try {
            val d = day.toInt()
            val m = month.toInt()

            if (d <= 0 || m <= 0 || m > 12 || d > 31) return false

            val daysInMonth = when (m) {
                1, 3, 5, 7, 8, 10, 12 -> 31
                4, 6, 9, 11 -> 30
                2 -> 29 // KHÔNG xét năm nhuận
                else -> return false
            }

            d <= daysInMonth
        } catch (e: NumberFormatException) {
            false
        }
    }




    fun check_Day_Month_Year(day: String, month: String, year: String): Boolean {
        return try {
            val d = day.toInt()
            val m = month.toInt()
            val y = year.toInt()

            if (d <= 0 || m <= 0 || y <= 0) return false
            if (m > 12 || d > 31) return false

            // Số ngày hợp lệ trong từng tháng
            val daysInMonth = when (m) {
                1, 3, 5, 7, 8, 10, 12 -> 31
                4, 6, 9, 11 -> 30
                2 -> if ((y % 4 == 0 && y % 100 != 0) || (y % 400 == 0)) 29 else 28
                else -> return false
            }

            d <= daysInMonth
        } catch (e: NumberFormatException) {
            false // Nếu người dùng nhập không phải số
        }
    }

}