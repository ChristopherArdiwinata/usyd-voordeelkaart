package androidx.compose.ui.platform;

import android.os.Parcel;
import android.util.Base64;
import b6.FontWeight;
import b6.a0;
import b6.z;
import com.adyen.threeds2.R;
import i6.TextGeometricTransform;
import kotlin.Metadata;
import l6.w;
import l6.y;
import v4.Shadow;
import v4.r1;
import x5.SpanStyle;

/* JADX INFO: compiled from: AndroidClipboardManager.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001bJ\u0015\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u0010\u001bJ\u0015\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u0010\"J\u0015\u0010;\u001a\u00020\u00042\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010\u0010J\u0015\u0010=\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u0006¢\u0006\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010@¨\u0006B"}, d2 = {"Landroidx/compose/ui/platform/k1;", "", "<init>", "()V", "Ll30/j0;", "q", "", "p", "()Ljava/lang/String;", "Lx5/g3;", "spanStyle", "i", "(Lx5/g3;)V", "Lv4/r1;", "color", "m", "(J)V", "Ll6/w;", "textUnit", "j", "Lb6/e0;", "fontWeight", "d", "(Lb6/e0;)V", "Lb6/z;", "fontStyle", "o", "(I)V", "Lb6/a0;", "fontSynthesis", "l", "Li6/a;", "baselineShift", "k", "(F)V", "Li6/q;", "textGeometricTransform", "f", "(Li6/q;)V", "Li6/k;", "textDecoration", "e", "(Li6/k;)V", "Lv4/c4;", "shadow", "h", "(Lv4/c4;)V", "", "byte", "a", "(B)V", "", "int", "c", "", "float", "b", "Ll30/e0;", "uLong", "n", "string", "g", "(Ljava/lang/String;)V", "Landroid/os/Parcel;", "Landroid/os/Parcel;", "parcel", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Parcel parcel = Parcel.obtain();

    public final void a(byte b11) {
        this.parcel.writeByte(b11);
    }

    public final void b(float f11) {
        this.parcel.writeFloat(f11);
    }

    public final void c(int i11) {
        this.parcel.writeInt(i11);
    }

    public final void d(FontWeight fontWeight) {
        c(fontWeight.q());
    }

    public final void e(i6.k textDecoration) {
        c(textDecoration.getMask());
    }

    public final void f(TextGeometricTransform textGeometricTransform) {
        b(textGeometricTransform.getScaleX());
        b(textGeometricTransform.getSkewX());
    }

    public final void g(String string) {
        this.parcel.writeString(string);
    }

    public final void h(Shadow shadow) {
        m(shadow.getColor());
        b(Float.intBitsToFloat((int) (shadow.getOffset() >> 32)));
        b(Float.intBitsToFloat((int) (shadow.getOffset() & 4294967295L)));
        b(shadow.getBlurRadius());
    }

    public final void i(SpanStyle spanStyle) {
        long jG = spanStyle.g();
        r1.Companion companion = v4.r1.INSTANCE;
        if (!v4.r1.p(jG, companion.h())) {
            a((byte) 1);
            m(spanStyle.g());
        }
        long fontSize = spanStyle.getFontSize();
        w.Companion companion2 = l6.w.INSTANCE;
        if (!l6.w.e(fontSize, companion2.a())) {
            a((byte) 2);
            j(spanStyle.getFontSize());
        }
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight != null) {
            a((byte) 3);
            d(fontWeight);
        }
        b6.z fontStyle = spanStyle.getFontStyle();
        if (fontStyle != null) {
            int value = fontStyle.getValue();
            a((byte) 4);
            o(value);
        }
        b6.a0 fontSynthesis = spanStyle.getFontSynthesis();
        if (fontSynthesis != null) {
            int value2 = fontSynthesis.getValue();
            a((byte) 5);
            l(value2);
        }
        String fontFeatureSettings = spanStyle.getFontFeatureSettings();
        if (fontFeatureSettings != null) {
            a((byte) 6);
            g(fontFeatureSettings);
        }
        if (!l6.w.e(spanStyle.getLetterSpacing(), companion2.a())) {
            a((byte) 7);
            j(spanStyle.getLetterSpacing());
        }
        i6.a baselineShift = spanStyle.getBaselineShift();
        if (baselineShift != null) {
            float multiplier = baselineShift.getMultiplier();
            a((byte) 8);
            k(multiplier);
        }
        TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform != null) {
            a((byte) 9);
            f(textGeometricTransform);
        }
        if (!v4.r1.p(spanStyle.getBackground(), companion.h())) {
            a((byte) 10);
            m(spanStyle.getBackground());
        }
        i6.k textDecoration = spanStyle.getTextDecoration();
        if (textDecoration != null) {
            a((byte) 11);
            e(textDecoration);
        }
        Shadow shadow = spanStyle.getShadow();
        if (shadow != null) {
            a((byte) 12);
            h(shadow);
        }
    }

    public final void j(long textUnit) {
        long jG = l6.w.g(textUnit);
        y.Companion companion = l6.y.INSTANCE;
        byte b11 = 0;
        if (!l6.y.g(jG, companion.c())) {
            if (l6.y.g(jG, companion.b())) {
                b11 = 1;
            } else if (l6.y.g(jG, companion.a())) {
                b11 = 2;
            }
        }
        a(b11);
        if (l6.y.g(l6.w.g(textUnit), companion.c())) {
            return;
        }
        b(l6.w.h(textUnit));
    }

    public final void k(float baselineShift) {
        b(baselineShift);
    }

    public final void l(int fontSynthesis) {
        a0.Companion companion = b6.a0.INSTANCE;
        byte b11 = 0;
        if (!b6.a0.h(fontSynthesis, companion.b())) {
            if (b6.a0.h(fontSynthesis, companion.a())) {
                b11 = 1;
            } else if (b6.a0.h(fontSynthesis, companion.d())) {
                b11 = 2;
            } else if (b6.a0.h(fontSynthesis, companion.c())) {
                b11 = 3;
            }
        }
        a(b11);
    }

    public final void m(long color) {
        n(l30.e0.b(v4.i0.b(color)));
    }

    public final void n(long uLong) {
        this.parcel.writeLong(uLong);
    }

    public final void o(int fontStyle) {
        z.Companion companion = b6.z.INSTANCE;
        byte b11 = 0;
        if (!b6.z.f(fontStyle, companion.b()) && b6.z.f(fontStyle, companion.a())) {
            b11 = 1;
        }
        a(b11);
    }

    public final String p() {
        return Base64.encodeToString(this.parcel.marshall(), 0);
    }

    public final void q() {
        this.parcel.recycle();
        this.parcel = Parcel.obtain();
    }
}
