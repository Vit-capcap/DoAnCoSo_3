package com.example.doan.Page_Acc

import java.text.SimpleDateFormat
import java.util.Locale

class Fun_Check_Information_User {

    fun check_data_EditUser(
        name: String,
        birthday: String,
        sex: String,
        address: String,

        setNameError: (Boolean) -> Unit,
        setBirthdayError: (Boolean) -> Unit,
        setSexError: (Boolean) -> Unit,
        setAddressError: (Boolean) -> Unit,

        setNameErrorMsg: (String) -> Unit,
        setBirthdayErrorMsg: (String) -> Unit,
        setSexErrorMsg: (String) -> Unit,
        setAddressErrorMsg: (String) -> Unit,

        ): Boolean {
        var isValid = true

        if (name.isBlank()) {
            setNameError(true)
            setNameErrorMsg("Vui lòng nhập tên của bạn")
            isValid = false
        } else if (name.any { it.isDigit() }) {
            setNameError(true)
            setNameErrorMsg("Tên không được chứa số")
            isValid = false
        } else {
            setNameError(false)
            setNameErrorMsg("")
        }

        if (birthday.isBlank()) {
            setBirthdayError(true)
            setBirthdayErrorMsg("Vui lòng nhập ngày sinh của bạn")
            isValid = false
        }else if(!isValidDate(birthday)){
            setBirthdayError(true)
            setBirthdayErrorMsg("Vui lòng nhập đúng định dạng yyyy-MM-dd")
            isValid = false
        }else {
            setBirthdayError(false)
            setBirthdayErrorMsg("")
        }

        if(sex.isBlank()){
            setSexError(true)
            setSexErrorMsg("Vui lòng nhập giới tính")
            isValid = false
        }else if (sex != "Nam" && sex != "Nữ" && sex != "Khác") {
            setSexError(true)
            setSexErrorMsg("Bạn chỉ được chọn Nam, Nữ hoặc Khác $sex")
            isValid = false
        }else{
            setSexError(false)
            setSexErrorMsg("")
        }

        if (address.isBlank()) {
            setAddressError(true)
            setAddressErrorMsg("Vui lòng nhập giới tính")
            isValid = false
        }else {
            setAddressError(false)
            setAddressErrorMsg("")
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