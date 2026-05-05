package ue0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f40.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l6.e;
import l6.u;
import v4.e4;
import v4.m3;
import v4.q3;
import v4.x0;

/* JADX INFO: compiled from: ZigZagReceipt.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lue0/a;", "Lv4/e4;", "", "amplitude", "", "minTriangleCount", "maxTriangleCount", "<init>", "(FII)V", OTUXParamsKeys.OT_UX_WIDTH, "b", "(F)I", "Lu4/k;", "size", "Ll6/u;", "layoutDirection", "Ll6/e;", "density", "Lv4/m3;", "a", "(JLl6/u;Ll6/e;)Lv4/m3;", "F", "I", "c", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float amplitude;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int minTriangleCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int maxTriangleCount;

    public a(float f11, int i11, int i12) {
        this.amplitude = f11;
        this.minTriangleCount = i11;
        this.maxTriangleCount = i12;
    }

    private final int b(float width) {
        return k.n(b40.a.e(width / 24.0f), this.minTriangleCount, this.maxTriangleCount);
    }

    @Override // v4.e4
    public m3 a(long size, u layoutDirection, e density) {
        s.i(layoutDirection, "layoutDirection");
        s.i(density, "density");
        q3 q3VarA = x0.a();
        int i11 = (int) (size >> 32);
        int iB = b(Float.intBitsToFloat(i11));
        float fIntBitsToFloat = Float.intBitsToFloat(i11) / iB;
        q3VarA.a(0.0f, this.amplitude);
        for (int i12 = 0; i12 < iB; i12++) {
            float f11 = i12 * fIntBitsToFloat;
            q3VarA.d((fIntBitsToFloat / 2) + f11, 0.0f);
            q3VarA.d(f11 + fIntBitsToFloat, this.amplitude);
        }
        int i13 = (int) (size & 4294967295L);
        q3VarA.d(Float.intBitsToFloat(i11), Float.intBitsToFloat(i13) - this.amplitude);
        while (true) {
            iB--;
            if (-1 >= iB) {
                q3VarA.d(0.0f, this.amplitude);
                q3VarA.close();
                return new m3.a(q3VarA);
            }
            float f12 = iB * fIntBitsToFloat;
            q3VarA.d((fIntBitsToFloat / 2) + f12, Float.intBitsToFloat(i13));
            q3VarA.d(f12, Float.intBitsToFloat(i13) - this.amplitude);
        }
    }

    public /* synthetic */ a(float f11, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 12.0f : f11, (i13 & 2) != 0 ? 10 : i11, (i13 & 4) != 0 ? 40 : i12);
    }
}
