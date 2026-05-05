package e5;

import android.view.InputDevice;
import android.view.MotionEvent;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: AndroidIndirectPointerEvent.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0015\u0010\r\u001a\u00020\u0005*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"", "actionMasked", "Le5/e;", "a", "(I)I", "Landroid/view/MotionEvent;", "motionEvent", "Le5/d;", "c", "(Landroid/view/MotionEvent;)I", "Le5/c;", "b", "(Le5/c;)Landroid/view/MotionEvent;", "nativeEvent", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final int a(int i11) {
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    return e.INSTANCE.a();
                }
                if (i11 != 5) {
                    if (i11 != 6) {
                        return e.INSTANCE.d();
                    }
                }
            }
            return e.INSTANCE.c();
        }
        return e.INSTANCE.b();
    }

    public static final MotionEvent b(c cVar) {
        s.g(cVar, "null cannot be cast to non-null type androidx.compose.ui.input.indirect.AndroidIndirectPointerEvent");
        return ((a) cVar).getNativeEvent();
    }

    public static final int c(MotionEvent motionEvent) {
        if (!motionEvent.isFromSource(2097152)) {
            throw new IllegalArgumentException("MotionEvent must be a touch navigation source");
        }
        InputDevice device = motionEvent.getDevice();
        if (device != null) {
            InputDevice.MotionRange motionRange = device.getMotionRange(0);
            InputDevice.MotionRange motionRange2 = device.getMotionRange(1);
            if (motionRange != null && motionRange2 == null) {
                return d.INSTANCE.b();
            }
            if (motionRange2 != null && motionRange == null) {
                return d.INSTANCE.c();
            }
            if (motionRange != null && motionRange2 != null) {
                float range = motionRange.getRange();
                float range2 = motionRange2.getRange();
                if (range > range2 && (range2 == 0.0f || range / range2 >= 5.0f)) {
                    return d.INSTANCE.b();
                }
                if (range2 > range && (range == 0.0f || range2 / range >= 5.0f)) {
                    return d.INSTANCE.c();
                }
            }
        }
        return d.INSTANCE.a();
    }
}
