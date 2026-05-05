package g50;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ModuleClassResolver.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class o implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b60.c f31306a;

    @Override // g50.n
    public p40.e a(k50.g javaClass) {
        s.i(javaClass, "javaClass");
        return b().b(javaClass);
    }

    public final b60.c b() {
        b60.c cVar = this.f31306a;
        if (cVar != null) {
            return cVar;
        }
        s.y("resolver");
        return null;
    }

    public final void c(b60.c cVar) {
        s.i(cVar, "<set-?>");
        this.f31306a = cVar;
    }
}
