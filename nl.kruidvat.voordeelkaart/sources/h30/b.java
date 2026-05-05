package h30;

import c30.f0;
import c30.h0;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.e1;
import com.google.protobuf.j;
import com.google.protobuf.p;
import com.google.protobuf.u0;
import ct.o;
import io.grpc.x;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: ProtoLiteUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile p f34251a = p.b();

    /* JADX INFO: compiled from: ProtoLiteUtils.java */
    private static final class a<T extends u0> implements h0.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ThreadLocal<Reference<byte[]>> f34252d = new ThreadLocal<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e1<T> f34253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f34254b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f34255c;

        a(T t11, int i11) {
            this.f34254b = (T) o.o(t11, "defaultInstance cannot be null");
            this.f34253a = (e1<T>) t11.getParserForType();
            this.f34255c = i11;
        }

        private T d(j jVar) throws InvalidProtocolBufferException {
            T tB = this.f34253a.b(jVar, b.f34251a);
            try {
                jVar.a(0);
                return tB;
            } catch (InvalidProtocolBufferException e11) {
                e11.k(tB);
                throw e11;
            }
        }

        @Override // c30.h0.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public T b(InputStream inputStream) {
            j jVarG;
            byte[] bArr;
            if ((inputStream instanceof h30.a) && ((h30.a) inputStream).g() == this.f34253a) {
                try {
                    return (T) ((h30.a) inputStream).f();
                } catch (IllegalStateException unused) {
                }
            }
            try {
                if (inputStream instanceof f0) {
                    int iAvailable = inputStream.available();
                    if (iAvailable <= 0 || iAvailable > 4194304) {
                        if (iAvailable == 0) {
                            return this.f34254b;
                        }
                        jVarG = null;
                    } else {
                        ThreadLocal<Reference<byte[]>> threadLocal = f34252d;
                        Reference<byte[]> reference = threadLocal.get();
                        if (reference == null || (bArr = reference.get()) == null || bArr.length < iAvailable) {
                            bArr = new byte[iAvailable];
                            threadLocal.set(new WeakReference(bArr));
                        }
                        int i11 = iAvailable;
                        while (i11 > 0) {
                            int i12 = inputStream.read(bArr, iAvailable - i11, i11);
                            if (i12 == -1) {
                                break;
                            }
                            i11 -= i12;
                        }
                        if (i11 != 0) {
                            throw new RuntimeException("size inaccurate: " + iAvailable + " != " + (iAvailable - i11));
                        }
                        jVarG = j.l(bArr, 0, iAvailable);
                    }
                } else {
                    jVarG = null;
                }
                if (jVarG == null) {
                    jVarG = j.g(inputStream);
                }
                jVarG.I(Integer.MAX_VALUE);
                int i13 = this.f34255c;
                if (i13 >= 0) {
                    jVarG.H(i13);
                }
                try {
                    return (T) d(jVarG);
                } catch (InvalidProtocolBufferException e11) {
                    throw x.f39810s.q("Invalid protobuf byte sequence").p(e11).d();
                }
            } catch (IOException e12) {
                throw new RuntimeException(e12);
            }
        }

        @Override // c30.h0.c
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public InputStream a(T t11) {
            return new h30.a(t11, this.f34253a);
        }
    }

    static long a(InputStream inputStream, OutputStream outputStream) throws IOException {
        o.o(inputStream, "inputStream cannot be null!");
        o.o(outputStream, "outputStream cannot be null!");
        byte[] bArr = new byte[8192];
        long j11 = 0;
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 == -1) {
                return j11;
            }
            outputStream.write(bArr, 0, i11);
            j11 += (long) i11;
        }
    }

    public static <T extends u0> h0.c<T> b(T t11) {
        return new a(t11, -1);
    }
}
