package s50;

import java.util.List;
import java.util.Set;
import kotlin.collections.a1;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import r50.a;

/* JADX INFO: compiled from: JvmNameResolver.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a.e f67325h;

    /* JADX WARN: Illegal instructions before constructor call */
    public e(a.e types, String[] strings) {
        Set setP1;
        s.i(types, "types");
        s.i(strings, "strings");
        List<Integer> listR = types.r();
        if (listR.isEmpty()) {
            setP1 = a1.d();
        } else {
            s.f(listR);
            setP1 = u.p1(listR);
        }
        List<a.e.c> listS = types.s();
        s.h(listS, "getRecordList(...)");
        super(strings, setP1, g.a(listS));
        this.f67325h = types;
    }
}
