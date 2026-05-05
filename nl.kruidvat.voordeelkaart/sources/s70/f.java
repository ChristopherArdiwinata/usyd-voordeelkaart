package s70;

import com.adyen.threeds2.R;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.t0;
import l30.j0;
import u70.d;
import u70.l;

/* JADX INFO: compiled from: PolymorphicSerializer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000b\u0010\u0017¨\u0006\u0019"}, d2 = {"Ls70/f;", "", "T", "Lw70/b;", "Lg40/d;", "baseClass", "<init>", "(Lg40/d;)V", "", "toString", "()Ljava/lang/String;", "a", "Lg40/d;", "k", "()Lg40/d;", "", "", "b", "Ljava/util/List;", "_annotations", "Lu70/f;", "c", "Ll30/m;", "()Lu70/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f<T> extends w70.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g40.d<T> baseClass;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<? extends Annotation> _annotations;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l30.m descriptor;

    public f(g40.d<T> baseClass) {
        kotlin.jvm.internal.s.i(baseClass, "baseClass");
        this.baseClass = baseClass;
        this._annotations = u.n();
        this.descriptor = l30.n.a(l30.q.PUBLICATION, new z30.a() { // from class: s70.d
            @Override // z30.a
            public final Object invoke() {
                return f.n(this.f67351a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u70.f n(final f fVar) {
        return u70.b.c(u70.k.d("kotlinx.serialization.Polymorphic", d.a.f75340a, new u70.f[0], new z30.l() { // from class: s70.e
            @Override // z30.l
            public final Object invoke(Object obj) {
                return f.o(this.f67352a, (u70.a) obj);
            }
        }), fVar.k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(f fVar, u70.a buildSerialDescriptor) {
        kotlin.jvm.internal.s.i(buildSerialDescriptor, "$this$buildSerialDescriptor");
        u70.a.b(buildSerialDescriptor, "type", t70.a.C(t0.f45130a).getDescriptor(), null, false, 12, null);
        u70.a.b(buildSerialDescriptor, "value", u70.k.e("kotlinx.serialization.Polymorphic<" + fVar.k().u() + '>', l.a.f75370a, new u70.f[0], null, 8, null), null, false, 12, null);
        buildSerialDescriptor.h(fVar._annotations);
        return j0.f45804a;
    }

    @Override // s70.b, s70.i, s70.a
    /* JADX INFO: renamed from: a */
    public u70.f getDescriptor() {
        return (u70.f) this.descriptor.getValue();
    }

    @Override // w70.b
    public g40.d<T> k() {
        return this.baseClass;
    }

    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + k() + ')';
    }
}
