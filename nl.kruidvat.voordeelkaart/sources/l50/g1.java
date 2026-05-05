package l50;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r1 f46213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<r1> f46214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f46215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g1 f46216d;

    public g1() {
        this(null, null, null, 7, null);
    }

    public final String a() {
        return this.f46215c;
    }

    public final List<r1> b() {
        return this.f46214b;
    }

    public final r1 c() {
        return this.f46213a;
    }

    public final g1 d() {
        return this.f46216d;
    }

    public g1(r1 r1Var, List<r1> parametersInfo, String str) {
        kotlin.jvm.internal.s.i(parametersInfo, "parametersInfo");
        this.f46213a = r1Var;
        this.f46214b = parametersInfo;
        this.f46215c = str;
        g1 g1Var = null;
        if (str != null) {
            r1 r1VarA = r1Var != null ? r1Var.a() : null;
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(parametersInfo, 10));
            for (r1 r1Var2 : parametersInfo) {
                arrayList.add(r1Var2 != null ? r1Var2.a() : null);
            }
            g1Var = new g1(r1VarA, arrayList, null);
        }
        this.f46216d = g1Var;
    }

    public /* synthetic */ g1(r1 r1Var, List list, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : r1Var, (i11 & 2) != 0 ? kotlin.collections.u.n() : list, (i11 & 4) != 0 ? null : str);
    }
}
