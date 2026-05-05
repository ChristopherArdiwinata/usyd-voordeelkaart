package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import com.adjust.sdk.Constants;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigStorageClient.java */
/* JADX INFO: loaded from: classes4.dex */
public class u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, u> f20191c = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f20192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20193b;

    private u(Context context, String str) {
        this.f20192a = context;
        this.f20193b = str;
    }

    public static synchronized u c(Context context, String str) {
        Map<String, u> map;
        try {
            map = f20191c;
            if (!map.containsKey(str)) {
                map.put(str, new u(context, str));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return map.get(str);
    }

    public synchronized Void a() {
        this.f20192a.deleteFile(this.f20193b);
        return null;
    }

    String b() {
        return this.f20193b;
    }

    public synchronized g d() throws IOException {
        FileInputStream fileInputStreamOpenFileInput;
        Throwable th2;
        try {
            fileInputStreamOpenFileInput = this.f20192a.openFileInput(this.f20193b);
        } catch (FileNotFoundException | JSONException unused) {
            fileInputStreamOpenFileInput = null;
        } catch (Throwable th3) {
            fileInputStreamOpenFileInput = null;
            th2 = th3;
        }
        try {
            int iAvailable = fileInputStreamOpenFileInput.available();
            byte[] bArr = new byte[iAvailable];
            fileInputStreamOpenFileInput.read(bArr, 0, iAvailable);
            g gVarB = g.b(new JSONObject(new String(bArr, Constants.ENCODING)));
            fileInputStreamOpenFileInput.close();
            return gVarB;
        } catch (FileNotFoundException | JSONException unused2) {
            if (fileInputStreamOpenFileInput != null) {
                fileInputStreamOpenFileInput.close();
            }
            return null;
        } catch (Throwable th4) {
            th2 = th4;
            if (fileInputStreamOpenFileInput != null) {
                fileInputStreamOpenFileInput.close();
            }
            throw th2;
        }
    }

    public synchronized Void e(g gVar) throws IOException {
        FileOutputStream fileOutputStreamOpenFileOutput = this.f20192a.openFileOutput(this.f20193b, 0);
        try {
            fileOutputStreamOpenFileOutput.write(gVar.toString().getBytes(Constants.ENCODING));
        } finally {
            fileOutputStreamOpenFileOutput.close();
        }
        return null;
    }
}
