package w4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.t1;

/* JADX INFO: compiled from: Oklab.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \f2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Lw4/q;", "Lw4/c;", "", "name", "", "id", "<init>", "(Ljava/lang/String;I)V", "component", "", "f", "(I)F", "e", "", "v", "l", "([F)[F", "v0", "v1", "v2", "", "j", "(FFF)J", "m", "(FFF)F", "x", "y", "z", "a", "colorSpace", "Lv4/r1;", "n", "(FFFFLw4/c;)J", "b", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float[] f82986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float[] f82987g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float[] f82988h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float[] f82989i;

    static {
        float[] transform = a.INSTANCE.a().getTransform();
        o oVar = o.f82972a;
        float[] fArrL = d.l(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, d.e(transform, oVar.b().c(), oVar.e().c()));
        f82986f = fArrL;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f82987g = fArr;
        f82988h = d.k(fArrL);
        f82989i = d.k(fArr);
    }

    public q(String str, int i11) {
        super(str, b.INSTANCE.a(), i11, null);
    }

    @Override // w4.c
    public float[] b(float[] v11) {
        d.n(f82986f, v11);
        v11[0] = n6.c.a(v11[0]);
        v11[1] = n6.c.a(v11[1]);
        v11[2] = n6.c.a(v11[2]);
        d.n(f82987g, v11);
        return v11;
    }

    @Override // w4.c
    public float e(int component) {
        return component == 0 ? 1.0f : 0.5f;
    }

    @Override // w4.c
    public float f(int component) {
        return component == 0 ? 0.0f : -0.5f;
    }

    @Override // w4.c
    public long j(float v02, float v12, float v22) {
        if (v02 < 0.0f) {
            v02 = 0.0f;
        }
        if (v02 > 1.0f) {
            v02 = 1.0f;
        }
        if (v12 < -0.5f) {
            v12 = -0.5f;
        }
        if (v12 > 0.5f) {
            v12 = 0.5f;
        }
        if (v22 < -0.5f) {
            v22 = -0.5f;
        }
        float f11 = v22 <= 0.5f ? v22 : 0.5f;
        float[] fArr = f82989i;
        float f12 = (fArr[0] * v02) + (fArr[3] * v12) + (fArr[6] * f11);
        float f13 = (fArr[1] * v02) + (fArr[4] * v12) + (fArr[7] * f11);
        float f14 = (fArr[2] * v02) + (fArr[5] * v12) + (fArr[8] * f11);
        float f15 = f12 * f12 * f12;
        float f16 = f13 * f13 * f13;
        float f17 = f14 * f14 * f14;
        float[] fArr2 = f82988h;
        return (((long) Float.floatToRawIntBits(((fArr2[0] * f15) + (fArr2[3] * f16)) + (fArr2[6] * f17))) << 32) | (((long) Float.floatToRawIntBits((fArr2[1] * f15) + (fArr2[4] * f16) + (fArr2[7] * f17))) & 4294967295L);
    }

    @Override // w4.c
    public float[] l(float[] v11) {
        float f11 = v11[0];
        if (f11 < 0.0f) {
            f11 = 0.0f;
        }
        if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        v11[0] = f11;
        float f12 = v11[1];
        if (f12 < -0.5f) {
            f12 = -0.5f;
        }
        if (f12 > 0.5f) {
            f12 = 0.5f;
        }
        v11[1] = f12;
        float f13 = v11[2];
        float f14 = f13 >= -0.5f ? f13 : -0.5f;
        v11[2] = f14 <= 0.5f ? f14 : 0.5f;
        d.n(f82989i, v11);
        float f15 = v11[0];
        v11[0] = f15 * f15 * f15;
        float f16 = v11[1];
        v11[1] = f16 * f16 * f16;
        float f17 = v11[2];
        v11[2] = f17 * f17 * f17;
        d.n(f82988h, v11);
        return v11;
    }

    @Override // w4.c
    public float m(float v02, float v12, float v22) {
        if (v02 < 0.0f) {
            v02 = 0.0f;
        }
        if (v02 > 1.0f) {
            v02 = 1.0f;
        }
        if (v12 < -0.5f) {
            v12 = -0.5f;
        }
        if (v12 > 0.5f) {
            v12 = 0.5f;
        }
        if (v22 < -0.5f) {
            v22 = -0.5f;
        }
        float f11 = v22 <= 0.5f ? v22 : 0.5f;
        float[] fArr = f82989i;
        float f12 = (fArr[0] * v02) + (fArr[3] * v12) + (fArr[6] * f11);
        float f13 = (fArr[1] * v02) + (fArr[4] * v12) + (fArr[7] * f11);
        float f14 = (fArr[2] * v02) + (fArr[5] * v12) + (fArr[8] * f11);
        float f15 = f12 * f12 * f12;
        float f16 = f13 * f13 * f13;
        float[] fArr2 = f82988h;
        return (fArr2[2] * f15) + (fArr2[5] * f16) + (fArr2[8] * f14 * f14 * f14);
    }

    @Override // w4.c
    public long n(float x11, float y11, float z11, float a11, c colorSpace) {
        float[] fArr = f82986f;
        float f11 = (fArr[0] * x11) + (fArr[3] * y11) + (fArr[6] * z11);
        float f12 = (fArr[1] * x11) + (fArr[4] * y11) + (fArr[7] * z11);
        float f13 = (fArr[2] * x11) + (fArr[5] * y11) + (fArr[8] * z11);
        float fA = n6.c.a(f11);
        float fA2 = n6.c.a(f12);
        float fA3 = n6.c.a(f13);
        float[] fArr2 = f82987g;
        return t1.a((fArr2[0] * fA) + (fArr2[3] * fA2) + (fArr2[6] * fA3), (fArr2[1] * fA) + (fArr2[4] * fA2) + (fArr2[7] * fA3), (fArr2[2] * fA) + (fArr2[5] * fA2) + (fArr2[8] * fA3), a11, colorSpace);
    }
}
