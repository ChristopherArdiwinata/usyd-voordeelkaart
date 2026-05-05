package br;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f11217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f11218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gv.c f11219c;

    u2(Map map, Map map2, gv.c cVar) {
        this.f11217a = map;
        this.f11218b = map2;
        this.f11219c = cVar;
    }

    @NonNull
    public final byte[] a(@NonNull Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new r2(byteArrayOutputStream, this.f11217a, this.f11218b, this.f11219c).k(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
