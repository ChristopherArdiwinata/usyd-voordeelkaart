package io.grpc;

import com.google.common.io.BaseEncoding;
import io.grpc.r;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: InternalMetadata.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f39657a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BaseEncoding f39658b = r.f39748f;

    /* JADX INFO: compiled from: InternalMetadata.java */
    public interface a<T> extends r.j<T> {
    }

    public static int a(r rVar) {
        return rVar.h();
    }

    public static <T> r.g<T> b(String str, a<T> aVar) {
        boolean z11 = false;
        if (str != null && !str.isEmpty() && str.charAt(0) == ':') {
            z11 = true;
        }
        return r.g.g(str, z11, aVar);
    }

    public static r c(byte[]... bArr) {
        return new r(bArr);
    }

    public static byte[][] d(r rVar) {
        return rVar.q();
    }
}
