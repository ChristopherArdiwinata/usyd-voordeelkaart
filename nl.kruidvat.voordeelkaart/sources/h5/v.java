package h5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import n5.DpTouchBoundsExpansion;

/* JADX INFO: compiled from: PointerIcon.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lo4/m;", "Lh5/u;", "icon", "", "overrideDescendants", "a", "(Lo4/m;Lh5/u;Z)Lo4/m;", "Ln5/s;", "touchBoundsExpansion", "c", "(Lo4/m;Lh5/u;ZLn5/s;)Lo4/m;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v {
    public static final o4.m a(o4.m mVar, u uVar, boolean z11) {
        return mVar.x(new PointerHoverIconModifierElement(uVar, z11));
    }

    public static /* synthetic */ o4.m b(o4.m mVar, u uVar, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return a(mVar, uVar, z11);
    }

    public static final o4.m c(o4.m mVar, u uVar, boolean z11, DpTouchBoundsExpansion dpTouchBoundsExpansion) {
        return mVar.x(new StylusHoverIconModifierElement(uVar, z11, dpTouchBoundsExpansion));
    }
}
