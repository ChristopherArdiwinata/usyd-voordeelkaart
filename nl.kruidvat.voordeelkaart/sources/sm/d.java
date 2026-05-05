package sm;

import androidx.annotation.NonNull;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: LottieFetchResult.java */
/* JADX INFO: loaded from: classes3.dex */
public interface d extends Closeable {
    String e0();

    @NonNull
    InputStream k0() throws IOException;

    String m1();

    boolean x0();
}
