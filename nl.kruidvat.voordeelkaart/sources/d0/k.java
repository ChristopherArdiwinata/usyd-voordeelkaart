package d0;

import androidx.view.b0;
import com.adyen.threeds2.R;
import f70.o0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import z30.p;

/* JADX INFO: compiled from: PredictiveBackHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012(\u0010\f\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dRD\u0010\f\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b\u0018\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010#R\u0016\u0010'\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Ld0/k;", "Landroidx/activity/b0;", "", "enabled", "Lf70/o0;", "onBackScope", "Lkotlin/Function2;", "Li70/g;", "Landroidx/activity/b;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "currentOnBack", "<init>", "(ZLf70/o0;Lz30/p;)V", "b", "(Z)V", "backEvent", "handleOnBackStarted", "(Landroidx/activity/b;)V", "handleOnBackProgressed", "handleOnBackPressed", "()V", "handleOnBackCancelled", "a", "Lf70/o0;", "getOnBackScope", "()Lf70/o0;", "c", "(Lf70/o0;)V", "Lz30/p;", "getCurrentOnBack", "()Lz30/p;", "(Lz30/p;)V", "Ld0/j;", "Ld0/j;", "onBackInstance", "d", "Z", "isActive", "activity-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class k extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private o0 onBackScope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private p<? super i70.g<androidx.view.b>, ? super Continuation<? super j0>, ? extends Object> currentOnBack;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private j onBackInstance;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isActive;

    public k(boolean z11, o0 o0Var, p<? super i70.g<androidx.view.b>, ? super Continuation<? super j0>, ? extends Object> pVar) {
        super(z11);
        this.onBackScope = o0Var;
        this.currentOnBack = pVar;
    }

    public final void a(p<? super i70.g<androidx.view.b>, ? super Continuation<? super j0>, ? extends Object> pVar) {
        this.currentOnBack = pVar;
    }

    public final void b(boolean enabled) {
        j jVar;
        if (!enabled && !this.isActive && getIsEnabled() && (jVar = this.onBackInstance) != null) {
            jVar.a();
        }
        setEnabled(enabled);
    }

    public final void c(o0 o0Var) {
        this.onBackScope = o0Var;
    }

    @Override // androidx.view.b0
    public void handleOnBackCancelled() {
        super.handleOnBackCancelled();
        j jVar = this.onBackInstance;
        if (jVar != null) {
            jVar.a();
        }
        j jVar2 = this.onBackInstance;
        if (jVar2 != null) {
            jVar2.f(false);
        }
        this.isActive = false;
    }

    @Override // androidx.view.b0
    public void handleOnBackPressed() {
        j jVar = this.onBackInstance;
        if (jVar != null && !jVar.getIsPredictiveBack()) {
            jVar.a();
            this.onBackInstance = null;
        }
        if (this.onBackInstance == null) {
            this.onBackInstance = new j(this.onBackScope, false, this.currentOnBack, this);
        }
        j jVar2 = this.onBackInstance;
        if (jVar2 != null) {
            jVar2.b();
        }
        j jVar3 = this.onBackInstance;
        if (jVar3 != null) {
            jVar3.f(false);
        }
        this.isActive = false;
    }

    @Override // androidx.view.b0
    public void handleOnBackProgressed(androidx.view.b backEvent) {
        super.handleOnBackProgressed(backEvent);
        j jVar = this.onBackInstance;
        if (jVar != null) {
            h70.k.b(jVar.e(backEvent));
        }
    }

    @Override // androidx.view.b0
    public void handleOnBackStarted(androidx.view.b backEvent) {
        super.handleOnBackStarted(backEvent);
        j jVar = this.onBackInstance;
        if (jVar != null) {
            jVar.a();
        }
        if (getIsEnabled()) {
            this.onBackInstance = new j(this.onBackScope, true, this.currentOnBack, this);
        }
        this.isActive = true;
    }
}
