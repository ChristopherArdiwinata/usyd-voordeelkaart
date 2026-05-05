package j40;

import com.adyen.threeds2.R;
import g40.j;
import j40.q2;
import kotlin.Metadata;
import kotlin.reflect.full.IllegalCallableAccessException;

/* JADX INFO: compiled from: KProperty1Impl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001\u001eB\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB+\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R&\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lj40/p1;", "T", "V", "Lj40/k2;", "Lg40/j;", "Lj40/g1;", "container", "Lp40/y0;", "descriptor", "<init>", "(Lj40/g1;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", "name", "signature", "", "boundReceiver", "(Lj40/g1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "receiver", "value", "Ll30/j0;", "i", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Ll30/m;", "Lj40/p1$a;", "r", "Ll30/m;", "_setter", "x0", "()Lj40/p1$a;", "setter", "a", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p1<T, V> extends k2<T, V> implements g40.j<T, V> {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final l30.m<a<T, V>> _setter;

    /* JADX INFO: compiled from: KProperty1Impl.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\b\u0012\u0004\u0012\u00028\u00030\u00032\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ \u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00028\u00022\u0006\u0010\n\u001a\u00028\u0003H\u0096\u0002¢\u0006\u0004\b\f\u0010\rR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lj40/p1$a;", "T", "V", "Lj40/q2$d;", "Lg40/j$a;", "Lj40/p1;", "property", "<init>", "(Lj40/p1;)V", "receiver", "value", "Ll30/j0;", "n0", "(Ljava/lang/Object;Ljava/lang/Object;)V", "k", "Lj40/p1;", "m0", "()Lj40/p1;", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T, V> extends q2.d<V> implements j.a<T, V> {

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private final p1<T, V> property;

        public a(p1<T, V> property) {
            kotlin.jvm.internal.s.i(property, "property");
            this.property = property;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.p
        public /* bridge */ /* synthetic */ l30.j0 invoke(Object obj, Object obj2) throws IllegalCallableAccessException {
            n0(obj, obj2);
            return l30.j0.f45804a;
        }

        @Override // j40.q2.a
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public p1<T, V> g0() {
            return this.property;
        }

        public void n0(T receiver, V value) throws IllegalCallableAccessException {
            g0().i(receiver, value);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(g1 container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(signature, "signature");
        this._setter = l30.n.a(l30.q.PUBLICATION, new o1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a v0(p1 p1Var) {
        return new a(p1Var);
    }

    @Override // g40.j
    public void i(T receiver, V value) throws IllegalCallableAccessException {
        getSetter().call(receiver, value);
    }

    @Override // g40.j, g40.h
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public a<T, V> getSetter() {
        return this._setter.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(g1 container, p40.y0 descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        this._setter = l30.n.a(l30.q.PUBLICATION, new o1(this));
    }
}
