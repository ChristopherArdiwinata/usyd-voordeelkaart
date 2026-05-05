package j40;

import com.adyen.threeds2.R;
import g40.o;
import j40.q2;
import java.lang.reflect.Member;
import kotlin.Metadata;

/* JADX INFO: compiled from: KProperty2Impl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0006\b\u0002\u0010\u0003 \u00012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00042\b\u0012\u0004\u0012\u00028\u00020\u0005:\u0001 B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000fJ\u001f\u0010\u0012\u001a\u00028\u00022\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0014\u001a\u00028\u00022\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0013R,\u0010\u0019\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R&\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lj40/n2;", m20.a.f49006c, "E", "V", "Lg40/o;", "Lj40/q2;", "Lj40/g1;", "container", "Lp40/y0;", "descriptor", "<init>", "(Lj40/g1;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", "name", "signature", "(Lj40/g1;Ljava/lang/String;Ljava/lang/String;)V", "receiver1", "receiver2", "z", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "invoke", "Ll30/m;", "Lj40/n2$a;", "p", "Ll30/m;", "_getter", "Ljava/lang/reflect/Member;", "q", "delegateSource", "u0", "()Lj40/n2$a;", "getter", "a", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class n2<D, E, V> extends q2<V> implements g40.o<D, E, V> {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final l30.m<a<D, E, V>> _getter;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final l30.m<Member> delegateSource;

    /* JADX INFO: compiled from: KProperty2Impl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000*\u0004\b\u0003\u0010\u0001*\u0004\b\u0004\u0010\u0002*\u0006\b\u0005\u0010\u0003 \u00012\b\u0012\u0004\u0012\u00028\u00050\u00042\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0005B!\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0006¢\u0006\u0004\b\b\u0010\tJ \u0010\f\u001a\u00028\u00052\u0006\u0010\n\u001a\u00028\u00032\u0006\u0010\u000b\u001a\u00028\u0004H\u0096\u0002¢\u0006\u0004\b\f\u0010\rR,\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lj40/n2$a;", m20.a.f49006c, "E", "V", "Lj40/q2$c;", "Lg40/o$a;", "Lj40/n2;", "property", "<init>", "(Lj40/n2;)V", "receiver1", "receiver2", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "k", "Lj40/n2;", "m0", "()Lj40/n2;", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<D, E, V> extends q2.c<V> implements o.a<D, E, V> {

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private final n2<D, E, V> property;

        /* JADX WARN: Multi-variable type inference failed */
        public a(n2<D, E, ? extends V> property) {
            kotlin.jvm.internal.s.i(property, "property");
            this.property = property;
        }

        @Override // z30.p
        public V invoke(D receiver1, E receiver2) {
            return g0().z(receiver1, receiver2);
        }

        @Override // j40.q2.a
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public n2<D, E, V> g0() {
            return this.property;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(g1 container, String name, String signature) {
        super(container, name, signature, kotlin.jvm.internal.f.NO_RECEIVER);
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(signature, "signature");
        l30.q qVar = l30.q.PUBLICATION;
        this._getter = l30.n.a(qVar, new l2(this));
        this.delegateSource = l30.n.a(qVar, new m2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a q0(n2 n2Var) {
        return new a(n2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Member t0(n2 n2Var) {
        return n2Var.j0();
    }

    @Override // z30.p
    public V invoke(D receiver1, E receiver2) {
        return z(receiver1, receiver2);
    }

    @Override // j40.q2
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public a<D, E, V> n0() {
        return this._getter.getValue();
    }

    @Override // g40.o
    public V z(D receiver1, E receiver2) {
        return n0().call(receiver1, receiver2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(g1 container, p40.y0 descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        l30.q qVar = l30.q.PUBLICATION;
        this._getter = l30.n.a(qVar, new l2(this));
        this.delegateSource = l30.n.a(qVar, new m2(this));
    }
}
