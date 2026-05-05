package kotlin;

import b6.FontWeight;
import b6.m;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l6.x;
import x5.TextStyle;

/* JADX INFO: renamed from: p3.o5, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: Typography.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u0001Bq\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011B\u0095\u0001\b\u0016\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b*\u0010\"R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b,\u0010\"R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\"R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010 \u001a\u0004\b0\u0010\"R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010 \u001a\u0004\b2\u0010\"R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010 \u001a\u0004\b\u001f\u0010\"R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010 \u001a\u0004\b#\u0010\"R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010 \u001a\u0004\b6\u0010\"R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010 \u001a\u0004\b8\u0010\"¨\u00069"}, d2 = {"Lp3/o5;", "", "Lx5/b4;", "h1", "h2", "h3", "h4", "h5", "h6", "subtitle1", "subtitle2", "body1", "body2", "button", "caption", "overline", "<init>", "(Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;)V", "Lb6/m;", "defaultFontFamily", "(Lb6/m;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;Lx5/b4;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lx5/b4;", "getH1", "()Lx5/b4;", "b", "getH2", "c", "getH3", "d", "getH4", "e", "getH5", "f", "getH6", "g", "getSubtitle1", "h", "getSubtitle2", "i", "getBody1", "j", "k", "l", "getCaption", "m", "getOverline", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class Typography {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle h1;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle h2;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle h3;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle h4;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle h5;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle h6;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle subtitle1;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle subtitle2;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle body1;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle body2;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle button;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle caption;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final TextStyle overline;

    public Typography(TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13) {
        this.h1 = textStyle;
        this.h2 = textStyle2;
        this.h3 = textStyle3;
        this.h4 = textStyle4;
        this.h5 = textStyle5;
        this.h6 = textStyle6;
        this.subtitle1 = textStyle7;
        this.subtitle2 = textStyle8;
        this.body1 = textStyle9;
        this.body2 = textStyle10;
        this.button = textStyle11;
        this.caption = textStyle12;
        this.overline = textStyle13;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextStyle getBody2() {
        return this.body2;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextStyle getButton() {
        return this.button;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Typography)) {
            return false;
        }
        Typography typography = (Typography) other;
        return s.e(this.h1, typography.h1) && s.e(this.h2, typography.h2) && s.e(this.h3, typography.h3) && s.e(this.h4, typography.h4) && s.e(this.h5, typography.h5) && s.e(this.h6, typography.h6) && s.e(this.subtitle1, typography.subtitle1) && s.e(this.subtitle2, typography.subtitle2) && s.e(this.body1, typography.body1) && s.e(this.body2, typography.body2) && s.e(this.button, typography.button) && s.e(this.caption, typography.caption) && s.e(this.overline, typography.overline);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.h1.hashCode() * 31) + this.h2.hashCode()) * 31) + this.h3.hashCode()) * 31) + this.h4.hashCode()) * 31) + this.h5.hashCode()) * 31) + this.h6.hashCode()) * 31) + this.subtitle1.hashCode()) * 31) + this.subtitle2.hashCode()) * 31) + this.body1.hashCode()) * 31) + this.body2.hashCode()) * 31) + this.button.hashCode()) * 31) + this.caption.hashCode()) * 31) + this.overline.hashCode();
    }

    public String toString() {
        return "Typography(h1=" + this.h1 + ", h2=" + this.h2 + ", h3=" + this.h3 + ", h4=" + this.h4 + ", h5=" + this.h5 + ", h6=" + this.h6 + ", subtitle1=" + this.subtitle1 + ", subtitle2=" + this.subtitle2 + ", body1=" + this.body1 + ", body2=" + this.body2 + ", button=" + this.button + ", caption=" + this.caption + ", overline=" + this.overline + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Typography(m mVar, TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        TextStyle textStyleC;
        TextStyle textStyleC2;
        TextStyle textStyleC3;
        TextStyle textStyleC4;
        TextStyle textStyleC5;
        TextStyle textStyleC6;
        TextStyle textStyleC7;
        TextStyle textStyleC8;
        TextStyle textStyleC9;
        TextStyle textStyleC10;
        TextStyle textStyleC11;
        TextStyle textStyleC12;
        TextStyle textStyleC13;
        m mVarA = (i11 & 1) != 0 ? m.INSTANCE.a() : mVar;
        if ((i11 & 2) != 0) {
            textStyleC = TextStyle.c(C2746q5.d(), 0L, x.g(96), FontWeight.INSTANCE.d(), null, null, null, null, x.e(-1.5d), null, null, null, 0L, null, null, null, 0, 0, x.g(R.styleable.AppCompatTheme_toolbarNavigationButtonStyle), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC = textStyle;
        }
        if ((i11 & 4) != 0) {
            textStyleC2 = TextStyle.c(C2746q5.d(), 0L, x.g(60), FontWeight.INSTANCE.d(), null, null, null, null, x.e(-0.5d), null, null, null, 0L, null, null, null, 0, 0, x.g(72), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC2 = textStyle2;
        }
        if ((i11 & 8) != 0) {
            textStyleC3 = TextStyle.c(C2746q5.d(), 0L, x.g(48), FontWeight.INSTANCE.f(), null, null, null, null, x.g(0), null, null, null, 0L, null, null, null, 0, 0, x.g(56), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC3 = textStyle3;
        }
        if ((i11 & 16) != 0) {
            textStyleC4 = TextStyle.c(C2746q5.d(), 0L, x.g(34), FontWeight.INSTANCE.f(), null, null, null, null, x.e(0.25d), null, null, null, 0L, null, null, null, 0, 0, x.g(36), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC4 = textStyle4;
        }
        if ((i11 & 32) != 0) {
            textStyleC5 = TextStyle.c(C2746q5.d(), 0L, x.g(24), FontWeight.INSTANCE.f(), null, null, null, null, x.g(0), null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC5 = textStyle5;
        }
        if ((i11 & 64) != 0) {
            textStyleC6 = TextStyle.c(C2746q5.d(), 0L, x.g(20), FontWeight.INSTANCE.e(), null, null, null, null, x.e(0.15d), null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC6 = textStyle6;
        }
        if ((i11 & 128) != 0) {
            textStyleC7 = TextStyle.c(C2746q5.d(), 0L, x.g(16), FontWeight.INSTANCE.f(), null, null, null, null, x.e(0.15d), null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC7 = textStyle7;
        }
        if ((i11 & 256) != 0) {
            textStyleC8 = TextStyle.c(C2746q5.d(), 0L, x.g(14), FontWeight.INSTANCE.e(), null, null, null, null, x.e(0.1d), null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC8 = textStyle8;
        }
        if ((i11 & 512) != 0) {
            textStyleC9 = TextStyle.c(C2746q5.d(), 0L, x.g(16), FontWeight.INSTANCE.f(), null, null, null, null, x.e(0.5d), null, null, null, 0L, null, null, null, 0, 0, x.g(24), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC9 = textStyle9;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            textStyleC10 = TextStyle.c(C2746q5.d(), 0L, x.g(14), FontWeight.INSTANCE.f(), null, null, null, null, x.e(0.25d), null, null, null, 0L, null, null, null, 0, 0, x.g(20), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC10 = textStyle10;
        }
        if ((i11 & 2048) != 0) {
            textStyleC11 = TextStyle.c(C2746q5.d(), 0L, x.g(14), FontWeight.INSTANCE.e(), null, null, null, null, x.e(1.25d), null, null, null, 0L, null, null, null, 0, 0, x.g(16), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC11 = textStyle11;
        }
        if ((i11 & 4096) != 0) {
            textStyleC12 = TextStyle.c(C2746q5.d(), 0L, x.g(12), FontWeight.INSTANCE.f(), null, null, null, null, x.e(0.4d), null, null, null, 0L, null, null, null, 0, 0, x.g(16), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC12 = textStyle12;
        }
        if ((i11 & 8192) != 0) {
            textStyleC13 = TextStyle.c(C2746q5.d(), 0L, x.g(10), FontWeight.INSTANCE.f(), null, null, null, null, x.e(1.5d), null, null, null, 0L, null, null, null, 0, 0, x.g(16), null, null, null, 0, 0, null, 16646009, null);
        } else {
            textStyleC13 = textStyle13;
        }
        this(mVarA, textStyleC, textStyleC2, textStyleC3, textStyleC4, textStyleC5, textStyleC6, textStyleC7, textStyleC8, textStyleC9, textStyleC10, textStyleC11, textStyleC12, textStyleC13);
    }

    public Typography(m mVar, TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13) {
        this(C2746q5.f(textStyle, mVar), C2746q5.f(textStyle2, mVar), C2746q5.f(textStyle3, mVar), C2746q5.f(textStyle4, mVar), C2746q5.f(textStyle5, mVar), C2746q5.f(textStyle6, mVar), C2746q5.f(textStyle7, mVar), C2746q5.f(textStyle8, mVar), C2746q5.f(textStyle9, mVar), C2746q5.f(textStyle10, mVar), C2746q5.f(textStyle11, mVar), C2746q5.f(textStyle12, mVar), C2746q5.f(textStyle13, mVar));
    }
}
