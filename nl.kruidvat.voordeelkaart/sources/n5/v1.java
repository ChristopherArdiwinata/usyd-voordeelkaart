package n5;

import com.adyen.threeds2.R;
import kotlin.InterfaceC2458w0;
import kotlin.Metadata;

/* JADX INFO: compiled from: LookaheadDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\b\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Ln5/v1;", "Ln5/r1;", "Ll5/w0;", "result", "Ln5/s0;", "placeable", "<init>", "(Ll5/w0;Ln5/s0;)V", "a", "Ll5/w0;", "b", "()Ll5/w0;", "c", "(Ll5/w0;)V", "Ln5/s0;", "()Ln5/s0;", "", "m1", "()Z", "isValidOwnerScope", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class v1 implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private InterfaceC2458w0 result;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s0 placeable;

    public v1(InterfaceC2458w0 interfaceC2458w0, s0 s0Var) {
        this.result = interfaceC2458w0;
        this.placeable = s0Var;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final s0 getPlaceable() {
        return this.placeable;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final InterfaceC2458w0 getResult() {
        return this.result;
    }

    public final void c(InterfaceC2458w0 interfaceC2458w0) {
        this.result = interfaceC2458w0;
    }

    @Override // n5.r1
    public boolean m1() {
        return this.placeable.D().d();
    }
}
