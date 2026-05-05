package o40;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.o0;
import p40.h0;

/* JADX INFO: compiled from: JvmBuiltIns.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends m40.j {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f56187k = {o0.h(new f0(k.class, "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;", 0))};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f56188h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private z30.a<b> f56189i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final j60.i f56190j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public static final class a {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a FROM_DEPENDENCIES = new a("FROM_DEPENDENCIES", 0);
        public static final a FROM_CLASS_LOADER = new a("FROM_CLASS_LOADER", 1);
        public static final a FALLBACK = new a("FALLBACK", 2);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = r30.b.a(aVarArrA);
        }

        private a(String str, int i11) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{FROM_DEPENDENCIES, FROM_CLASS_LOADER, FALLBACK};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h0 f56191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f56192b;

        public b(h0 ownerModuleDescriptor, boolean z11) {
            kotlin.jvm.internal.s.i(ownerModuleDescriptor, "ownerModuleDescriptor");
            this.f56191a = ownerModuleDescriptor;
            this.f56192b = z11;
        }

        public final h0 a() {
            return this.f56191a;
        }

        public final boolean b() {
            return this.f56192b;
        }
    }

    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56193a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.FROM_DEPENDENCIES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.FROM_CLASS_LOADER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.FALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f56193a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(j60.n storageManager, a kind) {
        super(storageManager);
        kotlin.jvm.internal.s.i(storageManager, "storageManager");
        kotlin.jvm.internal.s.i(kind, "kind");
        this.f56188h = kind;
        this.f56190j = storageManager.f(new h(this, storageManager));
        int i11 = c.f56193a[kind.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                f(false);
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u J0(k kVar, j60.n nVar) {
        s40.f0 f0VarS = kVar.s();
        kotlin.jvm.internal.s.h(f0VarS, "getBuiltInsModule(...)");
        return new u(f0VarS, nVar, new j(kVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b K0(k kVar) {
        z30.a<b> aVar = kVar.f56189i;
        if (aVar == null) {
            throw new AssertionError("JvmBuiltins instance has not been initialized properly");
        }
        b bVarInvoke = aVar.invoke();
        kVar.f56189i = null;
        return bVarInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b O0(h0 h0Var, boolean z11) {
        return new b(h0Var, z11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // m40.j
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public List<r40.b> w() {
        Iterable<r40.b> iterableW = super.w();
        kotlin.jvm.internal.s.h(iterableW, "getClassDescriptorFactories(...)");
        j60.n nVarV = V();
        kotlin.jvm.internal.s.h(nVarV, "getStorageManager(...)");
        s40.f0 f0VarS = s();
        kotlin.jvm.internal.s.h(f0VarS, "getBuiltInsModule(...)");
        return kotlin.collections.u.O0(iterableW, new g(nVarV, f0VarS, null, 4, null));
    }

    public final u M0() {
        return (u) j60.m.a(this.f56190j, this, f56187k[0]);
    }

    @Override // m40.j
    protected r40.c N() {
        return M0();
    }

    public final void N0(h0 moduleDescriptor, boolean z11) {
        kotlin.jvm.internal.s.i(moduleDescriptor, "moduleDescriptor");
        P0(new i(moduleDescriptor, z11));
    }

    public final void P0(z30.a<b> computation) {
        kotlin.jvm.internal.s.i(computation, "computation");
        this.f56189i = computation;
    }

    @Override // m40.j
    protected r40.a g() {
        return M0();
    }
}
