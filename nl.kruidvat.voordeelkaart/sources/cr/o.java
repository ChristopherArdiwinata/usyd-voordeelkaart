package cr;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f22280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f22281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gv.c f22282c;

    o(Map map, Map map2, gv.c cVar) {
        this.f22280a = map;
        this.f22281b = map2;
        this.f22282c = cVar;
    }

    @NonNull
    public final byte[] a(@NonNull Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new l(byteArrayOutputStream, this.f22280a, this.f22281b, this.f22282c).k(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
