package j40;

import com.adyen.threeds2.R;
import j40.q2;
import kotlin.Metadata;

/* JADX INFO: compiled from: KPropertyNImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u0012B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR \u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lj40/t1;", "V", "Lj40/x2;", "Lg40/h;", "Lj40/g1;", "container", "Lp40/y0;", "descriptor", "<init>", "(Lj40/g1;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "Ll30/m;", "Lj40/t1$a;", "q", "Ll30/m;", "_setter", "v0", "()Lj40/t1$a;", "setter", "a", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t1<V> extends x2<V> implements g40.h<V> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final l30.m<a<V>> _setter;

    /* JADX INFO: compiled from: KPropertyNImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lj40/t1$a;", "V", "Lj40/q2$d;", "Lj40/t1;", "property", "<init>", "(Lj40/t1;)V", "k", "Lj40/t1;", "m0", "()Lj40/t1;", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<V> extends q2.d<V> {

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private final t1<V> property;

        public a(t1<V> property) {
            kotlin.jvm.internal.s.i(property, "property");
            this.property = property;
        }

        @Override // j40.q2.a
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public t1<V> g0() {
            return this.property;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(g1 container, p40.y0 descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        this._setter = l30.n.a(l30.q.PUBLICATION, new s1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a t0(t1 t1Var) {
        return new a(t1Var);
    }

    @Override // g40.h
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public a<V> getSetter() {
        return this._setter.getValue();
    }
}
