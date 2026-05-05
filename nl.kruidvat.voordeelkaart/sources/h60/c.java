package h60;

import a60.e;
import g60.u;
import j60.n;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import p40.h0;

/* JADX INFO: compiled from: BuiltInsPackageFragmentImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends u implements m40.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f34659o = new a(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f34660n;

    /* JADX INFO: compiled from: BuiltInsPackageFragmentImpl.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(t50.c fqName, n storageManager, h0 module, InputStream inputStream, boolean z11) {
            s.i(fqName, "fqName");
            s.i(storageManager, "storageManager");
            s.i(module, "module");
            s.i(inputStream, "inputStream");
            l30.s<o50.n, p50.a> sVarA = p50.c.a(inputStream);
            o50.n nVarA = sVarA.a();
            p50.a aVarB = sVarA.b();
            if (nVarA != null) {
                return new c(fqName, storageManager, module, nVarA, aVarB, z11, null);
            }
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + p50.a.f60987h + ", actual " + aVarB + ". Please update Kotlin");
        }

        private a() {
        }
    }

    public /* synthetic */ c(t50.c cVar, n nVar, h0 h0Var, o50.n nVar2, p50.a aVar, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, nVar, h0Var, nVar2, aVar, z11);
    }

    @Override // s40.h0, s40.m
    public String toString() {
        return "builtins package fragment for " + e() + " from " + e.s(this);
    }

    private c(t50.c cVar, n nVar, h0 h0Var, o50.n nVar2, p50.a aVar, boolean z11) {
        super(cVar, nVar, h0Var, nVar2, aVar, null);
        this.f34660n = z11;
    }
}
