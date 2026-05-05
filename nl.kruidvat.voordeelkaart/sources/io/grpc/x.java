package io.grpc;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ct.i;
import io.grpc.r;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: compiled from: Status.java */
/* JADX INFO: loaded from: classes5.dex */
public final class x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<x> f39795d = f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x f39796e = b.OK.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x f39797f = b.CANCELLED.b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x f39798g = b.UNKNOWN.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x f39799h = b.INVALID_ARGUMENT.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x f39800i = b.DEADLINE_EXCEEDED.b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x f39801j = b.NOT_FOUND.b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final x f39802k = b.ALREADY_EXISTS.b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final x f39803l = b.PERMISSION_DENIED.b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final x f39804m = b.UNAUTHENTICATED.b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final x f39805n = b.RESOURCE_EXHAUSTED.b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final x f39806o = b.FAILED_PRECONDITION.b();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final x f39807p = b.ABORTED.b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final x f39808q = b.OUT_OF_RANGE.b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final x f39809r = b.UNIMPLEMENTED.b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final x f39810s = b.INTERNAL.b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final x f39811t = b.UNAVAILABLE.b();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final x f39812u = b.DATA_LOSS.b();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final r.g<x> f39813v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final r.j<String> f39814w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final r.g<String> f39815x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f39816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f39817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Throwable f39818c;

    /* JADX INFO: compiled from: Status.java */
    public enum b {
        OK(0),
        CANCELLED(1),
        UNKNOWN(2),
        INVALID_ARGUMENT(3),
        DEADLINE_EXCEEDED(4),
        NOT_FOUND(5),
        ALREADY_EXISTS(6),
        PERMISSION_DENIED(7),
        RESOURCE_EXHAUSTED(8),
        FAILED_PRECONDITION(9),
        ABORTED(10),
        OUT_OF_RANGE(11),
        UNIMPLEMENTED(12),
        INTERNAL(13),
        UNAVAILABLE(14),
        DATA_LOSS(15),
        UNAUTHENTICATED(16);

        private final int value;
        private final byte[] valueAscii;

        b(int i11) {
            this.value = i11;
            this.valueAscii = Integer.toString(i11).getBytes(ct.d.f22719a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] d() {
            return this.valueAscii;
        }

        public x b() {
            return (x) x.f39795d.get(this.value);
        }

        public int c() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: Status.java */
    private static final class c implements r.j<x> {
        private c() {
        }

        @Override // io.grpc.r.j
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public x b(byte[] bArr) {
            return x.i(bArr);
        }

        @Override // io.grpc.r.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public byte[] a(x xVar) {
            return xVar.m().d();
        }
    }

    /* JADX INFO: compiled from: Status.java */
    private static final class d implements r.j<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final byte[] f39819a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

        private d() {
        }

        private static boolean c(byte b11) {
            return b11 < 32 || b11 >= 126 || b11 == 37;
        }

        private static String e(byte[] bArr) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
            int i11 = 0;
            while (i11 < bArr.length) {
                if (bArr[i11] == 37 && i11 + 2 < bArr.length) {
                    try {
                        byteBufferAllocate.put((byte) Integer.parseInt(new String(bArr, i11 + 1, 2, ct.d.f22719a), 16));
                        i11 += 3;
                    } catch (NumberFormatException unused) {
                        byteBufferAllocate.put(bArr[i11]);
                        i11++;
                    }
                }
                byteBufferAllocate.put(bArr[i11]);
                i11++;
            }
            return new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), ct.d.f22721c);
        }

        private static byte[] g(byte[] bArr, int i11) {
            byte[] bArr2 = new byte[((bArr.length - i11) * 3) + i11];
            if (i11 != 0) {
                System.arraycopy(bArr, 0, bArr2, 0, i11);
            }
            int i12 = i11;
            while (i11 < bArr.length) {
                byte b11 = bArr[i11];
                if (c(b11)) {
                    bArr2[i12] = 37;
                    byte[] bArr3 = f39819a;
                    bArr2[i12 + 1] = bArr3[(b11 >> 4) & 15];
                    bArr2[i12 + 2] = bArr3[b11 & 15];
                    i12 += 3;
                } else {
                    bArr2[i12] = b11;
                    i12++;
                }
                i11++;
            }
            return Arrays.copyOf(bArr2, i12);
        }

        @Override // io.grpc.r.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String b(byte[] bArr) {
            for (int i11 = 0; i11 < bArr.length; i11++) {
                byte b11 = bArr[i11];
                if (b11 < 32 || b11 >= 126 || (b11 == 37 && i11 + 2 < bArr.length)) {
                    return e(bArr);
                }
            }
            return new String(bArr, 0);
        }

        @Override // io.grpc.r.j
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public byte[] a(String str) {
            byte[] bytes = str.getBytes(ct.d.f22721c);
            for (int i11 = 0; i11 < bytes.length; i11++) {
                if (c(bytes[i11])) {
                    return g(bytes, i11);
                }
            }
            return bytes;
        }
    }

    static {
        f39813v = r.g.g("grpc-status", false, new c());
        d dVar = new d();
        f39814w = dVar;
        f39815x = r.g.g("grpc-message", false, dVar);
    }

    private x(b bVar) {
        this(bVar, null, null);
    }

    private static List<x> f() {
        TreeMap treeMap = new TreeMap();
        for (b bVar : b.values()) {
            x xVar = (x) treeMap.put(Integer.valueOf(bVar.c()), new x(bVar));
            if (xVar != null) {
                throw new IllegalStateException("Code value duplication between " + xVar.m().name() + " & " + bVar.name());
            }
        }
        return Collections.unmodifiableList(new ArrayList(treeMap.values()));
    }

    static String g(x xVar) {
        if (xVar.f39817b == null) {
            return xVar.f39816a.toString();
        }
        return xVar.f39816a + ": " + xVar.f39817b;
    }

    public static x h(int i11) {
        if (i11 >= 0) {
            List<x> list = f39795d;
            if (i11 < list.size()) {
                return list.get(i11);
            }
        }
        return f39798g.q("Unknown code " + i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static x i(byte[] bArr) {
        return (bArr.length == 1 && bArr[0] == 48) ? f39796e : j(bArr);
    }

    private static x j(byte[] bArr) {
        int i11;
        byte b11;
        int length = bArr.length;
        char c11 = 0;
        if (length != 1) {
            if (length == 2 && (b11 = bArr[0]) >= 48 && b11 <= 57) {
                i11 = (b11 - 48) * 10;
                c11 = 1;
            }
            return f39798g.q("Unknown code " + new String(bArr, ct.d.f22719a));
        }
        i11 = 0;
        byte b12 = bArr[c11];
        if (b12 >= 48 && b12 <= 57) {
            int i12 = i11 + (b12 - 48);
            List<x> list = f39795d;
            if (i12 < list.size()) {
                return list.get(i12);
            }
        }
        return f39798g.q("Unknown code " + new String(bArr, ct.d.f22719a));
    }

    public static x k(Throwable th2) {
        for (Throwable cause = (Throwable) ct.o.o(th2, "t"); cause != null; cause = cause.getCause()) {
            if (cause instanceof StatusException) {
                return ((StatusException) cause).a();
            }
            if (cause instanceof StatusRuntimeException) {
                return ((StatusRuntimeException) cause).a();
            }
        }
        return f39798g.p(th2);
    }

    public StatusException c() {
        return new StatusException(this);
    }

    public StatusRuntimeException d() {
        return new StatusRuntimeException(this);
    }

    public x e(String str) {
        if (str == null) {
            return this;
        }
        if (this.f39817b == null) {
            return new x(this.f39816a, str, this.f39818c);
        }
        return new x(this.f39816a, this.f39817b + "\n" + str, this.f39818c);
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public int hashCode() {
        return super.hashCode();
    }

    public Throwable l() {
        return this.f39818c;
    }

    public b m() {
        return this.f39816a;
    }

    public String n() {
        return this.f39817b;
    }

    public boolean o() {
        return b.OK == this.f39816a;
    }

    public x p(Throwable th2) {
        return ct.k.a(this.f39818c, th2) ? this : new x(this.f39816a, this.f39817b, th2);
    }

    public x q(String str) {
        return ct.k.a(this.f39817b, str) ? this : new x(this.f39816a, str, this.f39818c);
    }

    public String toString() {
        i.b bVarD = ct.i.c(this).d("code", this.f39816a.name()).d(OTUXParamsKeys.OT_UX_DESCRIPTION, this.f39817b);
        Throwable th2 = this.f39818c;
        Object objE = th2;
        if (th2 != null) {
            objE = ct.x.e(th2);
        }
        return bVarD.d("cause", objE).toString();
    }

    private x(b bVar, String str, Throwable th2) {
        this.f39816a = (b) ct.o.o(bVar, "code");
        this.f39817b = str;
        this.f39818c = th2;
    }
}
