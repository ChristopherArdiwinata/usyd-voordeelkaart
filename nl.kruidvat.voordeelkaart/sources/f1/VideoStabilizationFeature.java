package f1;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: f1.e, reason: from toString */
/* JADX INFO: compiled from: VideoStabilizationFeature.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00132\u00020\u0001:\u0002\u0014\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lf1/e;", "Ld1/b;", "Lf1/e$b;", "mode", "<init>", "(Lf1/e$b;)V", "", "toString", "()Ljava/lang/String;", "g", "Lf1/e$b;", "f", "()Lf1/e$b;", "Lf1/b;", "h", "Lf1/b;", "c", "()Lf1/b;", "featureTypeInternal", "i", "b", "a", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class VideoStabilizationFeature extends d1.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f26863j = b.OFF;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final b mode;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final f1.b featureTypeInternal;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: f1.e$b */
    /* JADX INFO: compiled from: VideoStabilizationFeature.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lf1/e$b;", "", "<init>", "(Ljava/lang/String;I)V", "OFF", "ON", "PREVIEW", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b OFF = new b("OFF", 0);
        public static final b ON = new b("ON", 1);
        public static final b PREVIEW = new b("PREVIEW", 2);

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11) {
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{OFF, ON, PREVIEW};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    public VideoStabilizationFeature(b mode) {
        s.i(mode, "mode");
        this.mode = mode;
        this.featureTypeInternal = f1.b.VIDEO_STABILIZATION;
    }

    @Override // d1.b
    /* JADX INFO: renamed from: c, reason: from getter */
    public f1.b getFeatureTypeInternal() {
        return this.featureTypeInternal;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final b getMode() {
        return this.mode;
    }

    public String toString() {
        return "VideoStabilizationFeature(mode=" + this.mode.name() + ')';
    }
}
