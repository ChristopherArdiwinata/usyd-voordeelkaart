package cr;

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

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class l implements gv.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Charset f22173f = Charset.forName(Constants.ENCODING);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final gv.b f22174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final gv.b f22175h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final gv.c f22176i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f22177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f22178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f22179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final gv.c f22180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p f22181e = new p(this);

    static {
        b.C0461b c0461bA = gv.b.a("key");
        f fVar = new f();
        fVar.a(1);
        f22174g = c0461bA.b(fVar.b()).a();
        b.C0461b c0461bA2 = gv.b.a("value");
        f fVar2 = new f();
        fVar2.a(2);
        f22175h = c0461bA2.b(fVar2.b()).a();
        f22176i = new gv.c() { // from class: cr.k
            @Override // gv.c
            public final void a(Object obj, Object obj2) throws IOException {
                l.l((Map.Entry) obj, (gv.d) obj2);
            }
        };
    }

    l(OutputStream outputStream, Map map, Map map2, gv.c cVar) {
        this.f22177a = outputStream;
        this.f22178b = map;
        this.f22179c = map2;
        this.f22180d = cVar;
    }

    static /* synthetic */ void l(Map.Entry entry, gv.d dVar) throws IOException {
        dVar.a(f22174g, entry.getKey());
        dVar.a(f22175h, entry.getValue());
    }

    private static int m(gv.b bVar) {
        j jVar = (j) bVar.c(j.class);
        if (jVar != null) {
            return jVar.zza();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final long n(gv.c cVar, Object obj) throws IOException {
        g gVar = new g();
        try {
            OutputStream outputStream = this.f22177a;
            this.f22177a = gVar;
            try {
                cVar.a(obj, this);
                this.f22177a = outputStream;
                long jE = gVar.e();
                gVar.close();
                return jE;
            } catch (Throwable th2) {
                this.f22177a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                gVar.close();
            } catch (Throwable th4) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                } catch (Exception unused) {
                }
            }
            throw th3;
        }
    }

    private static j o(gv.b bVar) {
        j jVar = (j) bVar.c(j.class);
        if (jVar != null) {
            return jVar;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private final l p(gv.c cVar, gv.b bVar, Object obj, boolean z11) throws IOException {
        long jN = n(cVar, obj);
        if (z11 && jN == 0) {
            return this;
        }
        s((m(bVar) << 3) | 2);
        t(jN);
        cVar.a(obj, this);
        return this;
    }

    private final l q(gv.e eVar, gv.b bVar, Object obj, boolean z11) throws IOException {
        this.f22181e.a(bVar, z11);
        eVar.a(obj, this.f22181e);
        return this;
    }

    private static ByteBuffer r(int i11) {
        return ByteBuffer.allocate(i11).order(ByteOrder.LITTLE_ENDIAN);
    }

    private final void s(int i11) throws IOException {
        while ((i11 & (-128)) != 0) {
            this.f22177a.write((i11 & 127) | 128);
            i11 >>>= 7;
        }
        this.f22177a.write(i11 & 127);
    }

    private final void t(long j11) throws IOException {
        while (((-128) & j11) != 0) {
            this.f22177a.write((((int) j11) & 127) | 128);
            j11 >>>= 7;
        }
        this.f22177a.write(((int) j11) & 127);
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
        this.f22177a.write(r(8).putDouble(d11).array());
        return this;
    }

    final gv.d g(@NonNull gv.b bVar, float f11, boolean z11) throws IOException {
        if (z11 && f11 == 0.0f) {
            return this;
        }
        s((m(bVar) << 3) | 5);
        this.f22177a.write(r(4).putFloat(f11).array());
        return this;
    }

    final gv.d h(@NonNull gv.b bVar, Object obj, boolean z11) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z11 || charSequence.length() != 0) {
                    s((m(bVar) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f22173f);
                    s(bytes.length);
                    this.f22177a.write(bytes);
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
                    p(f22176i, bVar, (Map.Entry) it2.next(), false);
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
                    gv.c cVar = (gv.c) this.f22178b.get(obj.getClass());
                    if (cVar != null) {
                        p(cVar, bVar, obj, z11);
                        return this;
                    }
                    gv.e eVar = (gv.e) this.f22179c.get(obj.getClass());
                    if (eVar != null) {
                        q(eVar, bVar, obj, z11);
                        return this;
                    }
                    if (obj instanceof h) {
                        i(bVar, ((h) obj).zza(), true);
                        return this;
                    }
                    if (obj instanceof Enum) {
                        i(bVar, ((Enum) obj).ordinal(), true);
                        return this;
                    }
                    p(this.f22180d, bVar, obj, z11);
                    return this;
                }
                byte[] bArr = (byte[]) obj;
                if (!z11 || bArr.length != 0) {
                    s((m(bVar) << 3) | 2);
                    s(bArr.length);
                    this.f22177a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    final l i(@NonNull gv.b bVar, int i11, boolean z11) throws IOException {
        if (!z11 || i11 != 0) {
            j jVarO = o(bVar);
            i iVar = i.DEFAULT;
            int iOrdinal = jVarO.zzb().ordinal();
            if (iOrdinal == 0) {
                s(jVarO.zza() << 3);
                s(i11);
                return this;
            }
            if (iOrdinal == 1) {
                s(jVarO.zza() << 3);
                s((i11 + i11) ^ (i11 >> 31));
                return this;
            }
            if (iOrdinal == 2) {
                s((jVarO.zza() << 3) | 5);
                this.f22177a.write(r(4).putInt(i11).array());
                return this;
            }
        }
        return this;
    }

    final l j(@NonNull gv.b bVar, long j11, boolean z11) throws IOException {
        if (!z11 || j11 != 0) {
            j jVarO = o(bVar);
            i iVar = i.DEFAULT;
            int iOrdinal = jVarO.zzb().ordinal();
            if (iOrdinal == 0) {
                s(jVarO.zza() << 3);
                t(j11);
                return this;
            }
            if (iOrdinal == 1) {
                s(jVarO.zza() << 3);
                t((j11 >> 63) ^ (j11 + j11));
                return this;
            }
            if (iOrdinal == 2) {
                s((jVarO.zza() << 3) | 1);
                this.f22177a.write(r(8).putLong(j11).array());
                return this;
            }
        }
        return this;
    }

    final l k(Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        gv.c cVar = (gv.c) this.f22178b.get(obj.getClass());
        if (cVar == null) {
            throw new EncodingException("No encoder for ".concat(String.valueOf(obj.getClass())));
        }
        cVar.a(obj, this);
        return this;
    }
}
