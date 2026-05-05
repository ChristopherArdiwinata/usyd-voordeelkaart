package i50;

import java.util.Set;
import k60.e1;
import k60.i0;
import k60.k2;
import kotlin.collections.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import p40.l1;

/* JADX INFO: compiled from: JavaTypeAttributes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends i0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k2 f36576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f36577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f36578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f36579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set<l1> f36580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final e1 f36581i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a(k2 howThisTypeIsUsed, c flexibility, boolean z11, boolean z12, Set<? extends l1> set, e1 e1Var) {
        super(howThisTypeIsUsed, set, e1Var);
        s.i(howThisTypeIsUsed, "howThisTypeIsUsed");
        s.i(flexibility, "flexibility");
        this.f36576d = howThisTypeIsUsed;
        this.f36577e = flexibility;
        this.f36578f = z11;
        this.f36579g = z12;
        this.f36580h = set;
        this.f36581i = e1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a f(a aVar, k2 k2Var, c cVar, boolean z11, boolean z12, Set set, e1 e1Var, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            k2Var = aVar.f36576d;
        }
        if ((i11 & 2) != 0) {
            cVar = aVar.f36577e;
        }
        if ((i11 & 4) != 0) {
            z11 = aVar.f36578f;
        }
        if ((i11 & 8) != 0) {
            z12 = aVar.f36579g;
        }
        if ((i11 & 16) != 0) {
            set = aVar.f36580h;
        }
        if ((i11 & 32) != 0) {
            e1Var = aVar.f36581i;
        }
        Set set2 = set;
        e1 e1Var2 = e1Var;
        return aVar.e(k2Var, cVar, z11, z12, set2, e1Var2);
    }

    @Override // k60.i0
    public e1 a() {
        return this.f36581i;
    }

    @Override // k60.i0
    public k2 b() {
        return this.f36576d;
    }

    @Override // k60.i0
    public Set<l1> c() {
        return this.f36580h;
    }

    public final a e(k2 howThisTypeIsUsed, c flexibility, boolean z11, boolean z12, Set<? extends l1> set, e1 e1Var) {
        s.i(howThisTypeIsUsed, "howThisTypeIsUsed");
        s.i(flexibility, "flexibility");
        return new a(howThisTypeIsUsed, flexibility, z11, z12, set, e1Var);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return s.e(aVar.a(), a()) && aVar.b() == b() && aVar.f36577e == this.f36577e && aVar.f36578f == this.f36578f && aVar.f36579g == this.f36579g;
    }

    public final c g() {
        return this.f36577e;
    }

    public final boolean h() {
        return this.f36579g;
    }

    @Override // k60.i0
    public int hashCode() {
        e1 e1VarA = a();
        int iHashCode = e1VarA != null ? e1VarA.hashCode() : 0;
        int iHashCode2 = iHashCode + (iHashCode * 31) + b().hashCode();
        int iHashCode3 = iHashCode2 + (iHashCode2 * 31) + this.f36577e.hashCode();
        int i11 = iHashCode3 + (iHashCode3 * 31) + (this.f36578f ? 1 : 0);
        return i11 + (i11 * 31) + (this.f36579g ? 1 : 0);
    }

    public final boolean i() {
        return this.f36578f;
    }

    public final a j(boolean z11) {
        return f(this, null, null, z11, false, null, null, 59, null);
    }

    public a k(e1 e1Var) {
        return f(this, null, null, false, false, null, e1Var, 31, null);
    }

    public final a l(c flexibility) {
        s.i(flexibility, "flexibility");
        return f(this, null, flexibility, false, false, null, null, 61, null);
    }

    @Override // k60.i0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public a d(l1 typeParameter) {
        s.i(typeParameter, "typeParameter");
        return f(this, null, null, false, false, c() != null ? a1.m(c(), typeParameter) : a1.c(typeParameter), null, 47, null);
    }

    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f36576d + ", flexibility=" + this.f36577e + ", isRaw=" + this.f36578f + ", isForAnnotationParameter=" + this.f36579g + ", visitedTypeParameters=" + this.f36580h + ", defaultType=" + this.f36581i + ')';
    }

    public /* synthetic */ a(k2 k2Var, c cVar, boolean z11, boolean z12, Set set, e1 e1Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(k2Var, (i11 & 2) != 0 ? c.INFLEXIBLE : cVar, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? false : z12, (i11 & 16) != 0 ? null : set, (i11 & 32) != 0 ? null : e1Var);
    }
}
