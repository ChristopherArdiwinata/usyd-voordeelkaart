package atd.bb;

import java.io.BufferedInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class BuildConfig extends BufferedInputStream {
    public BuildConfig(InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }
}
