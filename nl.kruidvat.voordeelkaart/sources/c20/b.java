package c20;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: PDFBoxResourceLoader.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AssetManager f11532a;

    public static InputStream a(String str) throws IOException {
        if (f11532a == null) {
            Log.e("PdfBox-Android", "PDFBoxResourceLoader is not initialized, call PDFBoxResourceLoader.init() before use");
        }
        return f11532a.open(str);
    }

    public static void b(Context context) {
        f11532a = context.getApplicationContext().getAssets();
    }

    public static boolean c() {
        return f11532a != null;
    }
}
