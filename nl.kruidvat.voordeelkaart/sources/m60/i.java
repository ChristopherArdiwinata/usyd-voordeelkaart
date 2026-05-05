package m60;

import java.util.Arrays;
import java.util.List;
import k60.d2;
import k60.e1;
import k60.t1;
import k60.x1;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t0;

/* JADX INFO: compiled from: ErrorType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends e1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x1 f49473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d60.k f49474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f49475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<d2> f49476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f49477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String[] f49478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f49479h;

    /* JADX WARN: Multi-variable type inference failed */
    public i(x1 constructor, d60.k memberScope, k kind, List<? extends d2> arguments, boolean z11, String... formatParams) {
        s.i(constructor, "constructor");
        s.i(memberScope, "memberScope");
        s.i(kind, "kind");
        s.i(arguments, "arguments");
        s.i(formatParams, "formatParams");
        this.f49473b = constructor;
        this.f49474c = memberScope;
        this.f49475d = kind;
        this.f49476e = arguments;
        this.f49477f = z11;
        this.f49478g = formatParams;
        t0 t0Var = t0.f45130a;
        String strB = kind.b();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(strB, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        s.h(str, "format(...)");
        this.f49479h = str;
    }

    @Override // k60.t0
    public List<d2> K0() {
        return this.f49476e;
    }

    @Override // k60.t0
    public t1 L0() {
        return t1.f43260b.k();
    }

    @Override // k60.t0
    public x1 M0() {
        return this.f49473b;
    }

    @Override // k60.t0
    public boolean N0() {
        return this.f49477f;
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: T0 */
    public e1 Q0(boolean z11) {
        x1 x1VarM0 = M0();
        d60.k kVarM = m();
        k kVar = this.f49475d;
        List<d2> listK0 = K0();
        String[] strArr = this.f49478g;
        return new i(x1VarM0, kVarM, kVar, listK0, z11, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: U0 */
    public e1 S0(t1 newAttributes) {
        s.i(newAttributes, "newAttributes");
        return this;
    }

    public final String V0() {
        return this.f49479h;
    }

    public final k W0() {
        return this.f49475d;
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public i W0(l60.g kotlinTypeRefiner) {
        s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    public final i Y0(List<? extends d2> newArguments) {
        s.i(newArguments, "newArguments");
        x1 x1VarM0 = M0();
        d60.k kVarM = m();
        k kVar = this.f49475d;
        boolean zN0 = N0();
        String[] strArr = this.f49478g;
        return new i(x1VarM0, kVarM, kVar, newArguments, zN0, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // k60.t0
    public d60.k m() {
        return this.f49474c;
    }

    public /* synthetic */ i(x1 x1Var, d60.k kVar, k kVar2, List list, boolean z11, String[] strArr, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(x1Var, kVar, kVar2, (i11 & 8) != 0 ? u.n() : list, (i11 & 16) != 0 ? false : z11, strArr);
    }
}
