package jv;

import androidx.annotation.NonNull;
import com.adjust.sdk.Constants;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import jv.d;

/* JADX INFO: compiled from: ProtobufDataEncoderContext.java */
/* JADX INFO: loaded from: classes4.dex */
final class f implements gv.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Charset f42750f = Charset.forName(Constants.ENCODING);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final gv.b f42751g = gv.b.a("key").b(jv.a.b().c(1).a()).a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final gv.b f42752h = gv.b.a("value").b(jv.a.b().c(2).a()).a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final gv.c<Map.Entry<Object, Object>> f42753i = new gv.c() { // from class: jv.e
        @Override // gv.c
        public final void a(Object obj, Object obj2) throws IOException {
            f.f((Map.Entry) obj, (gv.d) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f42754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, gv.c<?>> f42755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, gv.e<?>> f42756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final gv.c<Object> f42757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f42758e = new i(this);

    /* JADX INFO: compiled from: ProtobufDataEncoderContext.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f42759a;

        static {
            int[] iArr = new int[d.a.values().length];
            f42759a = iArr;
            try {
                iArr[d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42759a[d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42759a[d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    f(OutputStream outputStream, Map<Class<?>, gv.c<?>> map, Map<Class<?>, gv.e<?>> map2, gv.c<Object> cVar) {
        this.f42754a = outputStream;
        this.f42755b = map;
        this.f42756c = map2;
        this.f42757d = cVar;
    }

    public static /* synthetic */ void f(Map.Entry entry, gv.d dVar) throws IOException {
        dVar.a(f42751g, entry.getKey());
        dVar.a(f42752h, entry.getValue());
    }

    private static ByteBuffer p(int i11) {
        return ByteBuffer.allocate(i11).order(ByteOrder.LITTLE_ENDIAN);
    }

    private <T> long q(gv.c<T> cVar, T t11) throws IOException {
        b bVar = new b();
        try {
            OutputStream outputStream = this.f42754a;
            this.f42754a = bVar;
            try {
                cVar.a(t11, this);
                this.f42754a = outputStream;
                long jE = bVar.e();
                bVar.close();
                return jE;
            } catch (Throwable th2) {
                this.f42754a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                bVar.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    private <T> f r(gv.c<T> cVar, gv.b bVar, T t11, boolean z11) throws IOException {
        long jQ = q(cVar, t11);
        if (z11 && jQ == 0) {
            return this;
        }
        w((v(bVar) << 3) | 2);
        x(jQ);
        cVar.a(t11, this);
        return this;
    }

    private <T> f s(gv.e<T> eVar, gv.b bVar, T t11, boolean z11) throws IOException {
        this.f42758e.b(bVar, z11);
        eVar.a(t11, this.f42758e);
        return this;
    }

    private static d u(gv.b bVar) {
        d dVar = (d) bVar.c(d.class);
        if (dVar != null) {
            return dVar;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static int v(gv.b bVar) {
        d dVar = (d) bVar.c(d.class);
        if (dVar != null) {
            return dVar.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private void w(int i11) throws IOException {
        while ((i11 & (-128)) != 0) {
            this.f42754a.write((i11 & 127) | 128);
            i11 >>>= 7;
        }
        this.f42754a.write(i11 & 127);
    }

    private void x(long j11) throws IOException {
        while (((-128) & j11) != 0) {
            this.f42754a.write((((int) j11) & 127) | 128);
            j11 >>>= 7;
        }
        this.f42754a.write(((int) j11) & 127);
    }

    @Override // gv.d
    @NonNull
    public gv.d a(@NonNull gv.b bVar, Object obj) throws IOException {
        return i(bVar, obj, true);
    }

    @Override // gv.d
    @NonNull
    public gv.d b(@NonNull gv.b bVar, double d11) throws IOException {
        return g(bVar, d11, true);
    }

    gv.d g(@NonNull gv.b bVar, double d11, boolean z11) throws IOException {
        if (z11 && d11 == 0.0d) {
            return this;
        }
        w((v(bVar) << 3) | 1);
        this.f42754a.write(p(8).putDouble(d11).array());
        return this;
    }

    gv.d h(@NonNull gv.b bVar, float f11, boolean z11) throws IOException {
        if (z11 && f11 == 0.0f) {
            return this;
        }
        w((v(bVar) << 3) | 5);
        this.f42754a.write(p(4).putFloat(f11).array());
        return this;
    }

    gv.d i(@NonNull gv.b bVar, Object obj, boolean z11) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z11 || charSequence.length() != 0) {
                    w((v(bVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f42750f);
                    w(bytes.length);
                    this.f42754a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    i(bVar, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    r(f42753i, bVar, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return g(bVar, ((Double) obj).doubleValue(), z11);
                }
                if (obj instanceof Float) {
                    return h(bVar, ((Float) obj).floatValue(), z11);
                }
                if (obj instanceof Number) {
                    return m(bVar, ((Number) obj).longValue(), z11);
                }
                if (obj instanceof Boolean) {
                    return o(bVar, ((Boolean) obj).booleanValue(), z11);
                }
                if (!(obj instanceof byte[])) {
                    gv.c<?> cVar = this.f42755b.get(obj.getClass());
                    if (cVar != null) {
                        return r(cVar, bVar, obj, z11);
                    }
                    gv.e<?> eVar = this.f42756c.get(obj.getClass());
                    return eVar != null ? s(eVar, bVar, obj, z11) : obj instanceof c ? d(bVar, ((c) obj).getNumber()) : obj instanceof Enum ? d(bVar, ((Enum) obj).ordinal()) : r(this.f42757d, bVar, obj, z11);
                }
                byte[] bArr = (byte[]) obj;
                if (!z11 || bArr.length != 0) {
                    w((v(bVar) << 3) | 2);
                    w(bArr.length);
                    this.f42754a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    @Override // gv.d
    @NonNull
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public f d(@NonNull gv.b bVar, int i11) throws IOException {
        return k(bVar, i11, true);
    }

    f k(@NonNull gv.b bVar, int i11, boolean z11) throws IOException {
        if (!z11 || i11 != 0) {
            d dVarU = u(bVar);
            int i12 = a.f42759a[dVarU.intEncoding().ordinal()];
            if (i12 == 1) {
                w(dVarU.tag() << 3);
                w(i11);
                return this;
            }
            if (i12 == 2) {
                w(dVarU.tag() << 3);
                w((i11 << 1) ^ (i11 >> 31));
                return this;
            }
            if (i12 == 3) {
                w((dVarU.tag() << 3) | 5);
                this.f42754a.write(p(4).putInt(i11).array());
                return this;
            }
        }
        return this;
    }

    @Override // gv.d
    @NonNull
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public f c(@NonNull gv.b bVar, long j11) throws IOException {
        return m(bVar, j11, true);
    }

    f m(@NonNull gv.b bVar, long j11, boolean z11) throws IOException {
        if (!z11 || j11 != 0) {
            d dVarU = u(bVar);
            int i11 = a.f42759a[dVarU.intEncoding().ordinal()];
            if (i11 == 1) {
                w(dVarU.tag() << 3);
                x(j11);
                return this;
            }
            if (i11 == 2) {
                w(dVarU.tag() << 3);
                x((j11 >> 63) ^ (j11 << 1));
                return this;
            }
            if (i11 == 3) {
                w((dVarU.tag() << 3) | 1);
                this.f42754a.write(p(8).putLong(j11).array());
                return this;
            }
        }
        return this;
    }

    @Override // gv.d
    @NonNull
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public f e(@NonNull gv.b bVar, boolean z11) throws IOException {
        return o(bVar, z11, true);
    }

    f o(@NonNull gv.b bVar, boolean z11, boolean z12) throws IOException {
        return k(bVar, z11 ? 1 : 0, z12);
    }

    f t(Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        gv.c<?> cVar = this.f42755b.get(obj.getClass());
        if (cVar != null) {
            cVar.a(obj, this);
            return this;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }
}
