package i1;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: StreamUseCase.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Li1/k2;", "", "", "intValue", "<init>", "(Ljava/lang/String;II)V", "", "value", "J", "b", "()J", "DEFAULT", "PREVIEW", "VIDEO_RECORD", "STILL_CAPTURE", "VIDEO_CALL", "PREVIEW_VIDEO_STILL", "CROPPED_RAW", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k2 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ k2[] $VALUES;
    private final long value;
    public static final k2 DEFAULT = new k2("DEFAULT", 0, 0);
    public static final k2 PREVIEW = new k2("PREVIEW", 1, 1);
    public static final k2 VIDEO_RECORD = new k2("VIDEO_RECORD", 2, 3);
    public static final k2 STILL_CAPTURE = new k2("STILL_CAPTURE", 3, 2);
    public static final k2 VIDEO_CALL = new k2("VIDEO_CALL", 4, 5);
    public static final k2 PREVIEW_VIDEO_STILL = new k2("PREVIEW_VIDEO_STILL", 5, 4);
    public static final k2 CROPPED_RAW = new k2("CROPPED_RAW", 6, 6);

    static {
        k2[] k2VarArrA = a();
        $VALUES = k2VarArrA;
        $ENTRIES = r30.b.a(k2VarArrA);
    }

    private k2(String str, int i11, int i12) {
        this.value = i12;
    }

    private static final /* synthetic */ k2[] a() {
        return new k2[]{DEFAULT, PREVIEW, VIDEO_RECORD, STILL_CAPTURE, VIDEO_CALL, PREVIEW_VIDEO_STILL, CROPPED_RAW};
    }

    public static k2 valueOf(String str) {
        return (k2) Enum.valueOf(k2.class, str);
    }

    public static k2[] values() {
        return (k2[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getValue() {
        return this.value;
    }
}
