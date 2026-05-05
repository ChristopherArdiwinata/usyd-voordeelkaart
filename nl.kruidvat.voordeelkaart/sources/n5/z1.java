package n5;

import com.adyen.threeds2.R;
import java.util.Arrays;
import kotlin.AbstractC2373a2;
import kotlin.Metadata;

/* JADX INFO: compiled from: LookaheadDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ \u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010J?\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122 \u0010\u0018\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015\u0018\u00010\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u0003R\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u001e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010#R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010&R\"\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(¨\u0006,"}, d2 = {"Ln5/z1;", "", "<init>", "()V", "Ll5/a2;", "ruler", "", "defaultValue", "c", "(Ll5/a2;F)F", "value", "Ll30/j0;", "e", "(Ll5/a2;F)V", "", "b", "(Ll5/a2;)Z", "isLookingAhead", "Ln5/s0;", "node", "Lf2/t0;", "Lf2/u0;", "Ln5/m2;", "Ln5/j0;", "rulerReaders", "d", "(ZLn5/s0;Lf2/t0;)V", "a", "", "I", "size", "", "[Ll5/a2;", "rulers", "", "[F", "values", "", "[B", "accessFlags", "Lf2/u0;", "layoutNodes", "f", "newRulers", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private AbstractC2373a2[] rulers = new AbstractC2373a2[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float[] values = new float[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private byte[] accessFlags = new byte[32];

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private f2.u0<m2<j0>> layoutNodes = f2.i1.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final f2.u0<AbstractC2373a2> newRulers = f2.i1.b();

    public final void a() {
        int i11 = this.size;
        for (int i12 = 0; i12 < i11; i12++) {
            this.rulers[i12] = null;
            this.values[i12] = Float.NaN;
            this.accessFlags[i12] = 0;
        }
        this.size = 0;
    }

    public final boolean b(AbstractC2373a2 ruler) {
        return kotlin.collections.n.d0(this.rulers, ruler);
    }

    public final float c(AbstractC2373a2 ruler, float defaultValue) {
        int iY0 = kotlin.collections.n.y0(this.rulers, ruler);
        return iY0 < 0 ? defaultValue : this.values[iY0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(boolean r23, n5.s0 r24, f2.t0<kotlin.AbstractC2373a2, f2.u0<n5.m2<n5.j0>>> r25) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.z1.d(boolean, n5.s0, f2.t0):void");
    }

    public final void e(AbstractC2373a2 ruler, float value) {
        int iY0 = kotlin.collections.n.y0(this.rulers, ruler);
        if (iY0 >= 0) {
            float[] fArr = this.values;
            if (fArr[iY0] != value) {
                fArr[iY0] = value;
                this.accessFlags[iY0] = 1;
                return;
            } else {
                byte[] bArr = this.accessFlags;
                if (bArr[iY0] == 2) {
                    bArr[iY0] = 0;
                    return;
                }
                return;
            }
        }
        int i11 = this.size;
        AbstractC2373a2[] abstractC2373a2Arr = this.rulers;
        if (i11 == abstractC2373a2Arr.length) {
            int i12 = i11 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(abstractC2373a2Arr, i12);
            kotlin.jvm.internal.s.h(objArrCopyOf, "copyOf(...)");
            this.rulers = (AbstractC2373a2[]) objArrCopyOf;
            float[] fArrCopyOf = Arrays.copyOf(this.values, i12);
            kotlin.jvm.internal.s.h(fArrCopyOf, "copyOf(...)");
            this.values = fArrCopyOf;
            byte[] bArrCopyOf = Arrays.copyOf(this.accessFlags, i12);
            kotlin.jvm.internal.s.h(bArrCopyOf, "copyOf(...)");
            this.accessFlags = bArrCopyOf;
        }
        this.rulers[i11] = ruler;
        this.accessFlags[i11] = 3;
        this.values[i11] = value;
        this.size++;
    }
}
