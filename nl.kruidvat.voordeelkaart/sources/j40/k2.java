package j40;

import com.adyen.threeds2.R;
import g40.n;
import j40.q2;
import java.lang.reflect.Member;
import kotlin.Metadata;

/* JADX INFO: compiled from: KProperty1Impl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0006\b\u0001\u0010\u0002 \u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\u0012\u0004\u0012\u00028\u00010\u0004:\u0001 B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB+\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u0010J\u0017\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0013R&\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lj40/k2;", "T", "V", "Lg40/n;", "Lj40/q2;", "Lj40/g1;", "container", "Lp40/y0;", "descriptor", "<init>", "(Lj40/g1;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", "name", "signature", "", "boundReceiver", "(Lj40/g1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "receiver", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "invoke", "Ll30/m;", "Lj40/k2$a;", "p", "Ll30/m;", "_getter", "Ljava/lang/reflect/Member;", "q", "delegateSource", "u0", "()Lj40/k2$a;", "getter", "a", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class k2<T, V> extends q2<V> implements g40.n<T, V> {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final l30.m<a<T, V>> _getter;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final l30.m<Member> delegateSource;

    /* JADX INFO: compiled from: KProperty1Impl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0006\b\u0003\u0010\u0002 \u00012\b\u0012\u0004\u0012\u00028\u00030\u00032\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00028\u00032\u0006\u0010\t\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lj40/k2$a;", "T", "V", "Lj40/q2$c;", "Lg40/n$a;", "Lj40/k2;", "property", "<init>", "(Lj40/k2;)V", "receiver", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;", "k", "Lj40/k2;", "m0", "()Lj40/k2;", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T, V> extends q2.c<V> implements n.a<T, V> {

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private final k2<T, V> property;

        /* JADX WARN: Multi-variable type inference failed */
        public a(k2<T, ? extends V> property) {
            kotlin.jvm.internal.s.i(property, "property");
            this.property = property;
        }

        @Override // z30.l
        public V invoke(T receiver) {
            return g0().get(receiver);
        }

        @Override // j40.q2.a
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public k2<T, V> g0() {
            return this.property;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(g1 container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(signature, "signature");
        l30.q qVar = l30.q.PUBLICATION;
        this._getter = l30.n.a(qVar, new i2(this));
        this.delegateSource = l30.n.a(qVar, new j2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a q0(k2 k2Var) {
        return new a(k2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Member t0(k2 k2Var) {
        return k2Var.j0();
    }

    @Override // g40.n
    public V get(T receiver) {
        return n0().call(receiver);
    }

    @Override // z30.l
    public V invoke(T receiver) {
        return get(receiver);
    }

    @Override // j40.q2
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public a<T, V> n0() {
        return this._getter.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(g1 container, p40.y0 descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.s.i(container, "container");
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        l30.q qVar = l30.q.PUBLICATION;
        this._getter = l30.n.a(qVar, new i2(this));
        this.delegateSource = l30.n.a(qVar, new j2(this));
    }
}
