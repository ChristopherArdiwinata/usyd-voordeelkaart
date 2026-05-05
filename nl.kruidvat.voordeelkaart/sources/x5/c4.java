package x5;

import com.adyen.threeds2.R;
import i6.l;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: TextStyle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lx5/b4;", "start", "stop", "", "fraction", "c", "(Lx5/b4;Lx5/b4;F)Lx5/b4;", "style", "Ll6/u;", "direction", "d", "(Lx5/b4;Ll6/u;)Lx5/b4;", "layoutDirection", "Li6/l;", "textDirection", "e", "(Ll6/u;I)I", "Lx5/i0;", "platformSpanStyle", "Lx5/h0;", "platformParagraphStyle", "Lx5/j0;", "b", "(Lx5/i0;Lx5/h0;)Lx5/j0;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c4 {

    /* JADX INFO: compiled from: TextStyle.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85823a;

        static {
            int[] iArr = new int[l6.u.values().length];
            try {
                iArr[l6.u.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l6.u.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f85823a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlatformTextStyle b(i0 i0Var, PlatformParagraphStyle platformParagraphStyle) {
        if (i0Var == null && platformParagraphStyle == null) {
            return null;
        }
        return d.a(i0Var, platformParagraphStyle);
    }

    public static final TextStyle c(TextStyle textStyle, TextStyle textStyle2, float f11) {
        return new TextStyle(i3.c(textStyle.getSpanStyle(), textStyle2.getSpanStyle(), f11), e0.b(textStyle.getParagraphStyle(), textStyle2.getParagraphStyle(), f11));
    }

    public static final TextStyle d(TextStyle textStyle, l6.u uVar) {
        return new TextStyle(i3.h(textStyle.y()), e0.e(textStyle.v(), uVar), textStyle.getPlatformStyle());
    }

    public static final int e(l6.u uVar, int i11) {
        l.Companion companion = i6.l.INSTANCE;
        if (i6.l.j(i11, companion.a())) {
            int i12 = a.f85823a[uVar.ordinal()];
            if (i12 == 1) {
                return companion.b();
            }
            if (i12 == 2) {
                return companion.c();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!i6.l.j(i11, companion.f())) {
            return i11;
        }
        int i13 = a.f85823a[uVar.ordinal()];
        if (i13 == 1) {
            return companion.d();
        }
        if (i13 == 2) {
            return companion.e();
        }
        throw new NoWhenBranchMatchedException();
    }
}
