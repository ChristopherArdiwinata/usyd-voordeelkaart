package c30;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: Codec.java */
/* JADX INFO: loaded from: classes5.dex */
public interface j extends l, r {

    /* JADX INFO: compiled from: Codec.java */
    public static final class a implements j {
        @Override // c30.r
        public InputStream a(InputStream inputStream) throws IOException {
            return new GZIPInputStream(inputStream);
        }

        @Override // c30.l
        public OutputStream b(OutputStream outputStream) throws IOException {
            return new GZIPOutputStream(outputStream);
        }

        @Override // c30.l, c30.r
        public String getMessageEncoding() {
            return "gzip";
        }
    }

    /* JADX INFO: compiled from: Codec.java */
    public static final class b implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f12189a = new b();

        private b() {
        }

        @Override // c30.l, c30.r
        public String getMessageEncoding() {
            return "identity";
        }

        @Override // c30.r
        public InputStream a(InputStream inputStream) {
            return inputStream;
        }

        @Override // c30.l
        public OutputStream b(OutputStream outputStream) {
            return outputStream;
        }
    }
}
