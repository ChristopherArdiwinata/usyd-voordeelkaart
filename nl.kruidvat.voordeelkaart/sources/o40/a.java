package o40;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p40.b;
import p40.e0;
import p40.g1;
import p40.z;
import s40.o0;

/* JADX INFO: compiled from: CloneableClassScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends d60.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0871a f56146e = new C0871a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final t50.f f56147f;

    /* JADX INFO: renamed from: o40.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CloneableClassScope.kt */
    public static final class C0871a {
        public /* synthetic */ C0871a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final t50.f a() {
            return a.f56147f;
        }

        private C0871a() {
        }
    }

    static {
        t50.f fVarI = t50.f.i("clone");
        kotlin.jvm.internal.s.h(fVarI, "identifier(...)");
        f56147f = fVarI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(j60.n storageManager, p40.e containingClass) {
        super(storageManager, containingClass);
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(containingClass, "containingClass");
    }

    @Override // d60.f
    protected List<z> j() {
        o0 o0VarK1 = o0.k1(m(), q40.h.f62446x0.b(), f56147f, b.a.DECLARATION, g1.f60915a);
        o0VarK1.Q0(null, m().I0(), kotlin.collections.u.n(), kotlin.collections.u.n(), kotlin.collections.u.n(), a60.e.m(m()).i(), e0.OPEN, p40.t.f60941c);
        return kotlin.collections.u.e(o0VarK1);
    }
}
