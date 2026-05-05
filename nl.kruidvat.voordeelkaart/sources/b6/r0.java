package b6;

import android.graphics.Typeface;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlatformTypefaces.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0010\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lb6/r0;", "Lb6/p0;", "<init>", "()V", "", "familyName", "Lb6/e0;", "weight", "Lb6/z;", "style", "Landroid/graphics/Typeface;", "d", "(Ljava/lang/String;Lb6/e0;I)Landroid/graphics/Typeface;", "genericFontFamily", "fontWeight", "fontStyle", "c", "a", "(Lb6/e0;I)Landroid/graphics/Typeface;", "Lb6/i0;", "name", "b", "(Lb6/i0;Lb6/e0;I)Landroid/graphics/Typeface;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class r0 implements p0 {
    private final Typeface c(String genericFontFamily, FontWeight fontWeight, int fontStyle) {
        if (z.f(fontStyle, z.INSTANCE.b()) && kotlin.jvm.internal.s.e(fontWeight, FontWeight.INSTANCE.f()) && (genericFontFamily == null || genericFontFamily.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iC = f.c(fontWeight, fontStyle);
        return (genericFontFamily == null || genericFontFamily.length() == 0) ? Typeface.defaultFromStyle(iC) : Typeface.create(genericFontFamily, iC);
    }

    private final Typeface d(String familyName, FontWeight weight, int style) {
        if (familyName.length() == 0) {
            return null;
        }
        Typeface typefaceC = c(familyName, weight, style);
        if (kotlin.jvm.internal.s.e(typefaceC, Typeface.create(Typeface.DEFAULT, f.c(weight, style))) || kotlin.jvm.internal.s.e(typefaceC, c(null, weight, style))) {
            return null;
        }
        return typefaceC;
    }

    @Override // b6.p0
    public Typeface a(FontWeight fontWeight, int fontStyle) {
        return c(null, fontWeight, fontStyle);
    }

    @Override // b6.p0
    public Typeface b(i0 name, FontWeight fontWeight, int fontStyle) {
        Typeface typefaceD = d(s0.b(name.getName(), fontWeight), fontWeight, fontStyle);
        return typefaceD == null ? c(name.getName(), fontWeight, fontStyle) : typefaceD;
    }
}
