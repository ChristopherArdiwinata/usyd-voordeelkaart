package f1;

import b1.a2;
import b1.f0;
import b1.m1;
import b1.y0;
import com.adyen.threeds2.R;
import i1.d0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: f1.a, reason: from toString */
/* JADX INFO: compiled from: DynamicRangeFeature.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00148\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lf1/a;", "Ld1/b;", "Lb1/f0;", "dynamicRange", "<init>", "(Lb1/f0;)V", "Li1/d0;", "cameraInfoInternal", "Lb1/m1;", "sessionConfig", "", "d", "(Li1/d0;Lb1/m1;)Z", "", "toString", "()Ljava/lang/String;", "g", "Lb1/f0;", "f", "()Lb1/f0;", "Lf1/b;", "h", "Lf1/b;", "c", "()Lf1/b;", "featureTypeInternal", "i", "a", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class DynamicRangeFeature extends d1.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f0 f26851j;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final f0 dynamicRange;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final b featureTypeInternal;

    static {
        f0 SDR = f0.f9409d;
        s.h(SDR, "SDR");
        f26851j = SDR;
    }

    public DynamicRangeFeature(f0 dynamicRange) {
        s.i(dynamicRange, "dynamicRange");
        this.dynamicRange = dynamicRange;
        this.featureTypeInternal = b.DYNAMIC_RANGE;
    }

    @Override // d1.b
    /* JADX INFO: renamed from: c, reason: from getter */
    public b getFeatureTypeInternal() {
        return this.featureTypeInternal;
    }

    @Override // d1.b
    public boolean d(d0 cameraInfoInternal, m1 sessionConfig) {
        s.i(cameraInfoInternal, "cameraInfoInternal");
        s.i(sessionConfig, "sessionConfig");
        Set<f0> setB = cameraInfoInternal.b();
        s.h(setB, "getSupportedDynamicRanges(...)");
        y0.a("DynamicRangeFeature", "isSupportedIndividually: cameraInfoSupportedDynamicRanges = " + setB + ", this = " + this);
        if (!setB.contains(this.dynamicRange)) {
            return false;
        }
        for (a2 a2Var : sessionConfig.k()) {
            Set<f0> setA = a2Var.A(cameraInfoInternal);
            y0.a("DynamicRangeFeature", "isSupportedIndividually: useCaseSupportedDynamicRanges = " + setA + ", this = " + this + ", useCases = " + a2Var);
            if (setA != null && !setA.contains(this.dynamicRange)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final f0 getDynamicRange() {
        return this.dynamicRange;
    }

    public String toString() {
        return "DynamicRangeFeature(dynamicRange=" + this.dynamicRange + ')';
    }
}
