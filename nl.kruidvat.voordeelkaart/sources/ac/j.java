package ac;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import mc.Size;
import mc.a;
import sc.g0;

/* JADX INFO: compiled from: DecodeUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u0004*\u00020\u001b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lac/j;", "", "<init>", "()V", "", "srcWidth", "srcHeight", "dstWidth", "dstHeight", "Lmc/f;", "scale", "a", "(IIIILmc/f;)I", "", "d", "(IIIILmc/f;)D", "", "e", "(FFFFLmc/f;)F", "c", "(DDDDLmc/f;)D", "Lmc/g;", "targetSize", "maxSize", "Lsc/q;", "b", "(IILmc/g;Lmc/f;Lmc/g;)J", "Lmc/a;", "f", "(Lmc/a;Lmc/f;)I", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f1507a = new j();

    /* JADX INFO: compiled from: DecodeUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1508a;

        static {
            int[] iArr = new int[mc.f.values().length];
            try {
                iArr[mc.f.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[mc.f.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f1508a = iArr;
        }
    }

    private j() {
    }

    public static final int a(int srcWidth, int srcHeight, int dstWidth, int dstHeight, mc.f scale) {
        int iMin;
        int iHighestOneBit = Integer.highestOneBit(srcWidth / dstWidth);
        int iHighestOneBit2 = Integer.highestOneBit(srcHeight / dstHeight);
        int i11 = a.f1508a[scale.ordinal()];
        if (i11 == 1) {
            iMin = Math.min(iHighestOneBit, iHighestOneBit2);
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iMin = Math.max(iHighestOneBit, iHighestOneBit2);
        }
        return f40.k.f(iMin, 1);
    }

    public static final long b(int srcWidth, int srcHeight, Size targetSize, mc.f scale, Size maxSize) {
        if (!mc.h.b(targetSize)) {
            j jVar = f1507a;
            int iF = jVar.f(targetSize.getWidth(), scale);
            srcHeight = jVar.f(targetSize.getHeight(), scale);
            srcWidth = iF;
        }
        if ((maxSize.getWidth() instanceof a.C0743a) && !g0.o(srcWidth)) {
            srcWidth = f40.k.j(srcWidth, ((a.C0743a) maxSize.getWidth()).getPx());
        }
        if ((maxSize.getHeight() instanceof a.C0743a) && !g0.o(srcHeight)) {
            srcHeight = f40.k.j(srcHeight, ((a.C0743a) maxSize.getHeight()).getPx());
        }
        return sc.q.a(srcWidth, srcHeight);
    }

    public static final double c(double srcWidth, double srcHeight, double dstWidth, double dstHeight, mc.f scale) {
        double d11 = dstWidth / srcWidth;
        double d12 = dstHeight / srcHeight;
        int i11 = a.f1508a[scale.ordinal()];
        if (i11 == 1) {
            return Math.max(d11, d12);
        }
        if (i11 == 2) {
            return Math.min(d11, d12);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final double d(int srcWidth, int srcHeight, int dstWidth, int dstHeight, mc.f scale) {
        double d11 = ((double) dstWidth) / ((double) srcWidth);
        double d12 = ((double) dstHeight) / ((double) srcHeight);
        int i11 = a.f1508a[scale.ordinal()];
        if (i11 == 1) {
            return Math.max(d11, d12);
        }
        if (i11 == 2) {
            return Math.min(d11, d12);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final float e(float srcWidth, float srcHeight, float dstWidth, float dstHeight, mc.f scale) {
        float f11 = dstWidth / srcWidth;
        float f12 = dstHeight / srcHeight;
        int i11 = a.f1508a[scale.ordinal()];
        if (i11 == 1) {
            return Math.max(f11, f12);
        }
        if (i11 == 2) {
            return Math.min(f11, f12);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final int f(mc.a aVar, mc.f fVar) {
        if (aVar instanceof a.C0743a) {
            return ((a.C0743a) aVar).getPx();
        }
        int i11 = a.f1508a[fVar.ordinal()];
        if (i11 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i11 == 2) {
            return Integer.MAX_VALUE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
