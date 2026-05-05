package nl.kruidvat.customer.utils;

import com.adyen.threeds2.R;
import kotlin.C3837g5;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import v2.z0;

/* JADX INFO: compiled from: ComposeScrollUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\r\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\nR\u001b\u0010\u0012\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\t\u0010\u0011¨\u0006\u0013"}, d2 = {"Lnl/kruidvat/customer/utils/r;", "", "Lv2/z0;", "lazyListState", "<init>", "(Lv2/z0;)V", "a", "Lv2/z0;", "", "b", "I", "positionY", "c", "visibleItem", "Lnl/kruidvat/customer/utils/j0;", "d", "Lz3/t5;", "()Lnl/kruidvat/customer/utils/j0;", "scrollDirection", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z0 lazyListState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int positionY;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int visibleItem;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 scrollDirection;

    public r(z0 lazyListState) {
        kotlin.jvm.internal.s.i(lazyListState, "lazyListState");
        this.lazyListState = lazyListState;
        this.positionY = lazyListState.y();
        this.visibleItem = lazyListState.x();
        this.scrollDirection = C3837g5.e(new z30.a() { // from class: nl.kruidvat.customer.utils.q
            @Override // z30.a
            public final Object invoke() {
                return r.c(this.f54890a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(r rVar) {
        if (!rVar.lazyListState.b()) {
            return j0.None;
        }
        int iX = rVar.lazyListState.x();
        int iY = rVar.lazyListState.y();
        int i11 = rVar.visibleItem;
        if (iX == i11) {
            j0 j0Var = iY > rVar.positionY ? j0.Down : j0.Up;
            rVar.positionY = iY;
            return j0Var;
        }
        j0 j0Var2 = iX > i11 ? j0.Down : j0.Up;
        rVar.positionY = iY;
        rVar.visibleItem = iX;
        return j0Var2;
    }

    public final j0 b() {
        return (j0) this.scrollDirection.getValue();
    }
}
