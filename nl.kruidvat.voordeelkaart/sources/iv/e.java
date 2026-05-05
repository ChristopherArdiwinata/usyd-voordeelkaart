package iv;

import android.util.Base64;
import android.util.JsonWriter;
import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: JsonValueObjectEncoderContext.java */
/* JADX INFO: loaded from: classes4.dex */
final class e implements gv.d, gv.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f40071a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f40072b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JsonWriter f40073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Class<?>, gv.c<?>> f40074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Class<?>, gv.e<?>> f40075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final gv.c<Object> f40076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f40077g;

    e(@NonNull Writer writer, @NonNull Map<Class<?>, gv.c<?>> map, @NonNull Map<Class<?>, gv.e<?>> map2, gv.c<Object> cVar, boolean z11) {
        this.f40073c = new JsonWriter(writer);
        this.f40074d = map;
        this.f40075e = map2;
        this.f40076f = cVar;
        this.f40077g = z11;
    }

    private boolean t(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private e w(@NonNull String str, Object obj) throws EncodingException, IOException {
        y();
        this.f40073c.name(str);
        if (obj != null) {
            return k(obj, false);
        }
        this.f40073c.nullValue();
        return this;
    }

    private e x(@NonNull String str, Object obj) throws EncodingException, IOException {
        if (obj == null) {
            return this;
        }
        y();
        this.f40073c.name(str);
        return k(obj, false);
    }

    private void y() throws IOException {
        if (!this.f40072b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        e eVar = this.f40071a;
        if (eVar != null) {
            eVar.y();
            this.f40071a.f40072b = false;
            this.f40071a = null;
            this.f40073c.endObject();
        }
    }

    @Override // gv.d
    @NonNull
    public gv.d a(@NonNull gv.b bVar, Object obj) throws IOException {
        return p(bVar.b(), obj);
    }

    @Override // gv.d
    @NonNull
    public gv.d b(@NonNull gv.b bVar, double d11) throws IOException {
        return m(bVar.b(), d11);
    }

    @Override // gv.d
    @NonNull
    public gv.d c(@NonNull gv.b bVar, long j11) throws IOException {
        return o(bVar.b(), j11);
    }

    @Override // gv.d
    @NonNull
    public gv.d d(@NonNull gv.b bVar, int i11) throws IOException {
        return n(bVar.b(), i11);
    }

    @Override // gv.d
    @NonNull
    public gv.d e(@NonNull gv.b bVar, boolean z11) throws IOException {
        return q(bVar.b(), z11);
    }

    @NonNull
    public e h(double d11) throws IOException {
        y();
        this.f40073c.value(d11);
        return this;
    }

    @NonNull
    public e i(int i11) throws IOException {
        y();
        this.f40073c.value(i11);
        return this;
    }

    @NonNull
    public e j(long j11) throws IOException {
        y();
        this.f40073c.value(j11);
        return this;
    }

    @NonNull
    e k(Object obj, boolean z11) throws IOException {
        if (z11 && t(obj)) {
            throw new EncodingException(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.f40073c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f40073c.value((Number) obj);
            return this;
        }
        int i11 = 0;
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f40073c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    k(it.next(), false);
                }
                this.f40073c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f40073c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        p((String) key, entry.getValue());
                    } catch (ClassCastException e11) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e11);
                    }
                }
                this.f40073c.endObject();
                return this;
            }
            gv.c<?> cVar = this.f40074d.get(obj.getClass());
            if (cVar != null) {
                return v(cVar, obj, z11);
            }
            gv.e<?> eVar = this.f40075e.get(obj.getClass());
            if (eVar != null) {
                eVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return v(this.f40076f, obj, z11);
            }
            if (obj instanceof f) {
                i(((f) obj).getNumber());
                return this;
            }
            f(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return s((byte[]) obj);
        }
        this.f40073c.beginArray();
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i11 < length) {
                this.f40073c.value(r6[i11]);
                i11++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i11 < length2) {
                j(jArr[i11]);
                i11++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i11 < length3) {
                this.f40073c.value(dArr[i11]);
                i11++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i11 < length4) {
                this.f40073c.value(zArr[i11]);
                i11++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                k(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                k(obj2, false);
            }
        }
        this.f40073c.endArray();
        return this;
    }

    @Override // gv.f
    @NonNull
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public e f(String str) throws IOException {
        y();
        this.f40073c.value(str);
        return this;
    }

    @NonNull
    public e m(@NonNull String str, double d11) throws IOException {
        y();
        this.f40073c.name(str);
        return h(d11);
    }

    @NonNull
    public e n(@NonNull String str, int i11) throws IOException {
        y();
        this.f40073c.name(str);
        return i(i11);
    }

    @NonNull
    public e o(@NonNull String str, long j11) throws IOException {
        y();
        this.f40073c.name(str);
        return j(j11);
    }

    @NonNull
    public e p(@NonNull String str, Object obj) throws IOException {
        return this.f40077g ? x(str, obj) : w(str, obj);
    }

    @NonNull
    public e q(@NonNull String str, boolean z11) throws IOException {
        y();
        this.f40073c.name(str);
        return g(z11);
    }

    @Override // gv.f
    @NonNull
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public e g(boolean z11) throws IOException {
        y();
        this.f40073c.value(z11);
        return this;
    }

    @NonNull
    public e s(byte[] bArr) throws IOException {
        y();
        if (bArr == null) {
            this.f40073c.nullValue();
            return this;
        }
        this.f40073c.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    void u() throws IOException {
        y();
        this.f40073c.flush();
    }

    e v(gv.c<Object> cVar, Object obj, boolean z11) throws IOException {
        if (!z11) {
            this.f40073c.beginObject();
        }
        cVar.a(obj, this);
        if (!z11) {
            this.f40073c.endObject();
        }
        return this;
    }
}
