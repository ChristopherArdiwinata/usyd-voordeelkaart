package jf0;

import com.adyen.threeds2.R;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import kotlin.Metadata;

/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\u0001*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u000b\u001a\u00020\u0005*\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u0010\u001a\u00020\u0001*\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0012\u001a\u00020\u0005*\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Ljava/io/OutputStream;", "Ljf0/m0;", "b", "(Ljava/io/OutputStream;)Ljf0/m0;", "Ljava/io/InputStream;", "Ljf0/n0;", "f", "(Ljava/io/InputStream;)Ljf0/n0;", "Ljava/net/Socket;", "c", "(Ljava/net/Socket;)Ljf0/m0;", "g", "(Ljava/net/Socket;)Ljf0/n0;", "Ljava/io/File;", "", "append", "a", "(Ljava/io/File;Z)Ljf0/m0;", "e", "(Ljava/io/File;)Ljf0/n0;", "okio"}, k = 5, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "okio/Okio")
final /* synthetic */ class a0 {
    public static final m0 a(File file, boolean z11) throws FileNotFoundException {
        kotlin.jvm.internal.s.i(file, "<this>");
        return z.f(new FileOutputStream(file, z11));
    }

    public static final m0 b(OutputStream outputStream) {
        kotlin.jvm.internal.s.i(outputStream, "<this>");
        return new sink(outputStream, new o0());
    }

    public static final m0 c(Socket socket) throws IOException {
        kotlin.jvm.internal.s.i(socket, "<this>");
        kf0.m mVar = new kf0.m(socket);
        OutputStream outputStream = socket.getOutputStream();
        kotlin.jvm.internal.s.h(outputStream, "getOutputStream(...)");
        return mVar.z(new sink(outputStream, mVar));
    }

    public static /* synthetic */ m0 d(File file, boolean z11, int i11, Object obj) throws FileNotFoundException {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return z.e(file, z11);
    }

    public static final n0 e(File file) throws FileNotFoundException {
        kotlin.jvm.internal.s.i(file, "<this>");
        return new source(new FileInputStream(file), o0.f42079e);
    }

    public static final n0 f(InputStream inputStream) {
        kotlin.jvm.internal.s.i(inputStream, "<this>");
        return new source(inputStream, new o0());
    }

    public static final n0 g(Socket socket) throws IOException {
        kotlin.jvm.internal.s.i(socket, "<this>");
        kf0.m mVar = new kf0.m(socket);
        InputStream inputStream = socket.getInputStream();
        kotlin.jvm.internal.s.h(inputStream, "getInputStream(...)");
        return mVar.A(new source(inputStream, mVar));
    }
}
