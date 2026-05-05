package t2;

import android.view.View;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsetsPadding.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\r\u001a\u00020\t2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\r\u0010\bR\"\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lt2/e4;", "Lt2/z1;", "Ln5/e0;", "Lkotlin/Function1;", "Lt2/q4;", "Lt2/o4;", "insetsGetter", "<init>", "(Lz30/l;)V", "Ll30/j0;", "I2", "()V", "J2", "m3", "x", "Lz30/l;", "y", "Lt2/q4;", "getWindowInsetsHolder", "()Lt2/q4;", "setWindowInsetsHolder", "(Lt2/q4;)V", "windowInsetsHolder", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class e4 extends z1 implements n5.e0 {

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super q4, ? extends o4> insetsGetter;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private q4 windowInsetsHolder;

    public e4(z30.l<? super q4, ? extends o4> lVar) {
        super(r4.a());
        this.insetsGetter = lVar;
    }

    @Override // t2.v1, o4.m.c
    public void I2() {
        View viewA = n5.l.a(this);
        q4 q4VarF = q4.INSTANCE.f(viewA);
        q4VarF.j(viewA);
        l3(this.insetsGetter.invoke(q4VarF));
        this.windowInsetsHolder = q4VarF;
        super.I2();
    }

    @Override // t2.v1, o4.m.c
    public void J2() {
        View viewA = n5.l.a(this);
        q4 q4Var = this.windowInsetsHolder;
        if (q4Var != null) {
            q4Var.b(viewA);
        }
        super.J2();
    }

    public final void m3(z30.l<? super q4, ? extends o4> insetsGetter) {
        if (this.insetsGetter != insetsGetter) {
            this.insetsGetter = insetsGetter;
            q4 q4Var = this.windowInsetsHolder;
            if (q4Var != null) {
                l3(insetsGetter.invoke(q4Var));
            }
        }
    }
}
