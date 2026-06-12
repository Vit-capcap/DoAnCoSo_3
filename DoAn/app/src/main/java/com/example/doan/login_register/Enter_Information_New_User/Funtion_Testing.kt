package com.example.doan.login_register.Enter_Information_New_User

import java.text.SimpleDateFormat
import java.util.Locale

class Funtion_Testing {

    fun validateForm(
        name: String,
        phone: String,
        day: String,
        add: String,
        sex: String,
        setNameError: (Boolean) -> Unit,
        setPhoneError: (Boolean) -> Unit,
        setDayError: (Boolean) -> Unit,
        setAddError: (Boolean) -> Unit,
        setSexError: (Boolean) -> Unit,
        setNameErrorMsg: (String) -> Unit,
        setPhoneErrorMsg: (String) -> Unit,
        setDayErrorMsg: (String) -> Unit,
        setAddErrorMsg: (String) -> Unit,
        setSexErrorMsg: (String) -> Unit

    ): Boolean {
        var isValid = true

        // Tên: không rỗng và không chứa số
        if (name.isBlank()) {
            setNameError(true)
            setNameErrorMsg("Vui lòng nhập họ tên")
            isValid = false
        } else if (name.any { it.isDigit() }) {
            setNameError(true)
            setNameErrorMsg("Tên không được chứa số")
            isValid = false
        } else {
            setNameError(false)
            setNameErrorMsg("")
        }

        // Số điện thoại: không rỗng, chỉ chứa số
        if (phone.isBlank()) {
            setPhoneError(true)
            setPhoneErrorMsg("Vui lòng nhập số điện thoại")
            isValid = false
        } else if (!phone.all { it.isDigit() }) {
            setPhoneError(true)
            setPhoneErrorMsg("Số điện thoại chỉ được chứa số")
            isValid = false
        } else {
            setPhoneError(false)
            setPhoneErrorMsg("")
        }

        // Địa chỉ
        if (add.isBlank()) {
            setAddError(true)
            setAddErrorMsg("Vui lòng nhập địa chỉ")
            isValid = false
        } else {
            setAddError(false)
            setAddErrorMsg("")
        }

        // Giới tính
        if (sex.isBlank()) {
            setSexError(true)
            setSexErrorMsg("Vui lòng chọn giới tính")
            isValid = false
        } else {
            setSexError(false)
            setSexErrorMsg("")
        }

        // Ngày sinh
        if (day.isBlank()) {
            setDayError(true)
            setDayErrorMsg("Vui lòng nhập ngày sinh")
            isValid = false
        } else if (!isValidDate(day)) {
            setDayError(true)
            setDayErrorMsg("Ngày sinh không hợp lệ (YYYY-MM-DD)")
            isValid = false
        } else {
            setDayError(false)
            setDayErrorMsg("")
        }

        return isValid
    }

    fun isValidDate(dateStr: String): Boolean {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()) // Đúng định dạng
        sdf.isLenient = false
        return try {
            sdf.parse(dateStr)
            true
        } catch (e: Exception) {
            false
        }
    }

}
