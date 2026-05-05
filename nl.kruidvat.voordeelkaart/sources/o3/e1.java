package o3;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SelectionHandles.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\"\u001a\u0010\u0012\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0014\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011\" \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lu4/e;", "position", "a", "(J)J", "", "isStartHandle", "Li6/i;", "direction", "handlesCrossed", "f", "(ZLi6/i;Z)Z", "areHandlesCrossed", "e", "(Li6/i;Z)Z", "Ll6/i;", "F", "c", "()F", "HandleWidth", "b", "HandleHeight", "Lu5/h0;", "Lo3/d1;", "Lu5/h0;", "d", "()Lu5/h0;", "SelectionHandleInfoKey", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f55734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f55735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final u5.h0<SelectionHandleInfo> f55736c = new u5.h0<>("SelectionHandleInfo", (z30.p) null, 2, (DefaultConstructorMarker) null);

    static {
        float f11 = 25;
        f55734a = l6.i.j(f11);
        f55735b = l6.i.j(f11);
    }

    public static final long a(long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32));
        return u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)) - 1.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    public static final float b() {
        return f55735b;
    }

    public static final float c() {
        return f55734a;
    }

    public static final u5.h0<SelectionHandleInfo> d() {
        return f55736c;
    }

    public static final boolean e(i6.i iVar, boolean z11) {
        if (iVar != i6.i.Ltr || z11) {
            return iVar == i6.i.Rtl && z11;
        }
        return true;
    }

    public static final boolean f(boolean z11, i6.i iVar, boolean z12) {
        return z11 ? e(iVar, z12) : !e(iVar, z12);
    }
}
