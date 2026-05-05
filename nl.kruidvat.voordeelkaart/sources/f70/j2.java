package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lf70/j2;", "Lf70/t2;", "Lp30/h;", "parentContext", "Lkotlin/Function2;", "Lf70/o0;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "block", "<init>", "(Lp30/h;Lz30/p;)V", "G0", "()V", "d", "Lkotlin/coroutines/Continuation;", "continuation", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class j2 extends t2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Continuation<l30.j0> continuation;

    public j2(p30.h hVar, z30.p<? super o0, ? super Continuation<? super l30.j0>, ? extends Object> pVar) {
        super(hVar, false);
        this.continuation = q30.b.a(pVar, this, this);
    }

    @Override // f70.g2
    protected void G0() throws Throwable {
        l70.a.b(this.continuation, this);
    }
}
