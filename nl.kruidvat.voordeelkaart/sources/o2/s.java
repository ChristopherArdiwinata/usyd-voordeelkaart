package o2;

import b6.FontWeight;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.e;
import x5.TextStyle;

/* JADX INFO: compiled from: ContextMenuUi.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0013\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\fR\u0017\u0010\u0016\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0018\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010#\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010$\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0017\u0010\fR\u0017\u0010&\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b%\u0010\fR\u0017\u0010'\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010\u000b\u001a\u0004\b\u001a\u0010\fR\u0017\u0010(\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\u0011\u0010\fR\u0017\u0010*\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010\u000b\u001a\u0004\b\u0014\u0010\fR\u0017\u00100\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u00106\u001a\u0002018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u00109\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b7\u0010-\u001a\u0004\b8\u0010/R\u0017\u0010<\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b:\u0010-\u001a\u0004\b;\u0010/¨\u0006="}, d2 = {"Lo2/s;", "", "<init>", "()V", "Lv4/r1;", "color", "Lx5/b4;", "l", "(J)Lx5/b4;", "Ll6/i;", "b", "F", "()F", "ContainerWidthMin", "c", "a", "ContainerWidthMax", "d", "i", "ListItemHeight", "e", "j", "MenuContainerElevation", "f", "CornerRadius", "Lo4/e$c;", "g", "Lo4/e$c;", "h", "()Lo4/e$c;", "LabelVerticalTextAlignment", "Li6/j;", "I", "getLabelHorizontalTextAlignment-e0LSkKk", "()I", "LabelHorizontalTextAlignment", "HorizontalPadding", "k", "VerticalPadding", "IconSize", "DividerHeight", "m", "DividerVerticalPadding", "Ll6/w;", "n", "J", "getFontSize-XSAIIZE", "()J", "FontSize", "Lb6/e0;", "o", "Lb6/e0;", "getFontWeight", "()Lb6/e0;", "FontWeight", "p", "getLineHeight-XSAIIZE", "LineHeight", "q", "getLetterSpacing-XSAIIZE", "LetterSpacing", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final float VerticalPadding;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final float DividerVerticalPadding;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f55492a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerWidthMin = l6.i.j(R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerWidthMax = l6.i.j(280);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float ListItemHeight = l6.i.j(48);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float MenuContainerElevation = l6.i.j(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float CornerRadius = l6.i.j(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final e.c LabelVerticalTextAlignment = o4.e.INSTANCE.i();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final int LabelHorizontalTextAlignment = i6.j.INSTANCE.f();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final float HorizontalPadding = l6.i.j(12);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final float IconSize = l6.i.j(24);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final float DividerHeight = l6.i.j(1);

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final long FontSize = l6.x.g(14);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final FontWeight FontWeight = FontWeight.INSTANCE.e();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final long LineHeight = l6.x.g(20);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final long LetterSpacing = l6.x.f(0.1f);

    static {
        float f11 = 8;
        VerticalPadding = l6.i.j(f11);
        DividerVerticalPadding = l6.i.j(f11);
    }

    private s() {
    }

    public final float a() {
        return ContainerWidthMax;
    }

    public final float b() {
        return ContainerWidthMin;
    }

    public final float c() {
        return CornerRadius;
    }

    public final float d() {
        return DividerHeight;
    }

    public final float e() {
        return DividerVerticalPadding;
    }

    public final float f() {
        return HorizontalPadding;
    }

    public final float g() {
        return IconSize;
    }

    public final e.c h() {
        return LabelVerticalTextAlignment;
    }

    public final float i() {
        return ListItemHeight;
    }

    public final float j() {
        return MenuContainerElevation;
    }

    public final float k() {
        return VerticalPadding;
    }

    public final TextStyle l(long color) {
        int i11 = LabelHorizontalTextAlignment;
        return new TextStyle(color, FontSize, FontWeight, null, null, null, null, LetterSpacing, null, null, null, 0L, null, null, null, i11, 0, LineHeight, null, null, null, 0, 0, null, 16613240, null);
    }
}
