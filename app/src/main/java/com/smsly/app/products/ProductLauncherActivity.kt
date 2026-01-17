package com.smsly.app.products

import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.smsly.app.ui.screens.products.ProductDetailScreen
import com.smsly.app.ui.theme.SMSLYTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProductLauncherActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Get the product ID from the activity-alias metadata
        val productId = getProductIdFromAlias()
        
        setContent {
            SMSLYTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ProductDetailScreen(
                        productId = productId,
                        onNavigateBack = { finish() }
                    )
                }
            }
        }
    }
    
    private fun getProductIdFromAlias(): String {
        return try {
            val activityInfo = packageManager.getActivityInfo(
                componentName,
                PackageManager.GET_META_DATA
            )
            activityInfo.metaData?.getString("product_id") ?: "sms"
        } catch (e: Exception) {
            "sms"
        }
    }
}
