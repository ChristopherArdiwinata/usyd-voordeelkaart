package l6;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Density.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0017¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0002H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\u0003*\u00020\tH\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u0006*\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u0002*\u00020\u0006H\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u0002*\u00020\u0003H\u0017¢\u0006\u0004\b\u0010\u0010\u0005J\u0013\u0010\u0011\u001a\u00020\t*\u00020\u0003H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0013*\u00020\u0014H\u0017¢\u0006\u0004\b\u0017\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Ll6/e;", "Ll6/m;", "Ll6/i;", "", "O1", "(F)F", "", "O0", "(F)I", "Ll6/w;", "X0", "(J)F", "X1", "(J)I", "I1", "(I)F", "J1", "p0", "(F)J", "Ll6/l;", "Lu4/k;", "i2", "(J)J", "b0", "getDensity", "()F", "getDensity$annotations", "()V", "density", "ui-unit"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface e extends m {
    default float I1(int i11) {
        return i.j(i11 / getDensity());
    }

    default float J1(float f11) {
        return i.j(f11 / getDensity());
    }

    default int O0(float f11) {
        float fO1 = O1(f11);
        if (Float.isInfinite(fO1)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fO1);
    }

    default float O1(float f11) {
        return f11 * getDensity();
    }

    default float X0(long j11) {
        if (!y.g(w.g(j11), y.INSTANCE.b())) {
            n.b("Only Sp can convert to Px");
        }
        return O1(g0(j11));
    }

    default int X1(long j11) {
        return Math.round(X0(j11));
    }

    default long b0(long j11) {
        return j11 != 9205357640488583168L ? j.a(J1(Float.intBitsToFloat((int) (j11 >> 32))), J1(Float.intBitsToFloat((int) (j11 & 4294967295L)))) : l.INSTANCE.a();
    }

    float getDensity();

    default long i2(long j11) {
        if (j11 == 9205357640488583168L) {
            return u4.k.INSTANCE.a();
        }
        float fO1 = O1(l.j(j11));
        return u4.k.d((((long) Float.floatToRawIntBits(O1(l.i(j11)))) & 4294967295L) | (Float.floatToRawIntBits(fO1) << 32));
    }

    default long p0(float f11) {
        return a0(J1(f11));
    }
}
