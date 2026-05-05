package cn;

import an.PixelValidatorBody;
import android.net.Uri;
import android.util.Log;
import bn.PixelValidatorResponse;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.ovolab.asw.consumer2.network.network.auth.AppHeadersInterceptor;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import v30.h;
import x60.d;

/* JADX INFO: compiled from: RestClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcn/a;", "", "<init>", "()V", "Lan/a;", "postBody", "Lbn/b;", "b", "(Lan/a;)Lbn/b;", "Landroid/net/Uri$Builder;", "uriBuilder", "", "a", "(Landroid/net/Uri$Builder;)Ljava/lang/String;", "Ljava/lang/String;", "pixelValidatorUrl", "discovery-android-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String pixelValidatorUrl = "https://tools.bloomreach.com/pixel-validator/validatePixel";

    public final String a(Uri.Builder uriBuilder) throws Exception {
        HttpsURLConnection httpsURLConnection;
        int responseCode;
        s.i(uriBuilder, "uriBuilder");
        b bVar = new b();
        while (bVar.c()) {
            try {
                uriBuilder.scheme(Constants.SCHEME);
                uriBuilder.authority(ym.a.f90898a.e().getPixelUrlByRegion());
                uriBuilder.appendPath("pix.gif");
                URL url = new URL(uriBuilder.build().toString());
                Log.i("Submit Pixel ", uriBuilder.toString());
                URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection());
                s.g(uRLConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                httpsURLConnection = (HttpsURLConnection) uRLConnection;
                httpsURLConnection.setRequestMethod("GET");
                httpsURLConnection.setRequestProperty("Cache-Control", "no-cache");
                httpsURLConnection.setRequestProperty("User-Agent", "Bloomreach/1.0.19 " + System.getProperty("http.agent"));
                httpsURLConnection.setDefaultUseCaches(false);
                httpsURLConnection.setUseCaches(false);
                httpsURLConnection.connect();
                responseCode = httpsURLConnection.getResponseCode();
                Log.i("SubmitPixel", "responseCode: " + responseCode);
            } catch (Exception e11) {
                Log.e("SubmitPixel", "Error: " + e11.getLocalizedMessage());
                bVar.a();
            }
            if (200 <= responseCode && responseCode < 300) {
                InputStream inputStream = httpsURLConnection.getInputStream();
                s.h(inputStream, "conn.inputStream");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, d.UTF_8), 8192);
                try {
                    String strC = h.c(bufferedReader);
                    v30.b.a(bufferedReader, null);
                    inputStream.close();
                    return strC;
                } finally {
                }
            } else {
                if (400 <= responseCode && responseCode < 500) {
                    return null;
                }
                bVar.a();
            }
        }
        return null;
    }

    public final PixelValidatorResponse b(PixelValidatorBody postBody) {
        s.i(postBody, "postBody");
        try {
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(this.pixelValidatorUrl).openConnection());
            s.g(uRLConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnection;
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setRequestProperty("Content-Type", AppHeadersInterceptor.ACCEPT_HEADER_VALUE);
            httpsURLConnection.setRequestProperty(AppHeadersInterceptor.ACCEPT_HEADER_KEY, AppHeadersInterceptor.ACCEPT_HEADER_VALUE);
            ro.s sVar = new ro.s();
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            s.h(outputStream, "conn.outputStream");
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, Constants.ENCODING);
            outputStreamWriter.write(sVar.v(postBody));
            outputStreamWriter.flush();
            outputStreamWriter.close();
            outputStream.close();
            httpsURLConnection.connect();
            int responseCode = httpsURLConnection.getResponseCode();
            if (200 > responseCode || responseCode >= 300) {
                Log.e("PixelValidator", "PixelValidator failure with response code " + httpsURLConnection.getResponseCode());
            } else {
                InputStream inputStream = httpsURLConnection.getInputStream();
                s.h(inputStream, "conn.inputStream");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, d.UTF_8), 8192);
                try {
                    String strC = h.c(bufferedReader);
                    v30.b.a(bufferedReader, null);
                    inputStream.close();
                    return (PixelValidatorResponse) new ro.s().s(strC, PixelValidatorResponse.class);
                } finally {
                }
            }
        } catch (Exception e11) {
            Log.e("PixelValidator", "Error when executing get request:  " + e11.getLocalizedMessage());
        }
        return null;
    }
}
