package br;

import androidx.annotation.NonNull;
import com.adjust.sdk.Constants;
import com.google.firebase.encoders.EncodingException;
import gv.b;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class r2 implements gv.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Charset f11140f = Charset.forName(Constants.ENCODING);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final gv.b f11141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final gv.b f11142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final gv.c f11143i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f11144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f11145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f11146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final gv.c f11147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v2 f11148e = new v2(this);

    static {
        b.C0461b c0461bA = gv.b.a("key");
        l2 l2Var = new l2();
        l2Var.a(1);
        f11141g = c0461bA.b(l2Var.b()).a();
        b.C0461b c0461bA2 = gv.b.a("value");
        l2 l2Var2 = new l2();
        l2Var2.a(2);
        f11142h = c0461bA2.b(l2Var2.b()).a();
        f11143i = new gv.c() { // from class: br.q2
            @Override // gv.c
            public final void a(Object obj, Object obj2) throws IOException {
                r2.l((Map.Entry) obj, (gv.d) obj2);
            }
        };
    }

    r2(OutputStream outputStream, Map map, Map map2, gv.c cVar) {
        this.f11144a = outputStream;
        this.f11145b = map;
        this.f11146c = map2;
        this.f11147d = cVar;
    }

    static /* synthetic */ void l(Map.Entry entry, gv.d dVar) throws IOException {
        dVar.a(f11141g, entry.getKey());
        dVar.a(f11142h, entry.getValue());
    }

    private static int m(gv.b bVar) {
        p2 p2Var = (p2) bVar.c(p2.class);
        if (p2Var != null) {
            return p2Var.zza();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final long n(gv.c cVar, Object obj) throws IOException {
        m2 m2Var = new m2();
        try {
            OutputStream outputStream = this.f11144a;
            this.f11144a = m2Var;
            try {
                cVar.a(obj, this);
                this.f11144a = outputStream;
                long jE = m2Var.e();
                m2Var.close();
                return jE;
            } catch (Throwable th2) {
                this.f11144a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                m2Var.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    private static p2 o(gv.b bVar) {
        p2 p2Var = (p2) bVar.c(p2.class);
        if (p2Var != null) {
            return p2Var;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final r2 p(gv.c cVar, gv.b bVar, Object obj, boolean z11) throws IOException {
        long jN = n(cVar, obj);
        if (z11 && jN == 0) {
            return this;
        }
        s((m(bVar) << 3) | 2);
        t(jN);
        cVar.a(obj, this);
        return this;
    }

    private final r2 q(gv.e eVar, gv.b bVar, Object obj, boolean z11) throws IOException {
        this.f11148e.a(bVar, z11);
        eVar.a(obj, this.f11148e);
        return this;
    }

    private static ByteBuffer r(int i11) {
        return ByteBuffer.allocate(i11).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void s(int i11) throws IOException {
        while (true) {
            int i12 = i11 & 127;
            if ((i11 & (-128)) == 0) {
                this.f11144a.write(i12);
                return;
            } else {
                this.f11144a.write(i12 | 128);
                i11 >>>= 7;
            }
        }
    }

    private final void t(long j11) throws IOException {
        while (true) {
            int i11 = ((int) j11) & 127;
            if (((-128) & j11) == 0) {
                this.f11144a.write(i11);
                return;
            } else {
                this.f11144a.write(i11 | 128);
                j11 >>>= 7;
            }
        }
    }

    @Override // gv.d
    @NonNull
    public final gv.d a(@NonNull gv.b bVar, Object obj) throws IOException {
        h(bVar, obj, true);
        return this;
    }

    @Override // gv.d
    @NonNull
    public final gv.d b(@NonNull gv.b bVar, double d11) throws IOException {
        f(bVar, d11, true);
        return this;
    }

    @Override // gv.d
    @NonNull
    public final /* synthetic */ gv.d c(@NonNull gv.b bVar, long j11) throws IOException {
        j(bVar, j11, true);
        return this;
    }

    @Override // gv.d
    @NonNull
    public final /* synthetic */ gv.d d(@NonNull gv.b bVar, int i11) throws IOException {
        i(bVar, i11, true);
        return this;
    }

    @Override // gv.d
    @NonNull
    public final /* synthetic */ gv.d e(@NonNull gv.b bVar, boolean z11) throws IOException {
        i(bVar, z11 ? 1 : 0, true);
        return this;
    }

    final gv.d f(@NonNull gv.b bVar, double d11, boolean z11) throws IOException {
        if (z11 && d11 == 0.0d) {
            return this;
        }
        s((m(bVar) << 3) | 1);
        this.f11144a.write(r(8).putDouble(d11).array());
        return this;
    }

    final gv.d g(@NonNull gv.b bVar, float f11, boolean z11) throws IOException {
        if (z11 && f11 == 0.0f) {
            return this;
        }
        s((m(bVar) << 3) | 5);
        this.f11144a.write(r(4).putFloat(f11).array());
        return this;
    }

    final gv.d h(@NonNull gv.b bVar, Object obj, boolean z11) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z11 || charSequence.length() != 0) {
                    s((m(bVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f11140f);
                    s(bytes.length);
                    this.f11144a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    h(bVar, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    p(f11143i, bVar, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    f(bVar, ((Double) obj).doubleValue(), z11);
                    return this;
                }
                if (obj instanceof Float) {
                    g(bVar, ((Float) obj).floatValue(), z11);
                    return this;
                }
                if (obj instanceof Number) {
                    j(bVar, ((Number) obj).longValue(), z11);
                    return this;
                }
                if (obj instanceof Boolean) {
                    i(bVar, ((Boolean) obj).booleanValue() ? 1 : 0, z11);
                    return this;
                }
                if (!(obj instanceof byte[])) {
                    gv.c cVar = (gv.c) this.f11145b.get(obj.getClass());
                    if (cVar != null) {
                        p(cVar, bVar, obj, z11);
                        return this;
                    }
                    gv.e eVar = (gv.e) this.f11146c.get(obj.getClass());
                    if (eVar != null) {
                        q(eVar, bVar, obj, z11);
                        return this;
                    }
                    if (obj instanceof n2) {
                        i(bVar, ((n2) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        i(bVar, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    p(this.f11147d, bVar, obj, z11);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z11 || bArr.length != 0) {
                    s((m(bVar) << 3) | 2);
                    s(bArr.length);
                    this.f11144a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    final r2 i(@NonNull gv.b bVar, int i11, boolean z11) throws IOException {
        if (!z11 || i11 != 0) {
            p2 p2VarO = o(bVar);
            int iOrdinal = p2VarO.zzb().ordinal();
            if (iOrdinal == 0) {
                s(p2VarO.zza() << 3);
                s(i11);
                return this;
            }
            if (iOrdinal == 1) {
                s(p2VarO.zza() << 3);
                s((i11 + i11) ^ (i11 >> 31));
                return this;
            }
            if (iOrdinal == 2) {
                s((p2VarO.zza() << 3) | 5);
                this.f11144a.write(r(4).putInt(i11).array());
                return this;
            }
        }
        return this;
    }

    final r2 j(@NonNull gv.b bVar, long j11, boolean z11) throws IOException {
        if (!z11 || j11 != 0) {
            p2 p2VarO = o(bVar);
            int iOrdinal = p2VarO.zzb().ordinal();
            if (iOrdinal == 0) {
                s(p2VarO.zza() << 3);
                t(j11);
                return this;
            }
            if (iOrdinal == 1) {
                s(p2VarO.zza() << 3);
                t((j11 >> 63) ^ (j11 + j11));
                return this;
            }
            if (iOrdinal == 2) {
                s((p2VarO.zza() << 3) | 1);
                this.f11144a.write(r(8).putLong(j11).array());
                return this;
            }
        }
        return this;
    }

    final r2 k(Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        gv.c cVar = (gv.c) this.f11145b.get(obj.getClass());
        if (cVar == null) {
            throw new EncodingException("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        cVar.a(obj, this);
        return this;
    }
}
