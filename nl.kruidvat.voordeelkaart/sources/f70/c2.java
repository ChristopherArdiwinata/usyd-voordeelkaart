package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\n\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t¨\u0006\u0015"}, d2 = {"Lf70/c2;", "Lf70/g2;", "Lf70/a0;", "Lf70/b2;", "parent", "<init>", "(Lf70/b2;)V", "", "Z0", "()Z", "u", "", "exception", "g", "(Ljava/lang/Throwable;)Z", "c", "Z", "V", "handlesException", "W", "onCancelComplete", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class c2 extends g2 implements a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean handlesException;

    public c2(b2 b2Var) {
        super(true);
        k0(b2Var);
        this.handlesException = Z0();
    }

    private final boolean Z0() {
        g2 g2VarV;
        u uVarZ = Z();
        v vVar = uVarZ instanceof v ? (v) uVarZ : null;
        if (vVar != null && (g2VarV = vVar.v()) != null) {
            while (!g2VarV.getHandlesException()) {
                u uVarZ2 = g2VarV.Z();
                v vVar2 = uVarZ2 instanceof v ? (v) uVarZ2 : null;
                if (vVar2 == null || (g2VarV = vVar2.v()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // f70.g2
    /* JADX INFO: renamed from: V, reason: from getter */
    public boolean getHandlesException() {
        return this.handlesException;
    }

    @Override // f70.g2
    public boolean W() {
        return true;
    }

    @Override // f70.a0
    public boolean g(Throwable exception) {
        return u0(new c0(exception, false, 2, null));
    }

    @Override // f70.a0
    public boolean u() {
        return u0(l30.j0.f45804a);
    }
}
