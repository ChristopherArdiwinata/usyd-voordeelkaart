package t4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: FocusChangedModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lt4/f;", "Lt4/j;", "Lo4/m$c;", "Lkotlin/Function1;", "Lt4/k0;", "Ll30/j0;", "onFocusChanged", "<init>", "(Lz30/l;)V", "focusState", "F", "(Lt4/k0;)V", "p", "Lz30/l;", "getOnFocusChanged", "()Lz30/l;", "Z2", "q", "Lt4/k0;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class f extends m.c implements j {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super k0, l30.j0> onFocusChanged;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private k0 focusState;

    public f(z30.l<? super k0, l30.j0> lVar) {
        this.onFocusChanged = lVar;
    }

    @Override // t4.j
    public void F(k0 focusState) {
        if (kotlin.jvm.internal.s.e(this.focusState, focusState)) {
            return;
        }
        this.focusState = focusState;
        this.onFocusChanged.invoke(focusState);
    }

    public final void Z2(z30.l<? super k0, l30.j0> lVar) {
        this.onFocusChanged = lVar;
    }
}
