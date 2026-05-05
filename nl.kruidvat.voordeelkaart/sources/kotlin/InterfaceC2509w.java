package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC2495i;
import kotlin.Metadata;
import l6.i;

/* JADX INFO: renamed from: o6.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstraintScopeCommon.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J.\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H&ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lo6/w;", "", "Lo6/i$b;", "anchor", "Ll6/i;", "margin", "goneMargin", "Ll30/j0;", "a", "(Lo6/i$b;FF)V", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC2509w {
    static /* synthetic */ void b(InterfaceC2509w interfaceC2509w, AbstractC2495i.HorizontalAnchor horizontalAnchor, float f11, float f12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: linkTo-VpY3zN4");
        }
        if ((i11 & 2) != 0) {
            f11 = i.j(0);
        }
        if ((i11 & 4) != 0) {
            f12 = i.j(0);
        }
        interfaceC2509w.a(horizontalAnchor, f11, f12);
    }

    void a(AbstractC2495i.HorizontalAnchor anchor, float margin, float goneMargin);
}
