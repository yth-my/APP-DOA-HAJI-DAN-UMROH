package com.doahajidanumroh.kmh.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.OpenInBrowser
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.doahajidanumroh.kmh.ui.theme.Emerald100
import com.doahajidanumroh.kmh.ui.theme.Emerald800
import com.doahajidanumroh.kmh.ui.theme.Emerald900
import com.doahajidanumroh.kmh.ui.theme.GoldLight

private const val URL_PORSI = "https://haji.go.id/estimasi-keberangkatan"

/**
 * Menu terpisah Cek Nomor Porsi Haji.
 * Halaman resmi Kemenhaj ditampilkan DI DALAM aplikasi (WebView).
 * Perlu internet; captcha tetap diselesaikan pengguna di halaman resmi itu.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CekPorsiScreen() {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current

    var nomorPorsi by remember { mutableStateOf("") }
    var showWeb by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var loadError by remember { mutableStateOf<String?>(null) }
    var webViewRef by remember { mutableStateOf<android.webkit.WebView?>(null) }

    BackHandler(enabled = showWeb) {
        val wv = webViewRef
        if (wv != null && wv.canGoBack()) wv.goBack() else showWeb = false
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0.dp),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Cek Nomor Porsi Haji",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "Estimasi keberangkatan resmi Kemenhaj • haji.go.id",
                            style = MaterialTheme.typography.bodySmall,
                            color = GoldLight
                        )
                    }
                },
                navigationIcon = {
                    if (showWeb) {
                        IconButton(
                            onClick = { showWeb = false },
                            modifier = Modifier.testTag("btn_tutup_cek_porsi")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Kembali",
                                tint = Color.White
                            )
                        }
                    }
                },
                actions = {
                    if (showWeb) {
                        IconButton(
                            onClick = {
                                clipboard.setText(AnnotatedString(nomorPorsi))
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(URL_PORSI)))
                            },
                            modifier = Modifier.testTag("btn_buka_browser_porsi")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.OpenInBrowser,
                                contentDescription = "Buka di Browser",
                                tint = Color.White
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Emerald900)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (!showWeb) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(CircleShape)
                                        .background(Emerald100)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Search,
                                        contentDescription = null,
                                        tint = Emerald800,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                Column {
                                    Text(
                                        text = "Cek Nomor Porsi Haji",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "Estimasi keberangkatan resmi Kemenhaj • perlu internet",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            OutlinedTextField(
                                value = nomorPorsi,
                                onValueChange = { input ->
                                    nomorPorsi = input.filter { it.isDigit() }.take(10)
                                },
                                label = { Text("Nomor Porsi Haji (10 digit)") },
                                placeholder = { Text("Contoh: 1300xxxxxx") },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                supportingText = {
                                    Text(
                                        if (nomorPorsi.isEmpty()) "Tertera di SPPH dan bukti setoran awal BPIH"
                                        else "${nomorPorsi.length}/10 digit"
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("input_nomor_porsi")
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Button(
                                onClick = {
                                    // Nomor porsi disalin otomatis, tinggal tempel di halaman resmi
                                    clipboard.setText(AnnotatedString(nomorPorsi))
                                    loadError = null
                                    isLoading = true
                                    showWeb = true
                                },
                                enabled = nomorPorsi.length == 10,
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Emerald800),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("btn_cek_porsi")
                            ) {
                                Icon(Icons.Filled.Search, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Cek Estimasi Keberangkatan")
                            }
                            Text(
                                text = "Halaman resmi haji.go.id ditampilkan di dalam aplikasi. Nomor porsi disalin otomatis — tempel di kolom nomor porsi, selesaikan captcha, lalu ketuk Cek Estimasi. Hasilnya menampilkan nama, kabupaten/kota, provinsi, dan perkiraan tahun keberangkatan. Estimasi dapat berubah mengikuti kuota dan regulasi. Layanan ini gratis; waspadai pihak yang meminta bayaran untuk mempercepat keberangkatan.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                lineHeight = 18.sp,
                                modifier = Modifier.padding(top = 10.dp)
                            )
                        }
                    }
                }
            } else {
                Text(
                    text = "Ini halaman resmi Kementerian Haji dan Umrah yang ditampilkan di dalam aplikasi (perlu internet). Nomor porsi $nomorPorsi sudah disalin — tempel di kolom nomor porsi, selesaikan captcha, lalu ketuk Cek Estimasi. Hasil menampilkan nama, kabupaten/kota, provinsi, dan perkiraan tahun keberangkatan; estimasi dapat berubah mengikuti kuota dan regulasi.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 18.sp,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                )

                if (isLoading) {
                    LinearProgressIndicator(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("loading_cek_porsi"),
                        color = Emerald800
                    )
                }

                if (loadError != null) {
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = "Halaman resmi gagal dimuat di dalam aplikasi. Periksa koneksi internet Anda, lalu coba lagi — atau buka lewat browser.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                lineHeight = 18.sp
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(
                                    onClick = {
                                        loadError = null
                                        isLoading = true
                                        webViewRef?.loadUrl(URL_PORSI)
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Emerald800),
                                    modifier = Modifier.testTag("btn_coba_lagi_porsi")
                                ) { Text("Coba Lagi") }
                                OutlinedButton(
                                    onClick = {
                                        clipboard.setText(AnnotatedString(nomorPorsi))
                                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(URL_PORSI)))
                                    },
                                    modifier = Modifier.testTag("btn_cadangan_browser_porsi")
                                ) { Text("Buka di Browser") }
                            }
                        }
                    }
                }

                AndroidView(
                    factory = { ctx ->
                        android.webkit.WebView(ctx).apply {
                            webViewRef = this
                            settings.javaScriptEnabled = true
                            settings.domStorageEnabled = true
                            settings.loadWithOverviewMode = true
                            settings.useWideViewPort = true
                            webViewClient = object : android.webkit.WebViewClient() {
                                override fun onPageStarted(
                                    view: android.webkit.WebView?,
                                    url: String?,
                                    favicon: android.graphics.Bitmap?
                                ) {
                                    isLoading = true
                                }

                                override fun onPageFinished(
                                    view: android.webkit.WebView?,
                                    url: String?
                                ) {
                                    isLoading = false
                                }

                                override fun onReceivedError(
                                    view: android.webkit.WebView?,
                                    request: android.webkit.WebResourceRequest?,
                                    error: android.webkit.WebResourceError?
                                ) {
                                    if (request?.isForMainFrame == true) {
                                        isLoading = false
                                        loadError = error?.description?.toString() ?: "Gagal memuat"
                                    }
                                }

                                override fun shouldOverrideUrlLoading(
                                    view: android.webkit.WebView?,
                                    request: android.webkit.WebResourceRequest?
                                ): Boolean {
                                    val target = request?.url ?: return false
                                    val host = target.host ?: ""
                                    // Tetap di dalam aplikasi untuk situs resmi haji.go.id
                                    return if (host == "haji.go.id" || host.endsWith(".haji.go.id")) {
                                        false
                                    } else {
                                        try {
                                            ctx.startActivity(Intent(Intent.ACTION_VIEW, target))
                                        } catch (_: Exception) {
                                        }
                                        true
                                    }
                                }
                            }
                            loadUrl(URL_PORSI)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .testTag("webview_cek_porsi")
                )
            }
        }
    }
}
