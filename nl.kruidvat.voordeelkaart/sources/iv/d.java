package iv;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import j$.util.DesugarTimeZone;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements hv.b<d> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final gv.c<Object> f40061e = new gv.c() { // from class: iv.a
        @Override // gv.c
        public final void a(Object obj, Object obj2) {
            d.c(obj, (gv.d) obj2);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final gv.e<String> f40062f = new gv.e() { // from class: iv.b
        @Override // gv.e
        public final void a(Object obj, Object obj2) throws IOException {
            ((gv.f) obj2).f((String) obj);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final gv.e<Boolean> f40063g = new gv.e() { // from class: iv.c
        @Override // gv.e
        public final void a(Object obj, Object obj2) throws IOException {
            ((gv.f) obj2).g(((Boolean) obj).booleanValue());
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b f40064h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, gv.c<?>> f40065a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, gv.e<?>> f40066b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private gv.c<Object> f40067c = f40061e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f40068d = false;

    /* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
    class a implements gv.a {
        a() {
        }

        @Override // gv.a
        public void a(@NonNull Object obj, @NonNull Writer writer) throws IOException {
            e eVar = new e(writer, d.this.f40065a, d.this.f40066b, d.this.f40067c, d.this.f40068d);
            eVar.k(obj, false);
            eVar.u();
        }

        @Override // gv.a
        public String b(@NonNull Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    /* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
    private static final class b implements gv.e<Date> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final DateFormat f40070a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f40070a = simpleDateFormat;
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // gv.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(@NonNull Date date, @NonNull gv.f fVar) throws IOException {
            fVar.f(f40070a.format(date));
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public d() {
        m(String.class, f40062f);
        m(Boolean.class, f40063g);
        m(Date.class, f40064h);
    }

    public static /* synthetic */ void c(Object obj, gv.d dVar) {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    @NonNull
    public gv.a i() {
        return new a();
    }

    @NonNull
    public d j(@NonNull hv.a aVar) {
        aVar.a(this);
        return this;
    }

    @NonNull
    public d k(boolean z11) {
        this.f40068d = z11;
        return this;
    }

    @Override // hv.b
    @NonNull
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public <T> d a(@NonNull Class<T> cls, @NonNull gv.c<? super T> cVar) {
        this.f40065a.put(cls, cVar);
        this.f40066b.remove(cls);
        return this;
    }

    @NonNull
    public <T> d m(@NonNull Class<T> cls, @NonNull gv.e<? super T> eVar) {
        this.f40066b.put(cls, eVar);
        this.f40065a.remove(cls);
        return this;
    }
}
