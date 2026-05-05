package tx;

import androidx.annotation.NonNull;
import androidx.view.InterfaceC1417x;
import androidx.view.Lifecycle;
import androidx.view.m0;
import java.io.Closeable;
import java.util.List;
import sr.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
public interface a extends Closeable, InterfaceC1417x, iq.b {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    @m0(Lifecycle.a.ON_DESTROY)
    void close();

    @NonNull
    j<List<ux.a>> k1(@NonNull xx.a aVar);
}
