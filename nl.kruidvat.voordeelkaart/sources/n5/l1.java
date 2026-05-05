package n5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: ObserverModifierNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u00020\u0004\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u00028\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lo4/m$c;", "Ln5/k1;", "T", "Lkotlin/Function0;", "Ll30/j0;", "block", "a", "(Lo4/m$c;Lz30/a;)V", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l1 {
    public static final <T extends m.c & k1> void a(T t11, z30.a<l30.j0> aVar) {
        m1 ownerScope = t11.getOwnerScope();
        if (ownerScope == null) {
            ownerScope = new m1(t11);
            t11.U2(ownerScope);
        }
        s1 snapshotObserver = k.r(t11).getSnapshotObserver();
        snapshotObserver.observer.k(ownerScope, m1.INSTANCE.a(), aVar);
    }
}
