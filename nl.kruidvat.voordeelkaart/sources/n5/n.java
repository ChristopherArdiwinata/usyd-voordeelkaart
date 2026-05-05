package n5;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: DepthSortedSet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001c¨\u0006\u001e"}, d2 = {"Ln5/n;", "", "", "extraAssertions", "<init>", "(Z)V", "Lf2/p0;", "Ln5/j0;", "f", "()Lf2/p0;", "node", "b", "(Ln5/j0;)Z", "Ll30/j0;", "a", "(Ln5/j0;)V", "e", "d", "()Ln5/j0;", "c", "()Z", "", "toString", "()Ljava/lang/String;", "Z", "Lf2/p0;", "mapOfOriginalDepth", "Ln5/d2;", "Ln5/d2;", "set", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean extraAssertions;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private f2.p0<j0> mapOfOriginalDepth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final d2<j0> set = new d2<>(o.f51298a);

    public n(boolean z11) {
        this.extraAssertions = z11;
    }

    private final f2.p0<j0> f() {
        if (this.mapOfOriginalDepth == null) {
            this.mapOfOriginalDepth = f2.z0.b();
        }
        f2.p0<j0> p0Var = this.mapOfOriginalDepth;
        kotlin.jvm.internal.s.f(p0Var);
        return p0Var;
    }

    public final void a(j0 node) {
        if (!node.d()) {
            k5.a.c("DepthSortedSet.add called on an unattached node");
        }
        if (this.extraAssertions) {
            f2.p0<j0> p0VarF = f();
            int iE = p0VarF.e(node, Integer.MAX_VALUE);
            if (iE == Integer.MAX_VALUE) {
                p0VarF.u(node, node.getDepth());
            } else {
                if (!(iE == node.getDepth())) {
                    k5.a.c("invalid node depth");
                }
            }
        }
        this.set.add(node);
    }

    public final boolean b(j0 node) {
        boolean zContains = this.set.contains(node);
        if (this.extraAssertions) {
            if (!(zContains == f().a(node))) {
                k5.a.c("inconsistency in TreeSet");
            }
        }
        return zContains;
    }

    public final boolean c() {
        return this.set.isEmpty();
    }

    public final j0 d() {
        j0 j0VarFirst = this.set.first();
        e(j0VarFirst);
        return j0VarFirst;
    }

    public final boolean e(j0 node) {
        if (!node.d()) {
            k5.a.c("DepthSortedSet.remove called on an unattached node");
        }
        boolean zRemove = this.set.remove(node);
        if (this.extraAssertions) {
            f2.p0<j0> p0VarF = f();
            if (p0VarF.a(node)) {
                int iC = p0VarF.c(node);
                p0VarF.r(node);
                if (!(iC == (zRemove ? node.getDepth() : Integer.MAX_VALUE))) {
                    k5.a.c("invalid node depth");
                }
            }
        }
        return zRemove;
    }

    public String toString() {
        return this.set.toString();
    }
}
