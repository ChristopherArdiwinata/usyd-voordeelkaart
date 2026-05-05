package h5;

import com.adjust.sdk.network.ErrorCodes;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: PointerIcon.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\b\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u001a\u0010\n\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\t\u0010\u0007\"\u001a\u0010\f\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0005\u001a\u0004\b\u000b\u0010\u0007\"\u001a\u0010\u000e\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0005\u001a\u0004\b\r\u0010\u0007¨\u0006\u000f"}, d2 = {"", "pointerIconType", "Lh5/u;", "a", "(I)Lh5/u;", "Lh5/u;", "c", "()Lh5/u;", "pointerIconDefault", "b", "pointerIconCrosshair", "e", "pointerIconText", "d", "pointerIconHand", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u f34475a = new AndroidPointerIcon(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final u f34476b = new AndroidPointerIcon(ErrorCodes.IO_EXCEPTION);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final u f34477c = new AndroidPointerIcon(1008);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final u f34478d = new AndroidPointerIcon(ErrorCodes.UNSUPPORTED_ENCODING_EXCEPTION);

    public static final u a(int i11) {
        return new AndroidPointerIcon(i11);
    }

    public static final u b() {
        return f34476b;
    }

    public static final u c() {
        return f34475a;
    }

    public static final u d() {
        return f34478d;
    }

    public static final u e() {
        return f34477c;
    }
}
