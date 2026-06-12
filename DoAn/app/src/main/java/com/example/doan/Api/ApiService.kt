package com.example.doan.Api

import com.example.doan.Data.Ressponse.BillResponse
import com.example.doan.Data.Ressponse.LoginResponse
import com.example.doan.Data.Ressponse.ProductResponse
import com.example.doan.Data.Ressponse.RegisterResponse
import com.example.doan.Data.Bill_Fun_Response.Bill_ListResponse
import com.example.doan.Data.Bill_Fun_Response.Bill_Search
import com.example.doan.Data.Data.TypeProduct
import com.example.doan.Data.Product_Fun_Response.Product_IDSP_Response
import com.example.doan.Data.Ressponse.RevenueResponse
import com.example.doan.Data.Ressponse.ShoppingResponse
import com.example.doan.Data.Ressponse.TypeProductResponse
import com.example.doan.Data.Ressponse.UserResponse
import com.example.doan.Data.Revenue_Fun_Response.IDRevenue_Response
import com.example.doan.Data.Shopping_Fun_Response.Shopping_ListID_Response
import com.example.doan.Data.TypeProduct_IDTYPE_Response.TypeProduct_IDTYPE_Response
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {
    @FormUrlEncoded
    @POST("Register_Acc.php")
    //Đăng ký tài khoản
    suspend fun register_acc(
        @Field("id_acc") id_acc: String,
        @Field("email") email: String,
        @Field("password") password: String
    ): Response<RegisterResponse>

    //Đăng ký thông tin người dùng
    @FormUrlEncoded
    @POST("Register_Information.php")
    suspend fun register_information(
        @Field("Id_acc") id_acc: String,
        @Field("Email") email: String,
        @Field("Name") name: String,
        @Field("Phone") phone: String,
        @Field("Sex") sex: String,
        @Field("Birthday") day: String,
        @Field("Address") add: String,
        @Field("Img") imgString: String
    ): Response<RegisterResponse>

    //Cập nhật thông tin người dùng
    @FormUrlEncoded
    @POST("Update_User.php")
    suspend fun update_user(
        @Field("Id_acc") id_acc: String,
        @Field("Email") email: String,
        @Field("Name") name: String,
        @Field("Phone") phone: String,
        @Field("Sex") sex: String,
        @Field("Birthday") day: String,
        @Field("Address") add: String,
        @Field("Img") img: String
    ): Response<UserResponse>


    //Đăng nhập
    @GET("Login_Acc.php")
    suspend fun login_acc(
        @Query("Email") email: String
    ): Response<LoginResponse>

    //Kiểm tra Email đã tồn tại hay chưa
    @GET("Check_Acc.php")
    suspend fun checkEmailExists(
        @Query("Email") email: String
    ): Response<LoginResponse>
    //Show Data Product
    @GET("GET_Product_By_ID.php")
    suspend fun getProduct(
        @Query("Id_sp") id_sp: String
    ): Response<ProductResponse>
    //Search Product
    @GET("SEARCH_Product.php")
    suspend fun search_product(
        @Query("Search") search: String,
        @Query("Name_sp") name_sp: String,
        @Query("Id_type") id_type: String,
        @Query("Min_Price") min_price: String,
        @Query("Max_Price") max_price: String
    ): Response<ProductResponse>
    //Show Data Shopping
    @GET("GET_Shopping.php")
    suspend fun getShopping(
        @Query("Id_acc") id_acc: String,
        @Query("Id_shopping") id_shopping: String,
    ): Response<ShoppingResponse>

    //Add Shopping (Thêm giỏ hàng)
    @FormUrlEncoded
    @POST("ADD_Shopping.php")
    suspend fun add_shopping(
        @Field("Id_sp") id_sp: String,
        @Field("Id_acc") id_acc: String,
        @Field("So_luong_shopping") so_luong_shopping: Int,
        @Field("Price_shopping") price_shopping: Double,
        @Field("Day_shopping") day_shopping: String
    ): Response<ShoppingResponse>

    //Thêm sản phẩm mới
    @FormUrlEncoded
    @POST("Add_Product.php")
    suspend fun add_product(
        @Field("Name_sp") name_sp: String,
        @Field("Id_type") id_type: String,
        @Field("Price") price_sp: Double,
        @Field("Gia_cu") price_old_sp: Double,
        @Field("So_luong") so_luong_sp: Int,
        @Field("Img_sp_1") img1: String,
        @Field("Img_sp_2") img2: String,
        @Field("Img_sp_3") img3: String,
        @Field("Img_sp_4") img4: String,
        @Field("Img_sp_5") img5: String,
        @Field("Img_sp_6") img6: String,
        @Field("Xuat_su") xuat_su_sp: String,
        @Field("Thong_so_ky_thuat_sp") thongsokythuat_sp: String,
        @Field("Mo_ta_sp") mota_sp: String
    ): Response<RegisterResponse>

    //Update thông tin Product
    @FormUrlEncoded
    @POST("Update_Product.php")
    suspend fun update_product(
        @Field("Id_sp") id_sp: String,
        @Field("Name_sp") name_sp: String,
        @Field("Price") price_sp: Double,
        @Field("Gia_cu") price_old_sp: Double,
        @Field("So_luong") so_luong_sp: Int,
        @Field("Img_sp_1") img1: String,
        @Field("Img_sp_2") img2: String,
        @Field("Img_sp_3") img3: String,
        @Field("Img_sp_4") img4: String,
        @Field("Img_sp_5") img5: String,
        @Field("Img_sp_6") img6: String,
        @Field("Xuat_su") xuat_su_sp: String,
        @Field("Thong_so_ky_thuat_sp") thongsokythuat_sp: String,
        @Field("Mo_ta_sp") mota_sp: String
    ): Response<UserResponse>

    //Xóa sản Product
    @FormUrlEncoded
    @POST("Delete_Product.php")
    suspend fun delete_product(
        @Field("Id_sp") id_sp: String
    ): Response<ProductResponse>



    @GET("GET_User.php")
    suspend fun getUser(
        @Query("id_acc") id_acc: String
    ): Response<UserResponse>

    //Nhập Id_acc để tìm kiếm Id_bill và số dòng có Id_acc đó
    @GET("Show_IDBill_and_Count.php")
    suspend fun show_idbillandcount(
        @Query("Id_acc") id_acc: String
    ): Response<Bill_ListResponse>

    //Nhập Id_acc và Id_bill để in ra toàn bộ dữ liệu có 2 thông tin đó
    @GET("Search_DataBill_IDBill_and_IDUser.php")
    suspend fun databill_idbill_iduser(
        @Query("Id_acc") id_acc: String,
        @Query("Id_bill") id_bill: String
    ): Response<BillResponse>

    //Nhập Id_acc để tìm kiếm Id_bill và số dòng có Id_acc đó
    @GET("Search_Bill.php")
    suspend fun search_data_bill(
        @Query("Id_acc") id_acc: String,
        @Query("Search") search: String
    ): Response<Bill_Search>

    //Nhập Id_bill để hiển thị toàn bộ thông tin Bill
    @GET("Show_Bill.php")
    suspend fun show_bill(
        @Query("Id_bill") id_bill: String
    ): Response<BillResponse>

    //Lấy ra list all id_bill
    @GET("Show_List_AllIDBill.php") suspend fun list_all_idbill(): Response<Bill_ListResponse>

    //Add Bill (Mua hàng thành công taạo háo đơn)
    @FormUrlEncoded
    @POST("ADD_Bill.php")
    suspend fun add_bill(
        @Field("Day_mua") day_mua: String,
        @Field("Day_nhan") day_nhan: String,

        @Field("Id_sp") id_sp: String,
        @Field("Name_sp") name_sp: String,
        @Field("Img_sp_1") img_sp: String,
        @Field("Type_sp") type_sp: String,
        @Field("So_luong") so_luong: Int,
        @Field("Price") price: Double,

        @Field("Id_acc") id_acc: String,
        @Field("Email") email: String,
        @Field("Phone") phone: String,
        @Field("Address") address: String,

        @Field("Payment_method") payment_method: String,
        @Field("Price_sp") price_sp: Double,
        @Field("Price_ship") price_ship: Double,
        @Field("Price_total") price_total: Double
    ): Response<BillResponse>

    //
    @GET("SEARCH_Bill.php")
    suspend fun search_bill(
        @Query("Id_acc") id_acc: String,
        @Query("Id_bill") id_bill: String,
        @Query("Search") search: String,
    ): Response<BillResponse>

    @GET("GET_Bill.php")
    suspend fun getBill(
        @Query("Id_bill") id_bill: String
    ): Response<BillResponse>


    //Tìm kiếm danh sách Id_sp trong bảng Revenue
    @GET("Show_IDRevenue_and_Count.php")
    suspend fun search_list_id_revenue(): Response<IDRevenue_Response>

    //Nhập Id_sp để lấy thông tin Revenue
    @GET("Show_Revenue.php")
    suspend fun show_revenue(
        @Query("Id_sp") id_sp: String,
    ): Response<RevenueResponse>

    //Nhập Id_sp để lấy thông tin Revenue
    @GET("Calculate_Revenue.php")
    suspend fun search_revenue_DayMonthYearIdsp(
        @Query("Day") day: String,
        @Query("Month") month: String,
        @Query("Year") year: String,
        @Query("Id_sp") id_sp: String
    ): Response<IDRevenue_Response>

    //Nhập Id_acc để lấy List ID_shopping
    @GET("List_IDShopping_enter_IDAcc.php")
    suspend fun show_list_IDShopping_enter_IDAcc(
        @Query("Id_acc") id_acc: String,
    ): Response<Shopping_ListID_Response>

    //Nhập Id_acc và Id_shopping để lấy thông tin Của Shopping
    @GET("Show_Shopping_enter_IdAcc_and_IdShopping.php")
    suspend fun show_DataShopping_enter_IdAccandIdShopping(
        @Query("Id_acc") id_acc: String,
        @Query("Id_shopping") id_shopping: String
    ): Response<ShoppingResponse>

    //Nhập Id_shopping để xóa Shopping
    @FormUrlEncoded
    @POST("Delete_Shopping.php")
    suspend fun delete_IDShopping(
        @Field("Id_shopping") id_shopping: String
    ): Response<ShoppingResponse>

//    //Add Bill (Mua hàng thành công taạo háo đơn)
//    @FormUrlEncoded
//    @POST("Add_Shopping.php")
//    suspend fun add_shopping(
//        @Field("Id_sp") id_sp: String,
//        @Field("Id_acc") id_acc: String,
//        @Field("So_luong_shopping") so_luong_shopping: Int,
//        @Field("Price_shopping") price_shopping: Double,
//        @Field("Day_shopping") day_shopping: String
//    ): Response<RegisterResponse>


    //Lấy ra danh sách All ID_SP khi nhập Search
    @GET("Search_SP_PageHome.php")
    suspend fun list_all_idsp(
        @Query("Search") search: String
    ): Response<Product_IDSP_Response>

    //Lấy ra danh sách All ID_SP khi nhập Search
    @GET("List_IDtypeproduct_and_NAMEtypeproduct.php")
    suspend fun list_id_type(): Response<TypeProduct_IDTYPE_Response>

    @GET("Show_TypeProduct.php")
    suspend fun show_name_type(
        @Query("Id_type") id_type: String
    ): Response<TypeProductResponse>

    @GET("SearchDetail_PageSearch.php")
    suspend fun search_PageSearch(
        @Query("Name_sp") name_sp: String,
        @Query("Id_type") id_type: String,
        @Query("Min_Price") min_price: Double,
        @Query("Max_Price") max_price: Double
    ): Response<Product_IDSP_Response>

    //Search in Page_Update_Product for Admin
    @GET("Searcch_IDSP_TYPE_MANE.php")
    suspend fun search_update_admin(
        @Query("Search") search: String
    ): Response<Product_IDSP_Response>

}
