package com.enterprise.appphotos.data.remotedatasource.retrofit.typicode

import android.content.Context
import com.enterprise.appphotos.data.remotedatasource.retrofit.constant.TypicodeApiConstants
import com.enterprise.appphotos.data.remotedatasource.retrofit.interceptor.NetworkInterceptor
import com.enterprise.appphotos.data.remotedatasource.retrofit.interfaces.TypicodeApi
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class RetrofitTypicode {

    companion object {


        private fun getOkHttpClient(context: Context): OkHttpClient {

            val client = OkHttpClient.Builder()
                .addInterceptor(NetworkInterceptor(context = context))
                .build()

            return client

        }


        private fun getRetrofitTypicode(context: Context): Retrofit {

            val client = getOkHttpClient(context = context)

            val retrofit =
                Retrofit.Builder()
                    .addConverterFactory(GsonConverterFactory.create())
                    .baseUrl(TypicodeApiConstants.BaseUrl)
                    .client(client)
                    .build()

            return retrofit

        }


        fun getRetrofitTypicodeApi(context: Context): TypicodeApi {

            val retrofitTypicode = getRetrofitTypicode(context = context)

            val typicodeApi = retrofitTypicode.create(TypicodeApi::class.java)

            return typicodeApi

        }


    }

}