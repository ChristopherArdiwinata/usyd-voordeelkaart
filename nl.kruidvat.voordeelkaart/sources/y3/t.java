package y3;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: MenuTokens.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012R\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u001c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\b¨\u0006#"}, d2 = {"Ly3/t;", "", "<init>", "()V", "Ly3/k;", "b", "Ly3/k;", "a", "()Ly3/k;", "ContainerColor", "Ll6/i;", "c", "F", "()F", "ContainerElevation", "Ly3/e0;", "d", "Ly3/e0;", "()Ly3/e0;", "ContainerShape", "e", "getFocusIndicatorColor", "FocusIndicatorColor", "f", "getListItemSelectedContainerColor", "ListItemSelectedContainerColor", "g", "getListItemSelectedLabelTextColor", "ListItemSelectedLabelTextColor", "h", "getListItemSelectedLeadingTrailingIconColor", "ListItemSelectedLeadingTrailingIconColor", "i", "getMenuListItemLeadingIconColor", "MenuListItemLeadingIconColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f89457a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final k ContainerColor = k.SurfaceContainer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerElevation = n.f89200a.c();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final e0 ContainerShape = e0.CornerExtraSmall;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final k FocusIndicatorColor = k.Secondary;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final k ListItemSelectedContainerColor = k.SecondaryContainer;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final k ListItemSelectedLabelTextColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final k ListItemSelectedLeadingTrailingIconColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final k MenuListItemLeadingIconColor;

    static {
        k kVar = k.OnSecondaryContainer;
        ListItemSelectedLabelTextColor = kVar;
        ListItemSelectedLeadingTrailingIconColor = kVar;
        MenuListItemLeadingIconColor = kVar;
    }

    private t() {
    }

    public final k a() {
        return ContainerColor;
    }

    public final float b() {
        return ContainerElevation;
    }

    public final e0 c() {
        return ContainerShape;
    }
}
