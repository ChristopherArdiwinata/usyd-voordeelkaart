package j40;

import com.adyen.threeds2.R;
import g40.k;
import j40.l3;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import k40.n;
import kotlin.Metadata;
import p40.b;

/* JADX INFO: compiled from: KParameterImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001cB1\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r\"\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010+\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R!\u00101\u001a\b\u0012\u0004\u0012\u00020-0,8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b.\u0010(\u001a\u0004\b/\u00100R\u0016\u00103\u001a\u0004\u0018\u00010\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u001bR\u0014\u00107\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u0010:\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0014\u0010;\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u00109¨\u0006<"}, d2 = {"Lj40/e2;", "Lg40/k;", "Lj40/c0;", "callable", "", "index", "Lg40/k$a;", "kind", "Lkotlin/Function0;", "Lp40/v0;", "computeDescriptor", "<init>", "(Lj40/c0;ILg40/k$a;Lz30/a;)V", "", "Ljava/lang/reflect/Type;", "types", "k", "([Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lj40/c0;", "m", "()Lj40/c0;", "b", "I", "getIndex", "c", "Lg40/k$a;", "getKind", "()Lg40/k$a;", "d", "Lj40/l3$a;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", "descriptor", "", "", "e", "getAnnotations", "()Ljava/util/List;", "annotations", "getName", "name", "Lg40/p;", "getType", "()Lg40/p;", "type", "l", "()Z", "isOptional", "isVararg", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e2 implements g40.k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f41190f = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(e2.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", 0)), kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(e2.class, "annotations", "getAnnotations()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c0<?> callable;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k.a kind;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l3.a descriptor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l3.a annotations;

    /* JADX INFO: compiled from: KParameterImpl.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bR\u001f\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lj40/e2$a;", "Ljava/lang/reflect/Type;", "", "types", "<init>", "([Ljava/lang/reflect/Type;)V", "", "getTypeName", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "a", "[Ljava/lang/reflect/Type;", "getTypes", "()[Ljava/lang/reflect/Type;", "b", "I", "kotlin-reflection"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a implements Type {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Type[] types;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int hashCode;

        public a(Type[] types) {
            kotlin.jvm.internal.s.i(types, "types");
            this.types = types;
            this.hashCode = Arrays.hashCode(types);
        }

        public boolean equals(Object other) {
            return (other instanceof a) && Arrays.equals(this.types, ((a) other).types);
        }

        @Override // java.lang.reflect.Type
        public String getTypeName() {
            return kotlin.collections.n.J0(this.types, ", ", "[", "]", 0, null, null, 56, null);
        }

        /* JADX INFO: renamed from: hashCode, reason: from getter */
        public int getHashCode() {
            return this.hashCode;
        }

        public String toString() {
            return getTypeName();
        }
    }

    public e2(c0<?> callable, int i11, k.a kind, z30.a<? extends p40.v0> computeDescriptor) {
        kotlin.jvm.internal.s.i(callable, "callable");
        kotlin.jvm.internal.s.i(kind, "kind");
        kotlin.jvm.internal.s.i(computeDescriptor, "computeDescriptor");
        this.callable = callable;
        this.index = i11;
        this.kind = kind;
        this.descriptor = l3.c(computeDescriptor);
        this.annotations = l3.c(new c2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Type a(e2 e2Var) {
        List listW0;
        p40.v0 v0VarN = e2Var.n();
        if ((v0VarN instanceof p40.b1) && kotlin.jvm.internal.s.e(y3.i(e2Var.callable.f0()), v0VarN) && e2Var.callable.f0().getKind() == b.a.FAKE_OVERRIDE) {
            p40.m mVarB = e2Var.callable.f0().b();
            kotlin.jvm.internal.s.g(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Class<?> clsQ = y3.q((p40.e) mVarB);
            if (clsQ != null) {
                return clsQ;
            }
            throw new i3("Cannot determine receiver Java type of inherited declaration: " + v0VarN);
        }
        k40.h<?> hVarW = e2Var.callable.W();
        if (!(hVarW instanceof k40.n)) {
            if (!(hVarW instanceof n.b)) {
                return hVarW.b().get(e2Var.getIndex());
            }
            Class[] clsArr = (Class[]) ((n.b) hVarW).f().get(e2Var.getIndex()).toArray(new Class[0]);
            return e2Var.k((Type[]) Arrays.copyOf(clsArr, clsArr.length));
        }
        if (e2Var.callable.d0()) {
            k40.n nVar = (k40.n) hVarW;
            f40.g gVarF = nVar.f(e2Var.getIndex() + 1);
            int last = nVar.f(0).getLast() + 1;
            listW0 = kotlin.collections.u.W0(nVar.b(), new f40.g(gVarF.getFirst() - last, gVarF.getLast() - last));
        } else {
            k40.n nVar2 = (k40.n) hVarW;
            listW0 = kotlin.collections.u.W0(nVar2.b(), nVar2.f(e2Var.getIndex()));
        }
        Type[] typeArr = (Type[]) listW0.toArray(new Type[0]);
        return e2Var.k((Type[]) Arrays.copyOf(typeArr, typeArr.length));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j(e2 e2Var) {
        return y3.e(e2Var.n());
    }

    private final Type k(Type... types) {
        int length = types.length;
        if (length != 0) {
            return length != 1 ? new a(types) : (Type) kotlin.collections.n.T0(types);
        }
        throw new y30.c("Expected at least 1 type for compound type");
    }

    private final p40.v0 n() {
        T tB = this.descriptor.b(this, f41190f[0]);
        kotlin.jvm.internal.s.h(tB, "getValue(...)");
        return (p40.v0) tB;
    }

    @Override // g40.k
    public boolean b() {
        p40.v0 v0VarN = n();
        return (v0VarN instanceof p40.s1) && ((p40.s1) v0VarN).q0() != null;
    }

    public boolean equals(Object other) {
        if (!(other instanceof e2)) {
            return false;
        }
        e2 e2Var = (e2) other;
        return kotlin.jvm.internal.s.e(this.callable, e2Var.callable) && getIndex() == e2Var.getIndex();
    }

    @Override // g40.k
    public int getIndex() {
        return this.index;
    }

    @Override // g40.k
    public k.a getKind() {
        return this.kind;
    }

    @Override // g40.k
    public String getName() {
        p40.v0 v0VarN = n();
        p40.s1 s1Var = v0VarN instanceof p40.s1 ? (p40.s1) v0VarN : null;
        if (s1Var == null || s1Var.b().d0()) {
            return null;
        }
        t50.f name = s1Var.getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        if (name.j()) {
            return null;
        }
        return name.b();
    }

    @Override // g40.k
    public g40.p getType() {
        k60.t0 type = n().getType();
        kotlin.jvm.internal.s.h(type, "getType(...)");
        return new d3(type, new d2(this));
    }

    public int hashCode() {
        return (this.callable.hashCode() * 31) + Integer.hashCode(getIndex());
    }

    @Override // g40.k
    public boolean l() {
        p40.v0 v0VarN = n();
        p40.s1 s1Var = v0VarN instanceof p40.s1 ? (p40.s1) v0VarN : null;
        if (s1Var != null) {
            return a60.e.f(s1Var);
        }
        return false;
    }

    public final c0<?> m() {
        return this.callable;
    }

    public String toString() {
        return t3.f41364a.v(this);
    }
}
