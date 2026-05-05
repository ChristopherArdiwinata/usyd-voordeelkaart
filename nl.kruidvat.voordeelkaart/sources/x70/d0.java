package x70;

import com.adyen.threeds2.R;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.t0;

/* JADX INFO: compiled from: JsonElementSerializers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lx70/d0;", "Ls70/b;", "Lx70/b0;", "<init>", "()V", "Lv70/f;", "encoder", "value", "Ll30/j0;", "h", "(Lv70/f;Lx70/b0;)V", "Lv70/e;", "decoder", "g", "(Lv70/e;)Lx70/b0;", "Lu70/f;", "b", "Lu70/f;", "a", "()Lu70/f;", "descriptor", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d0 implements s70.b<b0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f86236a = new d0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final u70.f descriptor = a.f86238b;

    /* JADX INFO: compiled from: JsonElementSerializers.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u00128VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00128VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0014\u0010$\u001a\u00020\u00048\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\f8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lx70/d0$a;", "Lu70/f;", "<init>", "()V", "", "index", "", "e", "(I)Ljava/lang/String;", "name", "c", "(Ljava/lang/String;)I", "", "", "f", "(I)Ljava/util/List;", "g", "(I)Lu70/f;", "", "j", "(I)Z", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "serialName", "Lu70/l;", "getKind", "()Lu70/l;", "kind", "b", "()Z", "isNullable", "h", "isInline", "d", "()I", "elementsCount", "getAnnotations", "()Ljava/util/List;", "annotations", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a implements u70.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f86238b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private static final String serialName = "kotlinx.serialization.json.JsonObject";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ u70.f f86240a = t70.a.k(t70.a.C(t0.f45130a), q.f86260a).getDescriptor();

        private a() {
        }

        @Override // u70.f
        public boolean b() {
            return this.f86240a.b();
        }

        @Override // u70.f
        public int c(String name) {
            kotlin.jvm.internal.s.i(name, "name");
            return this.f86240a.c(name);
        }

        @Override // u70.f
        /* JADX INFO: renamed from: d */
        public int getElementsCount() {
            return this.f86240a.getElementsCount();
        }

        @Override // u70.f
        public String e(int index) {
            return this.f86240a.e(index);
        }

        @Override // u70.f
        public List<Annotation> f(int index) {
            return this.f86240a.f(index);
        }

        @Override // u70.f
        public u70.f g(int index) {
            return this.f86240a.g(index);
        }

        @Override // u70.f
        public List<Annotation> getAnnotations() {
            return this.f86240a.getAnnotations();
        }

        @Override // u70.f
        public u70.l getKind() {
            return this.f86240a.getKind();
        }

        @Override // u70.f
        /* JADX INFO: renamed from: h */
        public boolean getIsInline() {
            return this.f86240a.getIsInline();
        }

        @Override // u70.f
        /* JADX INFO: renamed from: i */
        public String getSerialName() {
            return serialName;
        }

        @Override // u70.f
        public boolean j(int index) {
            return this.f86240a.j(index);
        }
    }

    private d0() {
    }

    @Override // s70.b, s70.i, s70.a
    /* JADX INFO: renamed from: a */
    public u70.f getDescriptor() {
        return descriptor;
    }

    @Override // s70.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public b0 d(v70.e decoder) {
        kotlin.jvm.internal.s.i(decoder, "decoder");
        r.g(decoder);
        return new b0((Map) t70.a.k(t70.a.C(t0.f45130a), q.f86260a).d(decoder));
    }

    @Override // s70.i
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void e(v70.f encoder, b0 value) {
        kotlin.jvm.internal.s.i(encoder, "encoder");
        kotlin.jvm.internal.s.i(value, "value");
        r.h(encoder);
        t70.a.k(t70.a.C(t0.f45130a), q.f86260a).e(encoder, value);
    }
}
