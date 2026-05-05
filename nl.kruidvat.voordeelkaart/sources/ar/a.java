package ar;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Handler {
    public a(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
