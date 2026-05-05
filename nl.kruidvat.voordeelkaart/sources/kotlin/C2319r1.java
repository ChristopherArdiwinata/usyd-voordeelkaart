package kotlin;

import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import z30.p;

/* JADX INFO: renamed from: ix.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MapUpdater.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lix/t0;", "", "it", "Ll30/j0;", "a", "(Lix/t0;Ljava/lang/String;)V"}, k = 3, mv = {1, 9, 0})
public final class C2319r1 extends u implements p<C2324t0, String, j0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C2319r1 f40353b = new C2319r1();

    public C2319r1() {
        super(2);
    }

    public final void a(C2324t0 update, String str) {
        s.i(update, "$this$update");
        update.o(str);
    }

    @Override // z30.p
    public /* bridge */ /* synthetic */ j0 invoke(C2324t0 c2324t0, String str) {
        a(c2324t0, str);
        return j0.f45804a;
    }
}
