package y3;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ButtonSmallTokens.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0011\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001d\u0010\rR\u0017\u0010!\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\f\u001a\u0004\b \u0010\rR\u0017\u0010$\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010\f\u001a\u0004\b#\u0010\rR\u0017\u0010&\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b\u0012\u0010\b¨\u0006'"}, d2 = {"Ly3/h;", "", "<init>", "()V", "Ll6/i;", "b", "F", "a", "()F", "ContainerHeight", "Ly3/e0;", "c", "Ly3/e0;", "()Ly3/e0;", "ContainerShapeRound", "d", "getContainerShapeSquare", "ContainerShapeSquare", "e", "IconLabelSpace", "f", "getIconSize-D9Ej5fM", "IconSize", "g", "LeadingSpace", "h", "getOutlinedOutlineWidth-D9Ej5fM", "OutlinedOutlineWidth", "i", "getPressedContainerShape", "PressedContainerShape", "j", "getSelectedContainerShapeRound", "SelectedContainerShapeRound", "k", "getSelectedContainerShapeSquare", "SelectedContainerShapeSquare", "l", "TrailingSpace", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f89016a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerHeight = l6.i.j((float) 40.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final e0 ContainerShapeRound;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final e0 ContainerShapeSquare;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float IconLabelSpace;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float LeadingSpace;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final float OutlinedOutlineWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final e0 PressedContainerShape;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final e0 SelectedContainerShapeRound;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final e0 SelectedContainerShapeSquare;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final float TrailingSpace;

    static {
        e0 e0Var = e0.CornerFull;
        ContainerShapeRound = e0Var;
        e0 e0Var2 = e0.CornerMedium;
        ContainerShapeSquare = e0Var2;
        IconLabelSpace = l6.i.j((float) 8.0d);
        IconSize = l6.i.j((float) 20.0d);
        float f11 = (float) 16.0d;
        LeadingSpace = l6.i.j(f11);
        OutlinedOutlineWidth = l6.i.j((float) 1.0d);
        PressedContainerShape = e0.CornerSmall;
        SelectedContainerShapeRound = e0Var;
        SelectedContainerShapeSquare = e0Var2;
        TrailingSpace = l6.i.j(f11);
    }

    private h() {
    }

    public final float a() {
        return ContainerHeight;
    }

    public final e0 b() {
        return ContainerShapeRound;
    }

    public final float c() {
        return IconLabelSpace;
    }

    public final float d() {
        return LeadingSpace;
    }

    public final float e() {
        return TrailingSpace;
    }
}
