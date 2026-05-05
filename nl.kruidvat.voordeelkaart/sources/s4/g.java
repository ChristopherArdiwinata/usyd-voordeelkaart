package s4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;
import o4.m;

/* JADX INFO: compiled from: DrawModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\u0005*\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Ls4/g;", "Lo4/m$c;", "Ln5/t;", "Lkotlin/Function1;", "Lx4/f;", "Ll30/j0;", "onDraw", "<init>", "(Lz30/l;)V", "Lx4/c;", "l", "(Lx4/c;)V", "p", "Lz30/l;", "getOnDraw", "()Lz30/l;", "Z2", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g extends m.c implements n5.t {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super x4.f, j0> onDraw;

    public g(z30.l<? super x4.f, j0> lVar) {
        this.onDraw = lVar;
    }

    public final void Z2(z30.l<? super x4.f, j0> lVar) {
        this.onDraw = lVar;
    }

    @Override // n5.t
    public void l(x4.c cVar) {
        this.onDraw.invoke(cVar);
        cVar.q2();
    }
}
