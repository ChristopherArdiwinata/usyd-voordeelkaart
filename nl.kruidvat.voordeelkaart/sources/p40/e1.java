package p40;

import d60.k;
import k60.x1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ScopesHolderForClass.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e1<T extends d60.k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f60910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z30.l<l60.g, T> f60911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l60.g f60912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j60.i f60913d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ g40.l<Object>[] f60909f = {kotlin.jvm.internal.o0.h(new kotlin.jvm.internal.f0(e1.class, "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f60908e = new a(null);

    /* JADX INFO: compiled from: ScopesHolderForClass.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T extends d60.k> e1<T> a(e classDescriptor, j60.n storageManager, l60.g kotlinTypeRefinerForOwnerModule, z30.l<? super l60.g, ? extends T> scopeFactory) {
            kotlin.jvm.internal.s.i(classDescriptor, "classDescriptor");
            kotlin.jvm.internal.s.i(storageManager, "storageManager");
            kotlin.jvm.internal.s.i(kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
            kotlin.jvm.internal.s.i(scopeFactory, "scopeFactory");
            return new e1<>(classDescriptor, storageManager, scopeFactory, kotlinTypeRefinerForOwnerModule, null);
        }

        private a() {
        }
    }

    public /* synthetic */ e1(e eVar, j60.n nVar, z30.l lVar, l60.g gVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, nVar, lVar, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d60.k d(e1 e1Var, l60.g gVar) {
        return e1Var.f60911b.invoke(gVar);
    }

    private final T e() {
        return (T) j60.m.a(this.f60913d, this, f60909f[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d60.k f(e1 e1Var) {
        return e1Var.f60911b.invoke(e1Var.f60912c);
    }

    public final T c(l60.g kotlinTypeRefiner) {
        kotlin.jvm.internal.s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        if (!kotlinTypeRefiner.d(a60.e.s(this.f60910a))) {
            return (T) e();
        }
        x1 x1VarJ = this.f60910a.j();
        kotlin.jvm.internal.s.h(x1VarJ, "getTypeConstructor(...)");
        return !kotlinTypeRefiner.e(x1VarJ) ? (T) e() : (T) kotlinTypeRefiner.c(this.f60910a, new d1(this, kotlinTypeRefiner));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private e1(e eVar, j60.n nVar, z30.l<? super l60.g, ? extends T> lVar, l60.g gVar) {
        this.f60910a = eVar;
        this.f60911b = lVar;
        this.f60912c = gVar;
        this.f60913d = nVar.f(new c1(this));
    }
}
