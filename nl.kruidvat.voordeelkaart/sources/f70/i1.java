package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lf70/i1;", "Lf70/f2;", "Lf70/g1;", "handle", "<init>", "(Lf70/g1;)V", "", "cause", "Ll30/j0;", "x", "(Ljava/lang/Throwable;)V", "e", "Lf70/g1;", "", "w", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class i1 extends f2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final g1 handle;

    public i1(g1 g1Var) {
        this.handle = g1Var;
    }

    @Override // f70.f2
    public boolean w() {
        return false;
    }

    @Override // f70.f2
    public void x(Throwable cause) {
        this.handle.d();
    }
}
