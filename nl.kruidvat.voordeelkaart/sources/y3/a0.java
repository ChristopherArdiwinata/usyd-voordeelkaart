package y3;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ProgressIndicatorTokens.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u001a\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0019\u0010\u000e¨\u0006\u001b"}, d2 = {"Ly3/a0;", "", "<init>", "()V", "Ly3/k;", "b", "Ly3/k;", "a", "()Ly3/k;", "ActiveIndicatorColor", "Ly3/e0;", "c", "Ly3/e0;", "getActiveShape", "()Ly3/e0;", "ActiveShape", "d", "getStopColor", "StopColor", "e", "getStopShape", "StopShape", "f", "TrackColor", "g", "getTrackShape", "TrackShape", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f88884a = new a0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final k ActiveIndicatorColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final e0 ActiveShape;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final k StopColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final e0 StopShape;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final k TrackColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final e0 TrackShape;

    static {
        k kVar = k.Primary;
        ActiveIndicatorColor = kVar;
        e0 e0Var = e0.CornerFull;
        ActiveShape = e0Var;
        StopColor = kVar;
        StopShape = e0Var;
        TrackColor = k.SecondaryContainer;
        TrackShape = e0Var;
    }

    private a0() {
    }

    public final k a() {
        return ActiveIndicatorColor;
    }

    public final k b() {
        return TrackColor;
    }
}
