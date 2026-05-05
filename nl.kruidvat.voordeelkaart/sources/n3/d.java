package n3;

import b6.m;
import com.adyen.threeds2.R;
import i6.v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import x5.TextStyle;
import x5.c4;

/* JADX INFO: compiled from: MinLinesConstrainer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0001\u0018\u0000 %2\u00020\u0001:\u0001\u0012B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0016\u0010#\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\"¨\u0006&"}, d2 = {"Ln3/d;", "", "Ll6/u;", "layoutDirection", "Lx5/b4;", "inputTextStyle", "Ll6/e;", "density", "Lb6/m$b;", "fontFamilyResolver", "<init>", "(Ll6/u;Lx5/b4;Ll6/e;Lb6/m$b;)V", "Ll6/c;", "inConstraints", "", "minLines", "c", "(JI)J", "a", "Ll6/u;", "g", "()Ll6/u;", "b", "Lx5/b4;", "f", "()Lx5/b4;", "Ll6/e;", "d", "()Ll6/e;", "Lb6/m$b;", "e", "()Lb6/m$b;", "resolvedStyle", "", "F", "lineHeightCache", "oneLineHeightCache", "h", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f50893i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static d f50894j;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l6.u layoutDirection;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextStyle inputTextStyle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l6.e density;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final m.b fontFamilyResolver;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final TextStyle resolvedStyle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float lineHeightCache = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float oneLineHeightCache = Float.NaN;

    /* JADX INFO: renamed from: n3.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MinLinesConstrainer.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000e\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ln3/d$a;", "", "<init>", "()V", "Ln3/d;", "minMaxUtil", "Ll6/u;", "layoutDirection", "Lx5/b4;", "paramStyle", "Ll6/e;", "density", "Lb6/m$b;", "fontFamilyResolver", "a", "(Ln3/d;Ll6/u;Lx5/b4;Ll6/e;Lb6/m$b;)Ln3/d;", "last", "Ln3/d;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a(d minMaxUtil, l6.u layoutDirection, TextStyle paramStyle, l6.e density, m.b fontFamilyResolver) {
            if (minMaxUtil != null && layoutDirection == minMaxUtil.getLayoutDirection() && kotlin.jvm.internal.s.e(c4.d(paramStyle, layoutDirection), minMaxUtil.getInputTextStyle()) && density.getDensity() == minMaxUtil.getDensity().getDensity() && fontFamilyResolver == minMaxUtil.getFontFamilyResolver()) {
                return minMaxUtil;
            }
            d dVar = d.f50894j;
            if (dVar != null && layoutDirection == dVar.getLayoutDirection() && kotlin.jvm.internal.s.e(c4.d(paramStyle, layoutDirection), dVar.getInputTextStyle()) && density.getDensity() == dVar.getDensity().getDensity() && fontFamilyResolver == dVar.getFontFamilyResolver()) {
                return dVar;
            }
            d dVar2 = new d(layoutDirection, c4.d(paramStyle, layoutDirection), l6.g.a(density.getDensity(), density.getFontScale()), fontFamilyResolver);
            d.f50894j = dVar2;
            return dVar2;
        }

        private Companion() {
        }
    }

    public d(l6.u uVar, TextStyle textStyle, l6.e eVar, m.b bVar) {
        this.layoutDirection = uVar;
        this.inputTextStyle = textStyle;
        this.density = eVar;
        this.fontFamilyResolver = bVar;
        this.resolvedStyle = c4.d(textStyle, uVar);
    }

    public final long c(long inConstraints, int minLines) {
        float f11 = this.oneLineHeightCache;
        float f12 = this.lineHeightCache;
        if (Float.isNaN(f11) || Float.isNaN(f12)) {
            String str = e.f50903a;
            TextStyle textStyle = this.resolvedStyle;
            long jB = l6.d.b(0, 0, 0, 0, 15, null);
            l6.e eVar = this.density;
            m.b bVar = this.fontFamilyResolver;
            v.Companion companion = i6.v.INSTANCE;
            float fB = x5.c0.a(str, textStyle, jB, eVar, bVar, (64 & 32) != 0 ? kotlin.collections.u.n() : null, (64 & 64) != 0 ? kotlin.collections.u.n() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : 1, (64 & 256) != 0 ? i6.v.INSTANCE.a() : companion.a()).b();
            float fB2 = x5.c0.a(e.f50904b, this.resolvedStyle, l6.d.b(0, 0, 0, 0, 15, null), this.density, this.fontFamilyResolver, (64 & 32) != 0 ? kotlin.collections.u.n() : null, (64 & 64) != 0 ? kotlin.collections.u.n() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : 2, (64 & 256) != 0 ? i6.v.INSTANCE.a() : companion.a()).b() - fB;
            this.oneLineHeightCache = fB;
            this.lineHeightCache = fB2;
            f12 = fB2;
            f11 = fB;
        }
        return l6.d.a(l6.c.n(inConstraints), l6.c.l(inConstraints), minLines != 1 ? f40.k.j(f40.k.f(Math.round(f11 + (f12 * (minLines - 1))), 0), l6.c.k(inConstraints)) : l6.c.m(inConstraints), l6.c.k(inConstraints));
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final l6.e getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final m.b getFontFamilyResolver() {
        return this.fontFamilyResolver;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextStyle getInputTextStyle() {
        return this.inputTextStyle;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final l6.u getLayoutDirection() {
        return this.layoutDirection;
    }
}
