package jf0;

import com.adyen.threeds2.R;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"jf0/a0", "jf0/b0", "jf0/c0"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z {
    public static final m0 a() {
        return b0.a();
    }

    public static final f b(m0 m0Var) {
        return b0.b(m0Var);
    }

    public static final g c(n0 n0Var) {
        return b0.c(n0Var);
    }

    public static final k d(k kVar, f0 f0Var) throws IOException {
        return c0.a(kVar, f0Var);
    }

    public static final m0 e(File file, boolean z11) throws FileNotFoundException {
        return a0.a(file, z11);
    }

    public static final m0 f(OutputStream outputStream) {
        return a0.b(outputStream);
    }

    public static final m0 g(Socket socket) throws IOException {
        return a0.c(socket);
    }

    public static final n0 i(File file) throws FileNotFoundException {
        return a0.e(file);
    }

    public static final n0 j(InputStream inputStream) {
        return a0.f(inputStream);
    }

    public static final n0 k(Socket socket) throws IOException {
        return a0.g(socket);
    }
}
