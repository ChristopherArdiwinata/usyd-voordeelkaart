package y3;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: RadioButtonTokens.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001d\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\n\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\r\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001d\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010 \u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b'\u0010\b¨\u0006)"}, d2 = {"Ly3/b0;", "", "<init>", "()V", "Ly3/k;", "b", "Ly3/k;", "a", "()Ly3/k;", "DisabledSelectedIconColor", "c", "DisabledUnselectedIconColor", "Ll6/i;", "d", "F", "()F", "IconSize", "e", "getSelectedFocusIconColor", "SelectedFocusIconColor", "f", "getSelectedHoverIconColor", "SelectedHoverIconColor", "g", "SelectedIconColor", "h", "getSelectedPressedIconColor", "SelectedPressedIconColor", "i", "StateLayerSize", "j", "getUnselectedFocusIconColor", "UnselectedFocusIconColor", "k", "getUnselectedHoverIconColor", "UnselectedHoverIconColor", "l", "UnselectedIconColor", "m", "getUnselectedPressedIconColor", "UnselectedPressedIconColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f88894a = new b0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final k DisabledSelectedIconColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final k DisabledUnselectedIconColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final k SelectedFocusIconColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final k SelectedHoverIconColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final k SelectedIconColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final k SelectedPressedIconColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final float StateLayerSize;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final k UnselectedFocusIconColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final k UnselectedHoverIconColor;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final k UnselectedIconColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final k UnselectedPressedIconColor;

    static {
        k kVar = k.OnSurface;
        DisabledSelectedIconColor = kVar;
        DisabledUnselectedIconColor = kVar;
        IconSize = l6.i.j((float) 20.0d);
        k kVar2 = k.Primary;
        SelectedFocusIconColor = kVar2;
        SelectedHoverIconColor = kVar2;
        SelectedIconColor = kVar2;
        SelectedPressedIconColor = kVar2;
        StateLayerSize = l6.i.j((float) 40.0d);
        UnselectedFocusIconColor = kVar;
        UnselectedHoverIconColor = kVar;
        UnselectedIconColor = k.OnSurfaceVariant;
        UnselectedPressedIconColor = kVar;
    }

    private b0() {
    }

    public final k a() {
        return DisabledSelectedIconColor;
    }

    public final k b() {
        return DisabledUnselectedIconColor;
    }

    public final float c() {
        return IconSize;
    }

    public final k d() {
        return SelectedIconColor;
    }

    public final float e() {
        return StateLayerSize;
    }

    public final k f() {
        return UnselectedIconColor;
    }
}
