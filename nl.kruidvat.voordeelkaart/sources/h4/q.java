package h4;

import com.adyen.threeds2.R;
import e4.t;
import kotlin.AbstractC3853j0;
import kotlin.C3895p0;
import kotlin.InterfaceC3795a6;
import kotlin.InterfaceC3821e3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PersistentCompositionLocalMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00162\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u00012\u00020\u0005:\u0002\u0017\u000eB3\u0012\"\u0010\u0007\u001a\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0011\u001a\u00020\u00052\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lh4/q;", "Le4/d;", "Lz3/j0;", "", "Lz3/a6;", "Lz3/e3;", "Le4/t;", "node", "", "size", "<init>", "(Le4/t;I)V", "T", "key", "b", "(Lz3/j0;)Ljava/lang/Object;", "value", "i", "(Lz3/j0;Lz3/a6;)Lz3/e3;", "Lh4/q$a;", "w", "()Lh4/q$a;", "g", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q extends e4.d<AbstractC3853j0<Object>, InterfaceC3795a6<Object>> implements InterfaceC3821e3 {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f34302h = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final q f34303i;

    /* JADX INFO: compiled from: PersistentCompositionLocalMap.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u00012\u00020\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0007\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lh4/q$a;", "Le4/f;", "Lz3/j0;", "", "Lz3/a6;", "Lz3/e3$a;", "Lh4/q;", "map", "<init>", "(Lh4/q;)V", "p", "()Lh4/q;", "g", "Lh4/q;", "getMap$runtime", "setMap$runtime", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends e4.f<AbstractC3853j0<Object>, InterfaceC3795a6<Object>> implements InterfaceC3821e3.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private q map;

        public a(q qVar) {
            super(qVar);
            this.map = qVar;
        }

        @Override // e4.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof AbstractC3853j0) {
                return q((AbstractC3853j0) obj);
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof InterfaceC3795a6) {
                return r((InterfaceC3795a6) obj);
            }
            return false;
        }

        @Override // e4.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof AbstractC3853j0) {
                return s((AbstractC3853j0) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof AbstractC3853j0) ? obj2 : t((AbstractC3853j0) obj, (InterfaceC3795a6) obj2);
        }

        @Override // e4.f
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public q build() {
            q qVar;
            if (h() == this.map.r()) {
                qVar = this.map;
            } else {
                n(new g4.e());
                qVar = new q(h(), size());
            }
            this.map = qVar;
            return qVar;
        }

        public /* bridge */ boolean q(AbstractC3853j0<Object> abstractC3853j0) {
            return super.containsKey(abstractC3853j0);
        }

        public /* bridge */ boolean r(InterfaceC3795a6<Object> interfaceC3795a6) {
            return super.containsValue(interfaceC3795a6);
        }

        @Override // e4.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof AbstractC3853j0) {
                return u((AbstractC3853j0) obj);
            }
            return null;
        }

        public /* bridge */ InterfaceC3795a6<Object> s(AbstractC3853j0<Object> abstractC3853j0) {
            return (InterfaceC3795a6) super.get(abstractC3853j0);
        }

        public /* bridge */ InterfaceC3795a6<Object> t(AbstractC3853j0<Object> abstractC3853j0, InterfaceC3795a6<Object> interfaceC3795a6) {
            return (InterfaceC3795a6) super.getOrDefault(abstractC3853j0, interfaceC3795a6);
        }

        public /* bridge */ InterfaceC3795a6<Object> u(AbstractC3853j0<Object> abstractC3853j0) {
            return (InterfaceC3795a6) super.remove(abstractC3853j0);
        }
    }

    /* JADX INFO: renamed from: h4.q$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PersistentCompositionLocalMap.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lh4/q$b;", "", "<init>", "()V", "Lh4/q;", "Empty", "Lh4/q;", "a", "()Lh4/q;", "getEmpty$annotations", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final q a() {
            return q.f34303i;
        }

        private Companion() {
        }
    }

    static {
        e4.t tVarA = e4.t.INSTANCE.a();
        kotlin.jvm.internal.s.g(tVarA, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.ValueHolder<kotlin.Any?>>");
        f34303i = new q(tVarA, 0);
    }

    public q(e4.t<AbstractC3853j0<Object>, InterfaceC3795a6<Object>> tVar, int i11) {
        super(tVar, i11);
    }

    public /* bridge */ InterfaceC3795a6<Object> A(AbstractC3853j0<Object> abstractC3853j0) {
        return (InterfaceC3795a6) super.get(abstractC3853j0);
    }

    public /* bridge */ InterfaceC3795a6<Object> B(AbstractC3853j0<Object> abstractC3853j0, InterfaceC3795a6<Object> interfaceC3795a6) {
        return (InterfaceC3795a6) super.getOrDefault(abstractC3853j0, interfaceC3795a6);
    }

    @Override // kotlin.InterfaceC3888o0
    public <T> T b(AbstractC3853j0<T> key) {
        return (T) C3895p0.b(this, key);
    }

    @Override // e4.d, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC3853j0) {
            return x((AbstractC3853j0) obj);
        }
        return false;
    }

    @Override // kotlin.collections.f, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof InterfaceC3795a6) {
            return z((InterfaceC3795a6) obj);
        }
        return false;
    }

    @Override // e4.d, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj instanceof AbstractC3853j0) {
            return A((AbstractC3853j0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC3853j0) ? obj2 : B((AbstractC3853j0) obj, (InterfaceC3795a6) obj2);
    }

    @Override // kotlin.InterfaceC3821e3
    public InterfaceC3821e3 i(AbstractC3853j0<Object> key, InterfaceC3795a6<Object> value) {
        t.b<AbstractC3853j0<Object>, InterfaceC3795a6<Object>> bVarP = r().P(key.hashCode(), key, value, 0);
        return bVarP == null ? this : new q(bVarP.a(), size() + bVarP.getSizeDelta());
    }

    @Override // e4.d
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a builder() {
        return new a(this);
    }

    public /* bridge */ boolean x(AbstractC3853j0<Object> abstractC3853j0) {
        return super.containsKey(abstractC3853j0);
    }

    public /* bridge */ boolean z(InterfaceC3795a6<Object> interfaceC3795a6) {
        return super.containsValue(interfaceC3795a6);
    }
}
