package c6;

import com.adyen.threeds2.R;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextInputService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JM\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\r0\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0019\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001b\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR(\u0010!\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001ej\n\u0012\u0006\u0012\u0004\u0018\u00010\u0011`\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010 R\u0016\u0010#\u001a\u0004\u0018\u00010\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\"¨\u0006$"}, d2 = {"Lc6/v0;", "", "Lc6/m0;", "platformTextInputService", "<init>", "(Lc6/m0;)V", "Lc6/t0;", "value", "Lc6/u;", "imeOptions", "Lkotlin/Function1;", "", "Lc6/j;", "Ll30/j0;", "onEditCommand", "Lc6/t;", "onImeActionPerformed", "Lc6/b1;", "d", "(Lc6/t0;Lc6/u;Lz30/l;Lz30/l;)Lc6/b1;", "e", "()V", "session", "g", "(Lc6/b1;)V", "f", "c", "b", "a", "Lc6/m0;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/ui/text/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "_currentInputSession", "()Lc6/b1;", "currentInputSession", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@l30.e
public class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final m0 platformTextInputService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference<b1> _currentInputSession = new AtomicReference<>(null);

    public v0(m0 m0Var) {
        this.platformTextInputService = m0Var;
    }

    public final b1 a() {
        return this._currentInputSession.get();
    }

    @l30.e
    public final void b() {
        this.platformTextInputService.e();
    }

    @l30.e
    public final void c() {
        if (a() != null) {
            this.platformTextInputService.g();
        }
    }

    public b1 d(TextFieldValue value, ImeOptions imeOptions, z30.l<? super List<? extends j>, l30.j0> onEditCommand, z30.l<? super t, l30.j0> onImeActionPerformed) {
        this.platformTextInputService.c(value, imeOptions, onEditCommand, onImeActionPerformed);
        b1 b1Var = new b1(this, this.platformTextInputService);
        this._currentInputSession.set(b1Var);
        return b1Var;
    }

    public final void e() {
        this.platformTextInputService.a();
        this._currentInputSession.set(new b1(this, this.platformTextInputService));
    }

    public final void f() {
        this._currentInputSession.set(null);
        this.platformTextInputService.d();
    }

    public void g(b1 session) {
        if (androidx.camera.view.i.a(this._currentInputSession, session, null)) {
            this.platformTextInputService.d();
        }
    }
}
