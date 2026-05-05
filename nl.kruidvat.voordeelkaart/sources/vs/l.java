package vs;

import android.content.Context;
import at.o;
import com.google.android.play.core.integrity.p;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f81539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f81540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f81541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f81542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o f81543e;

    /* synthetic */ l(Context context, k kVar) {
        at.k kVarB = at.l.b(context);
        this.f81539a = kVarB;
        o oVarB = at.j.b(d.f81536a);
        this.f81540b = oVarB;
        p pVar = new p(kVarB, h.f81537a);
        this.f81541c = pVar;
        o oVarB2 = at.j.b(new com.google.android.play.core.integrity.j(kVarB, oVarB, pVar, h.f81537a));
        this.f81542d = oVarB2;
        this.f81543e = at.j.b(new com.google.android.play.core.integrity.d(oVarB2));
    }

    public final a a() {
        return (a) this.f81543e.a();
    }
}
