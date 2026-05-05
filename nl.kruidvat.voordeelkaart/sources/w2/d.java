package w2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridDsl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR&\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lw2/d;", "Lw2/a1;", "Lkotlin/Function2;", "Ll6/e;", "Ll6/c;", "Lw2/z0;", "calculation", "<init>", "(Lz30/p;)V", "density", "constraints", "a", "(Ll6/e;J)Lw2/z0;", "Lz30/p;", "b", "J", "cachedConstraints", "", "c", "F", "cachedDensity", "d", "Lw2/z0;", "cachedSizes", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class d implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.p<l6.e, l6.c, z0> calculation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long cachedConstraints = l6.d.b(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float cachedDensity;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private z0 cachedSizes;

    /* JADX WARN: Multi-variable type inference failed */
    public d(z30.p<? super l6.e, ? super l6.c, z0> pVar) {
        this.calculation = pVar;
    }

    @Override // w2.a1
    public z0 a(l6.e density, long constraints) {
        if (this.cachedSizes != null && l6.c.f(this.cachedConstraints, constraints) && this.cachedDensity == density.getDensity()) {
            z0 z0Var = this.cachedSizes;
            kotlin.jvm.internal.s.f(z0Var);
            return z0Var;
        }
        this.cachedConstraints = constraints;
        this.cachedDensity = density.getDensity();
        z0 z0VarInvoke = this.calculation.invoke(density, l6.c.a(constraints));
        this.cachedSizes = z0VarInvoke;
        return z0VarInvoke;
    }
}
