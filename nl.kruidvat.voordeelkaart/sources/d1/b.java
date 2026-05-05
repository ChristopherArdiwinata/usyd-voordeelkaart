package d1;

import b1.f0;
import b1.m1;
import com.adyen.threeds2.R;
import f1.DynamicRangeFeature;
import f1.FpsRangeFeature;
import f1.ImageFormatFeature;
import f1.VideoStabilizationFeature;
import i1.d0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import l30.m;
import l30.n;

/* JADX INFO: compiled from: GroupableFeature.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b'\u0018\u0000 \u00172\u00020\u0001:\u0001\u000fB\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0013\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00048aX \u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Ld1/b;", "", "<init>", "()V", "Lf1/b;", "", "e", "(Lf1/b;)I", "Li1/d0;", "cameraInfoInternal", "Lb1/m1;", "sessionConfig", "", "d", "(Li1/d0;Lb1/m1;)Z", "a", "Ll30/m;", "getFeatureType", "()I", "featureType", "c", "()Lf1/b;", "featureTypeInternal", "b", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f22996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f22997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f22998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f22999f;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final m featureType = n.b(new z30.a() { // from class: d1.a
        @Override // z30.a
        public final Object invoke() {
            return Integer.valueOf(b.b(this.f22994a));
        }
    });

    /* JADX INFO: renamed from: d1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GroupableFeature.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class C0317b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23001a;

        static {
            int[] iArr = new int[f1.b.values().length];
            try {
                iArr[f1.b.DYNAMIC_RANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f1.b.FPS_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f1.b.VIDEO_STABILIZATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[f1.b.IMAGE_FORMAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f23001a = iArr;
        }
    }

    static {
        f0 HLG_10_BIT = f0.f9411f;
        s.h(HLG_10_BIT, "HLG_10_BIT");
        f22996c = new DynamicRangeFeature(HLG_10_BIT);
        f22997d = new FpsRangeFeature(60, 60);
        f22998e = new VideoStabilizationFeature(VideoStabilizationFeature.b.PREVIEW);
        f22999f = new ImageFormatFeature(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int b(b bVar) {
        return bVar.e(bVar.getFeatureTypeInternal());
    }

    private final int e(f1.b bVar) {
        int i11 = C0317b.f23001a[bVar.ordinal()];
        if (i11 == 1) {
            return 0;
        }
        if (i11 == 2) {
            return 1;
        }
        if (i11 == 3) {
            return 2;
        }
        if (i11 == 4) {
            return 3;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: c */
    public abstract f1.b getFeatureTypeInternal();

    public boolean d(d0 cameraInfoInternal, m1 sessionConfig) {
        s.i(cameraInfoInternal, "cameraInfoInternal");
        s.i(sessionConfig, "sessionConfig");
        return true;
    }
}
