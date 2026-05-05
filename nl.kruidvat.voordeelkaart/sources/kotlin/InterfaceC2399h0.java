package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l6.u;
import m20.a;

/* JADX INFO: renamed from: l5.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Ll5/h0;", "", "Ll5/a0;", a.f49006c, "()Ll5/a0;", "coordinates", "", "F", "()Z", "isPlaced", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "layoutDirection", "d", "isAttached", "", "E", "()I", "semanticsId", "G", "isDeactivated", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC2399h0 {
    InterfaceC2371a0 D();

    /* JADX INFO: renamed from: E */
    int getSemanticsId();

    boolean F();

    /* JADX INFO: renamed from: G */
    default boolean getIsDeactivated() {
        return false;
    }

    boolean d();

    u getLayoutDirection();
}
