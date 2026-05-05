package f6;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import b6.FontWeight;
import b6.a0;
import b6.z;
import com.adyen.threeds2.R;
import i6.LineHeightStyle;
import i6.TextIndent;
import java.util.List;
import kotlin.Metadata;
import x5.Placeholder;
import x5.PlatformParagraphStyle;
import x5.PlatformTextStyle;
import x5.TextStyle;
import x5.e;

/* JADX INFO: compiled from: AndroidParagraphHelper.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000[\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\b\u0004*\u0001\u001c\u001a\u0089\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u00062\u0006\u0010\r\u001a\u00020\f2&\u0010\u0014\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0015*\u00020\u0004H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001d¨\u0006\u001f"}, d2 = {"", "text", "", "contextFontSize", "Lx5/b4;", "contextTextStyle", "", "Lx5/e$d;", "Lx5/e$a;", "annotations", "Lx5/f0;", "placeholders", "Ll6/e;", "density", "Lkotlin/Function4;", "Lb6/m;", "Lb6/e0;", "Lb6/z;", "Lb6/a0;", "Landroid/graphics/Typeface;", "resolveTypeface", "", "useEmojiCompat", "", "a", "(Ljava/lang/String;FLx5/b4;Ljava/util/List;Ljava/util/List;Ll6/e;Lz30/r;Z)Ljava/lang/CharSequence;", "b", "(Lx5/b4;)Z", "f6/c$a", "Lf6/c$a;", "NoopSpan", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f27390a = new a();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.emoji2.text.e] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    public static final CharSequence a(String str, float f11, TextStyle textStyle, List<? extends e.Range<? extends e.a>> list, List<e.Range<Placeholder>> list2, l6.e eVar, z30.r<? super b6.m, ? super FontWeight, ? super z, ? super a0, ? extends Typeface> rVar, boolean z11) {
        String str2;
        CharSequence charSequenceU;
        float f12;
        l6.e eVar2;
        PlatformParagraphStyle paragraphSyle;
        if (z11 && androidx.emoji2.text.e.k()) {
            PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
            x5.k kVarD = (platformStyle == null || (paragraphSyle = platformStyle.getParagraphSyle()) == null) ? null : x5.k.d(paragraphSyle.getEmojiSupportMatch());
            str2 = str;
            charSequenceU = androidx.emoji2.text.e.c().u(str2, 0, str.length(), Integer.MAX_VALUE, kVarD == null ? 0 : x5.k.g(kVarD.getValue(), x5.k.INSTANCE.a()));
            kotlin.jvm.internal.s.f(charSequenceU);
        } else {
            str2 = str;
            charSequenceU = str2;
        }
        if (list.isEmpty() && list2.isEmpty() && kotlin.jvm.internal.s.e(textStyle.D(), TextIndent.INSTANCE.a()) && l6.w.f(textStyle.s()) == 0) {
            return charSequenceU;
        }
        Spannable spannableString = charSequenceU instanceof Spannable ? (Spannable) charSequenceU : new SpannableString(charSequenceU);
        if (kotlin.jvm.internal.s.e(textStyle.A(), i6.k.INSTANCE.d())) {
            g6.d.y(spannableString, f27390a, 0, str2.length());
        }
        if (b(textStyle) && textStyle.t() == null) {
            g6.d.v(spannableString, textStyle.s(), f11, eVar);
            f12 = f11;
            eVar2 = eVar;
        } else {
            LineHeightStyle lineHeightStyleT = textStyle.t();
            if (lineHeightStyleT == null) {
                lineHeightStyleT = LineHeightStyle.INSTANCE.a();
            }
            f12 = f11;
            eVar2 = eVar;
            g6.d.u(spannableString, textStyle.s(), f12, eVar2, lineHeightStyleT);
        }
        g6.d.C(spannableString, textStyle.D(), f12, eVar2);
        g6.d.A(spannableString, textStyle, list, eVar2, rVar);
        g6.d.m(spannableString, list, f12, eVar2, textStyle.D());
        g6.b.d(spannableString, list2, eVar2);
        return spannableString;
    }

    public static final boolean b(TextStyle textStyle) {
        PlatformParagraphStyle paragraphSyle;
        PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
        if (platformStyle == null || (paragraphSyle = platformStyle.getParagraphSyle()) == null) {
            return false;
        }
        return paragraphSyle.getIncludeFontPadding();
    }

    /* JADX INFO: compiled from: AndroidParagraphHelper.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"f6/c$a", "Landroid/text/style/CharacterStyle;", "Landroid/text/TextPaint;", "p0", "Ll30/j0;", "updateDrawState", "(Landroid/text/TextPaint;)V", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends CharacterStyle {
        a() {
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint p02) {
        }
    }
}
