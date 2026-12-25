package com.doahajidanumroh.kmh.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.OpenInBrowser
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.doahajidanumroh.kmh.ui.theme.Emerald800
import com.doahajidanumroh.kmh.ui.theme.Emerald900
import com.doahajidanumroh.kmh.ui.theme.GoldLight

private const val URL_PORSI = "https://haji.go.id/estimasi-keberangkatan"

/**
 * Menu Cek Porsi: langsung menampilkan halaman resmi Kemenhaj
 * Estimasi Keberangkatan DI DALAM aplikasi (WebView layar penuh),
 * tanpa layar input perantara. Nomor porsi tersimpan (bila ada)
 * disalin otomatis, tinggal tempel. Perlu internet; captcha tetap
 * diselesaikan pengguna di halaman resmi itu.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CekPorsiScreen(nomorPorsiTersimpan: String = "") {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current

    val nomorPorsi = remember(nomorPorsiTersimpan) {
        nomorPorsiTersimpan.filter { it.isDigit() }.take(10)
    }
    var isLoading by remember { mutableStateOf(true) }
    var loadError by remember { mutableStateOf<String?>(null) }
    var webViewRef by remember { mutableStateOf<android.webkit.WebView?>(null) }

    // Nomor porsi tersimpan disalin otomatis, tinggal tempel di halaman resmi
    LaunchedEffect(nomorPorsi) {
        if (nomorPorsi.length == 10) {
            clipboard.setText(AnnotatedString(nomorPorsi))
        }
    }

    BackHandler {
        val wv = webViewRef
        if (wv != null && wv.canGoBack()) wv.goBack()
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
                            text = "Halaman resmi Kemenhaj • haji.go.id",
                            style = MaterialTheme.typography.bodySmall,
                            color = GoldLight
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            if (nomorPorsi.length == 10) {
                                clipboard.setText(AnnotatedString(nomorPorsi))
                            }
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
            Text(
                text = if (nomorPorsi.length == 10) {
                    "Ini halaman resmi Kementerian Haji dan Umrah yang ditampilkan di dalam aplikasi (perlu internet). Nomor porsi $nomorPorsi sudah disalin — tempel di kolom nomor porsi, selesaikan captcha, lalu ketuk Cek Estimasi. Hasil menampilkan nama, kabupaten/kota, provinsi, dan perkiraan tahun keberangkatan; estimasi dapat berubah mengikuti kuota dan regulasi."
                } else {
                    "Ini halaman resmi Kementerian Haji dan Umrah yang ditampilkan di dalam aplikasi (perlu internet). Masukkan nomor porsi 10 digit Anda di kolom nomor porsi, selesaikan captcha, lalu ketuk Cek Estimasi. Hasil menampilkan nama, kabupaten/kota, provinsi, dan perkiraan tahun keberangkatan; estimasi dapat berubah mengikuti kuota dan regulasi. Nomor porsi tertera di SPPH dan bukti setoran awal BPIH."
                },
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
                                    if (nomorPorsi.length == 10) {
                                        clipboard.setText(AnnotatedString(nomorPorsi))
                                    }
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
