package h5;

import com.adyen.threeds2.R;
import h5.m0;
import kotlin.Metadata;

/* JADX INFO: compiled from: PointerIcon.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lh5/t;", "Lh5/f;", "Lh5/u;", "icon", "", "overrideDescendants", "<init>", "(Lh5/u;Z)V", "Lh5/m0;", "pointerType", "j3", "(I)Z", "Ll30/j0;", "b3", "(Lh5/u;)V", "", "y", "Ljava/lang/String;", "p3", "()Ljava/lang/String;", "traverseKey", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t extends f {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final String traverseKey;

    public t(u uVar, boolean z11) {
        super(uVar, z11, null, 4, null);
        this.traverseKey = "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }

    @Override // h5.f
    public void b3(u icon) {
        w wVarI3 = i3();
        if (wVarI3 != null) {
            wVarI3.a(icon);
        }
    }

    @Override // h5.f
    public boolean j3(int pointerType) {
        m0.Companion companion = m0.INSTANCE;
        return (m0.i(pointerType, companion.c()) || m0.i(pointerType, companion.a())) ? false : true;
    }

    @Override // n5.i2
    /* JADX INFO: renamed from: p3, reason: from getter */
    public String getTraverseKey() {
        return this.traverseKey;
    }
}
