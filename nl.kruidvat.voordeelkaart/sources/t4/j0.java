package t4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: FocusRequesterModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, d2 = {"Lt4/j0;", "Lt4/h0;", "Lo4/m$c;", "Lt4/d0;", "focusRequester", "<init>", "(Lt4/d0;)V", "Ll30/j0;", "I2", "()V", "J2", "p", "Lt4/d0;", "Z2", "()Lt4/d0;", "a3", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class j0 extends m.c implements h0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private d0 focusRequester;

    public j0(d0 d0Var) {
        this.focusRequester = d0Var;
    }

    @Override // o4.m.c
    public void I2() {
        super.I2();
        this.focusRequester.e().b(this);
    }

    @Override // o4.m.c
    public void J2() {
        this.focusRequester.e().p(this);
        super.J2();
    }

    /* JADX INFO: renamed from: Z2, reason: from getter */
    public final d0 getFocusRequester() {
        return this.focusRequester;
    }

    public final void a3(d0 d0Var) {
        this.focusRequester = d0Var;
    }
}
