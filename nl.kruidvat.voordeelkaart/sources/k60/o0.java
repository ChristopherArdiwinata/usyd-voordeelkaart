package k60;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TypeSubstitution.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends g2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p40.l1[] f43229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d2[] f43230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f43231e;

    public o0(p40.l1[] parameters, d2[] arguments, boolean z11) {
        kotlin.jvm.internal.s.i(parameters, "parameters");
        kotlin.jvm.internal.s.i(arguments, "arguments");
        this.f43229c = parameters;
        this.f43230d = arguments;
        this.f43231e = z11;
        int length = parameters.length;
        int length2 = arguments.length;
    }

    @Override // k60.g2
    public boolean b() {
        return this.f43231e;
    }

    @Override // k60.g2
    public d2 e(t0 key) {
        kotlin.jvm.internal.s.i(key, "key");
        p40.h hVarH = key.M0().h();
        p40.l1 l1Var = hVarH instanceof p40.l1 ? (p40.l1) hVarH : null;
        if (l1Var == null) {
            return null;
        }
        int index = l1Var.getIndex();
        p40.l1[] l1VarArr = this.f43229c;
        if (index >= l1VarArr.length || !kotlin.jvm.internal.s.e(l1VarArr[index].j(), l1Var.j())) {
            return null;
        }
        return this.f43230d[index];
    }

    @Override // k60.g2
    public boolean f() {
        return this.f43230d.length == 0;
    }

    public final d2[] i() {
        return this.f43230d;
    }

    public final p40.l1[] j() {
        return this.f43229c;
    }

    public /* synthetic */ o0(p40.l1[] l1VarArr, d2[] d2VarArr, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(l1VarArr, d2VarArr, (i11 & 4) != 0 ? false : z11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o0(List<? extends p40.l1> parameters, List<? extends d2> argumentsList) {
        this((p40.l1[]) parameters.toArray(new p40.l1[0]), (d2[]) argumentsList.toArray(new d2[0]), false, 4, null);
        kotlin.jvm.internal.s.i(parameters, "parameters");
        kotlin.jvm.internal.s.i(argumentsList, "argumentsList");
    }
}
