package j40;

import com.adyen.threeds2.R;
import g40.h;
import j40.q2;
import kotlin.Metadata;
import kotlin.reflect.full.IllegalCallableAccessException;

/* JADX INFO: compiled from: KProperty2Impl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00042\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005:\u0001\u001aB\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00012\u0006\u0010\u000e\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R,\u0010\u0016\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R&\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lj40/r1;", m20.a.f49006c, "E", "V", "Lj40/n2;", "", "Lj40/g1;", "container", "Lp40/y0;", "descriptor", "<init>", "(Lj40/g1;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "receiver1", "receiver2", "value", "Ll30/j0;", "y0", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "Ll30/m;", "Lj40/r1$a;", "r", "Ll30/m;", "_setter", "x0", "()Lj40/r1$a;", "setter", "a", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r1<D, E, V> extends n2<D, E, V> implements g40.o, g40.h {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final l30.m<a<D, E, V>> _setter;

    /* JADX INFO: compiled from: KProperty2Impl.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0003\u0010\u0001*\u0004\b\u0004\u0010\u0002*\u0004\b\u0005\u0010\u00032\b\u0012\u0004\u0012\u00028\u00050\u00042\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0005B!\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0006¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00028\u00032\u0006\u0010\u000b\u001a\u00028\u00042\u0006\u0010\f\u001a\u00028\u0005H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR,\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lj40/r1$a;", m20.a.f49006c, "E", "V", "Lj40/q2$d;", "", "Lj40/r1;", "property", "<init>", "(Lj40/r1;)V", "receiver1", "receiver2", "value", "Ll30/j0;", "n0", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "k", "Lj40/r1;", "m0", "()Lj40/r1;", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<D, E, V> extends q2.d<V> implements h.a, z30.q {

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private final r1<D, E, V> property;

        public a(r1<D, E, V> property) {
            kotlin.jvm.internal.s.i(property, "property");
            this.property = property;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws IllegalCallableAccessException {
            n0(obj, obj2, obj3);
            return l30.j0.f45804a;
        }

        @Override // j40.q2.a
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public r1<D, E, V> g0() {
            return this.property;
        }

        public void n0(D receiver1, E receiver2, V value) throws IllegalCallableAccessException {
            g0().y0(receiver1, receiver2, value);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(g1 container, p40.y0 descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        this._setter = l30.n.a(l30.q.PUBLICATION, new q1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a v0(r1 r1Var) {
        return new a(r1Var);
    }

    @Override // g40.h
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public a<D, E, V> getSetter() {
        return this._setter.getValue();
    }

    public void y0(D receiver1, E receiver2, V value) throws IllegalCallableAccessException {
        getSetter().call(receiver1, receiver2, value);
    }
}
