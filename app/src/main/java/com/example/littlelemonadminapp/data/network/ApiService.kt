package com.example.littlelemonadminapp.data.network

import com.example.littlelemonadminapp.data.dto.CategorySendDto
import com.example.littlelemonadminapp.data.dto.ProductSendDto
import com.example.littlelemonadminapp.data.model.Category
import com.example.littlelemonadminapp.data.model.Product
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType

object ApiService {
    private val client = KtorClient.HttpClient
    private const val BASE_URL = "http://10.0.2.2:8080/caffe/admin"


    suspend fun getCategory(): List<Category>{
val response: HttpResponse = client.get("$BASE_URL/category")
        return response.body()
    }

    suspend fun postCategory(category: CategorySendDto): Category {

        val response: HttpResponse = client.post("$BASE_URL/category") {
            contentType(ContentType.Application.Json)
            setBody(category)

        }
        return response.body()
    }

    suspend fun getCategoryList(): List<Category>{
        val response: HttpResponse = client.get ("$BASE_URL/category"){}
            return response.body()


    }
    suspend fun getProductList(): List<Product>{
        val response: HttpResponse = client.get ("$BASE_URL/category"){}
        return response.body()

    }

    suspend fun sendProduct(product: ProductSendDto, id:Long): String{

        return try {


        val response: HttpResponse = client.post("$BASE_URL/product/$id") {
            contentType(ContentType.Application.Json)
            setBody(product)
        }
        //return response.body()
            when(response.status){
                HttpStatusCode.OK->{
                    var createdProduct:Product = response.body()
                    "Product Created ${createdProduct.name}"}
                HttpStatusCode.Conflict->"Already Exists"

                else -> "Unexpected Error ${response.status}"
            }
    }
    catch(e:Exception){
        "NetWork Error Try again"

    }}

}