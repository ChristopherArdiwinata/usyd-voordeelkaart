package f1;

import android.util.Range;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: renamed from: f1.c, reason: from toString */
/* JADX INFO: compiled from: FpsRangeFeature.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000b\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u0014\u001a\u00020\u000f8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lf1/c;", "Ld1/b;", "", "minFps", "maxFps", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "g", "I", "()I", "h", "f", "Lf1/b;", "i", "Lf1/b;", "c", "()Lf1/b;", "featureTypeInternal", "j", "a", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FpsRangeFeature extends d1.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Range<Integer> f26855k = new Range<>(30, 30);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final int minFps;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final int maxFps;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final b featureTypeInternal = b.FPS_RANGE;

    public FpsRangeFeature(int i11, int i12) {
        this.minFps = i11;
        this.maxFps = i12;
    }

    @Override // d1.b
    /* JADX INFO: renamed from: c, reason: from getter */
    public b getFeatureTypeInternal() {
        return this.featureTypeInternal;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getMaxFps() {
        return this.maxFps;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getMinFps() {
        return this.minFps;
    }

    public String toString() {
        return "FpsRangeFeature(minFps=" + this.minFps + ", maxFps=" + this.maxFps + ')';
    }
}
