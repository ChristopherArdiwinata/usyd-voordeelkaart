package kotlin;

import kotlin.Metadata;
import l30.j0;
import o2.ContextMenuState;
import o2.u;
import z30.a;

/* JADX INFO: compiled from: CommonContextMenuArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class a1 implements a<j0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a<j0> f11535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ContextMenuState f11536b;

    public a1(a<j0> aVar, ContextMenuState contextMenuState) {
        this.f11535a = aVar;
        this.f11536b = contextMenuState;
    }

    public final void a() {
        this.f11535a.invoke();
        u.a(this.f11536b);
    }

    @Override // z30.a
    public /* bridge */ /* synthetic */ j0 invoke() {
        a();
        return j0.f45804a;
    }
}
