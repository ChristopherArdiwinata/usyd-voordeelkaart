package vn;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: GifDrawableEncoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements jn.j<c> {
    @Override // jn.j
    @NonNull
    public jn.c b(@NonNull jn.g gVar) {
        return jn.c.SOURCE;
    }

    @Override // jn.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull ln.c<c> cVar, @NonNull File file, @NonNull jn.g gVar) throws Throwable {
        try {
            fo.a.f(cVar.get().c(), file);
            return true;
        } catch (IOException e11) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e11);
            return false;
        }
    }
}
