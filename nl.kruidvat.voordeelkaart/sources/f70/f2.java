package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0015\u001a\u00020\u000f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lf70/f2;", "Lk70/o;", "Lf70/g1;", "Lf70/w1;", "<init>", "()V", "Ll30/j0;", "d", "", "toString", "()Ljava/lang/String;", "", "cause", "x", "(Ljava/lang/Throwable;)V", "Lf70/g2;", "Lf70/g2;", "v", "()Lf70/g2;", "y", "(Lf70/g2;)V", "job", "", "w", "()Z", "onCancelling", "e", "isActive", "Lf70/l2;", "b", "()Lf70/l2;", "list", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class f2 extends k70.o implements g1, w1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public g2 job;

    @Override // f70.w1
    /* JADX INFO: renamed from: b */
    public l2 getList() {
        return null;
    }

    @Override // f70.g1
    public void d() {
        v().J0(this);
    }

    @Override // f70.w1
    /* JADX INFO: renamed from: e */
    public boolean getIsActive() {
        return true;
    }

    @Override // k70.o
    public String toString() {
        return s0.a(this) + '@' + s0.b(this) + "[job@" + s0.b(v()) + ']';
    }

    public final g2 v() {
        g2 g2Var = this.job;
        if (g2Var != null) {
            return g2Var;
        }
        kotlin.jvm.internal.s.y("job");
        return null;
    }

    public abstract boolean w();

    public abstract void x(Throwable cause);

    public final void y(g2 g2Var) {
        this.job = g2Var;
    }
}
