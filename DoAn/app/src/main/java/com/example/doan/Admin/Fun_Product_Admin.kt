package com.example.doan.Admin

import android.content.Context
import android.net.Uri
import android.util.Base64

class Fun_Product_Admin {
    fun check(
        name_sp: String,
        so_luong_sp: String,
        price_sp: String,
        price_old_sp: String,
        xuat_xu_sp: String,
        mota_sp: String,
        thongsokythua_sp: String,

        image1String: String?,
        image2String: String?,
        image3String: String?,
        image4String: String?,
        image5String: String?,
        image6String: String?,

        setNameError: (Boolean) -> Unit,
        setSoluongError: (Boolean) -> Unit,
        setPriceError: (Boolean) -> Unit,
        setPriceoldError: (Boolean) -> Unit,
        setXuatxuError: (Boolean) -> Unit,
        setMotaError: (Boolean) -> Unit,
        setThongsokythuatError: (Boolean) -> Unit,

        setImg1Error: (Boolean) -> Unit,
        setImg2Error: (Boolean) -> Unit,
        setImg3Error: (Boolean) -> Unit,
        setImg4Error: (Boolean) -> Unit,
        setImg5Error: (Boolean) -> Unit,
        setImg6Error: (Boolean) -> Unit,

        setNameErrorMsg: (String) -> Unit,
        setSoluongErrorMsg: (String) -> Unit,
        setPriceErrorMsg: (String) -> Unit,
        setPriceoldErrorMsg: (String) -> Unit,
        setXuatxuErrorMsg: (String) -> Unit,
        setMotaErrorMsg: (String) -> Unit,
        setThongsokythuatErrorMsg: (String) -> Unit

    ): Boolean {

        var isValid = true

        //Tên sản phẩm
        if (name_sp.isBlank()) {
            setNameError(true)
            setNameErrorMsg("Vui lòng nhập tên sản phẩm")
            isValid = false
        } else {
            setNameError(false)
            setNameErrorMsg("")
        }

        // Số lượng
        val soLuongInt = so_luong_sp.toIntOrNull()
        if (so_luong_sp.isBlank()) {
            setSoluongError(true)
            setSoluongErrorMsg("Vui lòng nhập số lượng")
            isValid = false
        } else if (soLuongInt == null) {
            setSoluongError(true)
            setSoluongErrorMsg("Định dạng giá trị chưa đúng")
            isValid = false
        } else if (soLuongInt < 0){
            setSoluongError(true)
            setSoluongErrorMsg("Giá trị phải lớn hơn hoặc bằng 0")
            isValid = false
        } else {
            setSoluongError(false)
            setSoluongErrorMsg("")
        }

        // Giá mới
        val priceDouble = price_sp.toDoubleOrNull()
        if (priceDouble != null) {
            if (priceDouble < 0) {
                setPriceError(true)
                setPriceErrorMsg("Giá trị phải lớn hơn hoặc bằng 0")
                isValid = false
            } else {
                setPriceError(false)
                setPriceErrorMsg("")
            }
        }else{
            setPriceError(true)
            setPriceErrorMsg("Định dạng giá trị chưa đúng")
            isValid = false
        }

        // Giá cũ: phải lớn hơn hoặc bằng 0
        val price_oldDouble = price_old_sp.toDoubleOrNull()
        if (price_oldDouble != null) {
            if (price_oldDouble < 0) {
                setPriceoldError(true)
                setPriceoldErrorMsg("Giá trị phải lớn hơn hoặc bằng 0")
                isValid = false
            }else if(price_oldDouble < priceDouble!!){
                setPriceoldError(true)
                setPriceoldErrorMsg("Giá trị cũ phải lớn hơn giá trị mới")
                isValid = false
            }
            else {
                setPriceoldError(false)
                setPriceoldErrorMsg("")
            }
        }else{
            setPriceoldError(true)
            setPriceoldErrorMsg("Định dạng giá trị chưa đúng")
            isValid = false
        }

        // Xuất xứ: không rỗng
        if (xuat_xu_sp.isBlank()) {
            setXuatxuError(true)
            setXuatxuErrorMsg("Vui lòng nhập xuất xứ")
            isValid = false
        } else {
            setXuatxuError(false)
            setXuatxuErrorMsg("")
        }

        // Thông tin mô tả: không rỗng và có độ dài tối thiểu
        if (thongsokythua_sp.isBlank()) {
            setThongsokythuatError(true)
            setThongsokythuatErrorMsg("Vui lòng nhập thông tin mô tả")
            isValid = false
        } else if (thongsokythua_sp.length < 10) {
            setThongsokythuatError(true)
            setThongsokythuatErrorMsg("Thông tin mô tả phải từ 10 ký tự trở lên")
            isValid = false
        } else {
            setThongsokythuatError(false)
            setThongsokythuatErrorMsg("")
        }

        // Thông tin mô tả: không rỗng và có độ dài tối thiểu
        if (mota_sp.isBlank()) {
            setMotaError(true)
            setMotaErrorMsg("Vui lòng nhập thông tin mô tả")
            isValid = false
        } else if (mota_sp.length < 10) {
            setMotaError(true)
            setMotaErrorMsg("Thông tin mô tả phải từ 10 ký tự trở lên")
            isValid = false
        } else {
            setMotaError(false)
            setMotaErrorMsg("")
        }


        if(image1String.isNullOrEmpty()){
            setImg1Error(true)
            isValid = false
        }else{
            setImg1Error(false)
        }
        if(image2String.isNullOrEmpty()){
            setImg2Error(true)
            isValid = false
        }else{
            setImg2Error(false)
        }
        if(image3String.isNullOrEmpty()){
            setImg3Error(true)
            isValid = false
        }else{
            setImg3Error(false)
        }

        if(image4String.isNullOrEmpty()){
            setImg4Error(true)
            isValid = false
        }else{
            setImg4Error(false)
        }
        if(image5String.isNullOrEmpty()){
            setImg5Error(true)
            isValid = false
        }else{
            setImg5Error(false)
        }
        if(image6String.isNullOrEmpty()){
            setImg6Error(true)
            isValid = false
        }else{
            setImg6Error(false)
        }

        return isValid
    }
}
