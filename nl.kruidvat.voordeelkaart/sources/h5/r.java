package h5;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;

/* JADX INFO: compiled from: PointerEvent.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"\u0015\u0010\u0007\u001a\u00020\u0004*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u0015\u0010\t\u001a\u00020\u0004*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006\"\u0015\u0010\u000b\u001a\u00020\u0004*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006\"\u0015\u0010\r\u001a\u00020\u0004*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006\"\u0015\u0010\u000f\u001a\u00020\u0004*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006\"\u0015\u0010\u0011\u001a\u00020\u0004*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006*\f\b\u0000\u0010\u0013\"\u00020\u00122\u00020\u0012*\f\b\u0000\u0010\u0014\"\u00020\u00122\u00020\u0012¨\u0006\u0015"}, d2 = {"Lh5/l0;", "a", "()I", "Lh5/m;", "", "e", "(I)Z", "isPrimaryPressed", "f", "isSecondaryPressed", "c", "isCtrlPressed", "d", "isMetaPressed", "b", "isAltPressed", "g", "isShiftPressed", "", "NativePointerButtons", "NativePointerKeyboardModifiers", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {
    public static final int a() {
        return l0.b(0);
    }

    public static final boolean b(int i11) {
        return (i11 & 2) != 0;
    }

    public static final boolean c(int i11) {
        return (i11 & 4096) != 0;
    }

    public static final boolean d(int i11) {
        return (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0;
    }

    public static final boolean e(int i11) {
        return (i11 & 33) != 0;
    }

    public static final boolean f(int i11) {
        return (i11 & 66) != 0;
    }

    public static final boolean g(int i11) {
        return (i11 & 1) != 0;
    }
}
