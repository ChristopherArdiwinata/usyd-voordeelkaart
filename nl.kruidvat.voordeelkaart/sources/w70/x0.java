package w70;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lw70/x0;", "Lg40/p;", "origin", "<init>", "(Lg40/p;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lg40/p;", "", "Lg40/r;", "c", "()Ljava/util/List;", "arguments", "Lg40/e;", "d", "()Lg40/e;", "classifier", "e", "()Z", "isMarkedNullable", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class x0 implements g40.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g40.p origin;

    public x0(g40.p origin) {
        kotlin.jvm.internal.s.i(origin, "origin");
        this.origin = origin;
    }

    @Override // g40.p
    public List<g40.r> c() {
        return this.origin.c();
    }

    @Override // g40.p
    public g40.e d() {
        return this.origin.d();
    }

    @Override // g40.p
    public boolean e() {
        return this.origin.e();
    }

    public boolean equals(Object other) {
        if (other == null) {
            return false;
        }
        g40.p pVar = this.origin;
        x0 x0Var = other instanceof x0 ? (x0) other : null;
        if (!kotlin.jvm.internal.s.e(pVar, x0Var != null ? x0Var.origin : null)) {
            return false;
        }
        g40.e eVarD = d();
        if (eVarD instanceof g40.d) {
            g40.p pVar2 = other instanceof g40.p ? (g40.p) other : null;
            g40.e eVarD2 = pVar2 != null ? pVar2.d() : null;
            if (eVarD2 != null && (eVarD2 instanceof g40.d)) {
                return kotlin.jvm.internal.s.e(y30.a.b((g40.d) eVarD), y30.a.b((g40.d) eVarD2));
            }
        }
        return false;
    }

    public int hashCode() {
        return this.origin.hashCode();
    }

    public String toString() {
        return "KTypeWrapper: " + this.origin;
    }
}
