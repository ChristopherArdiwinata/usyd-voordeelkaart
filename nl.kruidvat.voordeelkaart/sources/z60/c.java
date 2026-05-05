package z60;

import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: UuidJVM.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\u000e\u001a\u00020\u0002*\u00020\u00072\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"", "destination", "Ll30/j0;", "c", "([B)V", "", "index", "", "b", "([BI)J", "dst", "dstOffset", "startIndex", "endIndex", "a", "(J[BIII)V", "", "hexDashString", "Lz60/b;", "e", "(Ljava/lang/String;)Lz60/b;", "hexString", "d", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/uuid/UuidKt")
class c {
    public static final void a(long j11, byte[] dst, int i11, int i12, int i13) {
        s.i(dst, "dst");
        d.h(j11, dst, i11, i12, i13);
    }

    public static final long b(byte[] bArr, int i11) {
        s.i(bArr, "<this>");
        return d.i(bArr, i11);
    }

    public static final void c(byte[] destination) {
        s.i(destination, "destination");
        a.f91987a.a().nextBytes(destination);
    }

    public static final b d(String hexString) {
        s.i(hexString, "hexString");
        return d.n(hexString);
    }

    public static final b e(String hexDashString) {
        s.i(hexDashString, "hexDashString");
        return d.o(hexDashString);
    }
}
