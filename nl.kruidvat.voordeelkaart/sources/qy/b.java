package qy;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import com.adjust.sdk.Constants;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.neolane.android.v1.NeolaneException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: Neolane.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static b f63844e = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f63845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f63846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f63847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f63848d = Constants.CONNECTION_TIMEOUT_VERIFY;

    private b() {
    }

    public static String a(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes("iso-8859-1");
        messageDigest.update(bytes, 0, bytes.length);
        return b(messageDigest.digest());
    }

    private static String b(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            sb2.append(Integer.toHexString(b11 & 255));
        }
        return sb2.toString();
    }

    public static b c() {
        return f63844e;
    }

    private String h(Context context) {
        String str = "" + Settings.Secure.getString(context.getContentResolver(), "android_id");
        return new UUID(str.hashCode(), str.hashCode()).toString();
    }

    private boolean i(String str, String str2, int i11, Context context) {
        String str3 = this.f63847c;
        if (str3 == null) {
            return false;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(str3, 0);
        try {
            String strA = a(str + str2 + i11 + h(context));
            if (strA != null) {
                return strA.equals(sharedPreferences.getString("Neolane_Android_SDK_shaId", null));
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private void q(Integer num, String str, Integer num2) throws IOException, NeolaneException {
        if (this.f63846b == null) {
            throw new NeolaneException(21);
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(g() + "r/?id=h" + Integer.toHexString(num.intValue()) + "," + str + "," + String.valueOf(num2)).openConnection()));
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.getResponseCode();
            httpURLConnection.disconnect();
        } catch (MalformedURLException unused) {
            throw new NeolaneException(24);
        }
    }

    public synchronized String d() {
        return this.f63847c;
    }

    public synchronized String e() {
        return this.f63845a;
    }

    public int f() {
        return this.f63848d;
    }

    public synchronized String g() {
        return this.f63846b;
    }

    protected void j(Map<String, String> map, String str) throws IOException, NeolaneException {
        String strE = e();
        String strD = d();
        try {
            if (strE == null) {
                throw new NeolaneException(20);
            }
            if (strD == null) {
                throw new NeolaneException(23);
            }
            URL url = new URL(strE + str);
            StringBuilder sb2 = new StringBuilder("");
            for (String str2 : map.keySet()) {
                if (sb2.length() > 0) {
                    sb2.append("&");
                }
                sb2.append(str2 + "=");
                sb2.append(URLEncoder.encode(map.get(str2), Constants.ENCODING));
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Accept-Language", Constants.ENCODING);
            if (f() > 0) {
                httpURLConnection.setConnectTimeout(f());
            }
            httpURLConnection.setDoOutput(true);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream());
            outputStreamWriter.write(sb2.toString());
            outputStreamWriter.flush();
            outputStreamWriter.close();
            if (httpURLConnection.getResponseCode() != 200) {
                throw new NeolaneException(7, httpURLConnection.getResponseMessage());
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            String line = bufferedReader.readLine();
            bufferedReader.close();
            httpURLConnection.disconnect();
            if (line == null) {
                throw new NeolaneException(8);
            }
            if (line.startsWith("Error=")) {
                throw new NeolaneException(Integer.valueOf(line.substring(6)).intValue());
            }
            if (!line.equalsIgnoreCase("Success")) {
                throw new NeolaneException(6);
            }
        } catch (MalformedURLException unused) {
            throw new NeolaneException(24);
        }
    }

    public void k(Integer num, String str) throws IOException, NeolaneException {
        q(num, str, 2);
    }

    public void l(Integer num, String str) throws IOException, NeolaneException {
        q(num, str, 1);
    }

    public void m(String str, String str2, Map<String, Object> map, Context context) throws IOException, NeolaneException {
        if (map == null) {
            map = new HashMap<>();
        }
        String strC = a.c(map);
        int iHashCode = strC.hashCode();
        if (this.f63847c == null || i(str, str2, iHashCode, context)) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("registrationToken", str);
        map2.put("mobileAppUuid", this.f63847c);
        map2.put("userKey", str2);
        map2.put("deviceImei", h(context));
        map2.put("deviceName", Build.DEVICE);
        map2.put("deviceModel", Build.MODEL);
        map2.put("deviceBrand", Build.BRAND);
        map2.put("deviceManufacturer", Build.MANUFACTURER);
        map2.put("osName", "android");
        map2.put("osVersion", Build.VERSION.RELEASE);
        map2.put("osLanguage", context.getResources().getConfiguration().locale.getDisplayName());
        map2.put("additionalParams", strC);
        j(map2, "nms/mobile/1/registerAndroid.jssp");
        SharedPreferences sharedPreferences = context.getSharedPreferences(this.f63847c, 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        try {
            String strA = a(str + str2 + iHashCode + h(context));
            if (strA != null) {
                editorEdit.putString("Neolane_Android_SDK_shaId", strA);
            }
            if (sharedPreferences.getString("Neolane_Android_SDK_registrationToken", null) != null) {
                editorEdit.remove("Neolane_Android_SDK_registrationToken");
            }
            if (sharedPreferences.getString("Neolane_Android_SDK_userKey", null) != null) {
                editorEdit.remove("Neolane_Android_SDK_userKey");
            }
            if (sharedPreferences.getInt("Neolane_Android_SDK_additionalParameters", 0) != 0) {
                editorEdit.remove("Neolane_Android_SDK_additionalParameters");
            }
            editorEdit.commit();
        } catch (UnsupportedEncodingException unused) {
            throw new NeolaneException(3);
        } catch (NoSuchAlgorithmException unused2) {
            throw new NeolaneException(3);
        }
    }

    public synchronized void n(String str) {
        this.f63847c = str;
    }

    public synchronized void o(String str) {
        this.f63845a = str;
        if (!str.endsWith("/") && !this.f63845a.endsWith("\\")) {
            this.f63845a += '/';
        }
    }

    public synchronized void p(String str) {
        this.f63846b = str;
        if (!str.endsWith("/") && !this.f63846b.endsWith("\\")) {
            this.f63846b += '/';
        }
    }
}
