package h70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"E", "", "capacity", "Lh70/a;", "onBufferOverflow", "Lkotlin/Function1;", "Ll30/j0;", "onUndeliveredElement", "Lh70/g;", "a", "(ILh70/a;Lz30/l;)Lh70/g;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {
    public static final <E> g<E> a(int i11, a aVar, z30.l<? super E, j0> lVar) {
        if (i11 == -2) {
            return aVar == a.SUSPEND ? new e(g.INSTANCE.a(), lVar) : new q(1, aVar, lVar);
        }
        if (i11 != -1) {
            return i11 != 0 ? i11 != Integer.MAX_VALUE ? aVar == a.SUSPEND ? new e(i11, lVar) : new q(i11, aVar, lVar) : new e(Integer.MAX_VALUE, lVar) : aVar == a.SUSPEND ? new e(0, lVar) : new q(1, aVar, lVar);
        }
        if (aVar == a.SUSPEND) {
            return new q(1, a.DROP_OLDEST, lVar);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }

    public static /* synthetic */ g b(int i11, a aVar, z30.l lVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        if ((i12 & 2) != 0) {
            aVar = a.SUSPEND;
        }
        if ((i12 & 4) != 0) {
            lVar = null;
        }
        return a(i11, aVar, lVar);
    }
}
