package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import u4.e;

/* JADX INFO: renamed from: l5.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LookaheadScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\u00020\u0002*\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\n\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Ll5/r0;", "", "Ll5/a0;", "d", "(Ll5/a0;)Ll5/a0;", "sourceCoordinates", "Lu4/e;", "relativeToSource", "", "includeMotionFrameOfReference", "o", "(Ll5/a0;Ll5/a0;JZ)J", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC2439r0 {
    static /* synthetic */ long v(InterfaceC2439r0 interfaceC2439r0, InterfaceC2371a0 interfaceC2371a0, InterfaceC2371a0 interfaceC2371a02, long j11, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: localLookaheadPositionOf-au-aQtc");
        }
        if ((i11 & 2) != 0) {
            j11 = e.INSTANCE.c();
        }
        long j12 = j11;
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        return interfaceC2439r0.o(interfaceC2371a0, interfaceC2371a02, j12, z11);
    }

    InterfaceC2371a0 d(InterfaceC2371a0 interfaceC2371a0);

    default long o(InterfaceC2371a0 interfaceC2371a0, InterfaceC2371a0 interfaceC2371a02, long j11, boolean z11) {
        return C2447t0.b(this, interfaceC2371a0, interfaceC2371a02, j11, z11);
    }
}
