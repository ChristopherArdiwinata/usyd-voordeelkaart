package h5;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: PointerInteropFilter.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lh5/p0;", "Lkotlin/Function1;", "", "Ll30/j0;", "<init>", "()V", "disallowIntercept", "a", "(Z)V", "Lh5/i0;", "Lh5/i0;", "getPointerInteropFilter$ui", "()Lh5/i0;", "b", "(Lh5/i0;)V", "pointerInteropFilter", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p0 implements z30.l<Boolean, l30.j0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private i0 pointerInteropFilter;

    public void a(boolean disallowIntercept) {
        i0 i0Var = this.pointerInteropFilter;
        if (i0Var != null) {
            i0Var.c(disallowIntercept);
        }
    }

    public final void b(i0 i0Var) {
        this.pointerInteropFilter = i0Var;
    }

    @Override // z30.l
    public /* bridge */ /* synthetic */ l30.j0 invoke(Boolean bool) {
        a(bool.booleanValue());
        return l30.j0.f45804a;
    }
}
