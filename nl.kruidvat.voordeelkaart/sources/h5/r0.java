package h5;

import com.adyen.threeds2.R;
import h5.m0;
import kotlin.Metadata;
import n5.DpTouchBoundsExpansion;

/* JADX INFO: compiled from: PointerIcon.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lh5/r0;", "Lh5/f;", "Lh5/u;", "icon", "", "overrideDescendants", "Ln5/s;", "touchBoundsExpansion", "<init>", "(Lh5/u;ZLn5/s;)V", "Lh5/m0;", "pointerType", "j3", "(I)Z", "Ll30/j0;", "b3", "(Lh5/u;)V", "", "y", "Ljava/lang/String;", "p3", "()Ljava/lang/String;", "traverseKey", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r0 extends f {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final String traverseKey;

    public r0(u uVar, boolean z11, DpTouchBoundsExpansion dpTouchBoundsExpansion) {
        super(uVar, z11, dpTouchBoundsExpansion);
        this.traverseKey = "androidx.compose.ui.input.pointer.StylusHoverIcon";
    }

    @Override // h5.f
    public void b3(u icon) {
        w wVarI3 = i3();
        if (wVarI3 != null) {
            wVarI3.c(icon);
        }
    }

    @Override // h5.f
    public boolean j3(int pointerType) {
        m0.Companion companion = m0.INSTANCE;
        return m0.i(pointerType, companion.c()) || m0.i(pointerType, companion.a());
    }

    @Override // n5.i2
    /* JADX INFO: renamed from: p3, reason: from getter */
    public String getTraverseKey() {
        return this.traverseKey;
    }
}
