package kotlin;

import b6.m;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l6.e;
import l6.u;
import x5.TextStyle;

/* JADX INFO: compiled from: TextFieldSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\n\u001a\u00020\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00101\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b\u0017\u0010\u000f¨\u00062"}, d2 = {"Lc3/s5;", "", "Ll6/u;", "layoutDirection", "Ll6/e;", "density", "Lb6/m$b;", "fontFamilyResolver", "Lx5/b4;", "resolvedStyle", "typeface", "<init>", "(Ll6/u;Ll6/e;Lb6/m$b;Lx5/b4;Ljava/lang/Object;)V", "Ll6/s;", "a", "()J", "Ll30/j0;", "c", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "setLayoutDirection", "(Ll6/u;)V", "b", "Ll6/e;", "getDensity", "()Ll6/e;", "setDensity", "(Ll6/e;)V", "Lb6/m$b;", "getFontFamilyResolver", "()Lb6/m$b;", "setFontFamilyResolver", "(Lb6/m$b;)V", "d", "Lx5/b4;", "getResolvedStyle", "()Lx5/b4;", "setResolvedStyle", "(Lx5/b4;)V", "e", "Ljava/lang/Object;", "getTypeface", "()Ljava/lang/Object;", "setTypeface", "(Ljava/lang/Object;)V", "value", "f", "J", "minSize", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class s5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private u layoutDirection;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private e density;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private m.b fontFamilyResolver;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private TextStyle resolvedStyle;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Object typeface;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long minSize = a();

    public s5(u uVar, e eVar, m.b bVar, TextStyle textStyle, Object obj) {
        this.layoutDirection = uVar;
        this.density = eVar;
        this.fontFamilyResolver = bVar;
        this.resolvedStyle = textStyle;
        this.typeface = obj;
    }

    private final long a() {
        return o4.b(this.resolvedStyle, this.density, this.fontFamilyResolver, null, 0, 24, null);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getMinSize() {
        return this.minSize;
    }

    public final void c(u layoutDirection, e density, m.b fontFamilyResolver, TextStyle resolvedStyle, Object typeface) {
        if (layoutDirection == this.layoutDirection && s.e(density, this.density) && s.e(fontFamilyResolver, this.fontFamilyResolver) && s.e(resolvedStyle, this.resolvedStyle) && s.e(typeface, this.typeface)) {
            return;
        }
        this.layoutDirection = layoutDirection;
        this.density = density;
        this.fontFamilyResolver = fontFamilyResolver;
        this.resolvedStyle = resolvedStyle;
        this.typeface = typeface;
        this.minSize = a();
    }
}
