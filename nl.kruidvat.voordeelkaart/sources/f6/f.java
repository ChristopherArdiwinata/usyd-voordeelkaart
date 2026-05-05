package f6;

import b6.m;
import com.adyen.threeds2.R;
import e6.LocaleList;
import i6.l;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import x5.Placeholder;
import x5.PlatformParagraphStyle;
import x5.PlatformTextStyle;
import x5.TextStyle;
import x5.a0;
import x5.e;

/* JADX INFO: compiled from: AndroidParagraphIntrinsics.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aY\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\f0\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u001b\u001a\u00020\u0018*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Li6/l;", "textDirection", "Le6/e;", "localeList", "", "d", "(ILe6/e;)I", "", "text", "Lx5/b4;", "style", "", "Lx5/e$d;", "Lx5/e$a;", "annotations", "Lx5/f0;", "placeholders", "Ll6/e;", "density", "Lb6/m$b;", "fontFamilyResolver", "Lx5/a0;", "a", "(Ljava/lang/String;Lx5/b4;Ljava/util/List;Ljava/util/List;Ll6/e;Lb6/m$b;)Lx5/a0;", "", "c", "(Lx5/b4;)Z", "hasEmojiCompat", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    public static final a0 a(String str, TextStyle textStyle, List<? extends e.Range<? extends e.a>> list, List<e.Range<Placeholder>> list2, l6.e eVar, m.b bVar) {
        return new e(str, textStyle, list, list2, bVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(TextStyle textStyle) {
        PlatformParagraphStyle paragraphSyle;
        PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
        return !(((platformStyle == null || (paragraphSyle = platformStyle.getParagraphSyle()) == null) ? null : x5.k.d(paragraphSyle.getEmojiSupportMatch())) == null ? false : x5.k.g(r1.getValue(), x5.k.INSTANCE.c()));
    }

    public static final int d(int i11, LocaleList localeList) {
        Locale platformLocale;
        l.Companion companion = i6.l.INSTANCE;
        if (i6.l.j(i11, companion.b())) {
            return 2;
        }
        if (i6.l.j(i11, companion.c())) {
            return 3;
        }
        if (i6.l.j(i11, companion.d())) {
            return 0;
        }
        if (i6.l.j(i11, companion.e())) {
            return 1;
        }
        if (!i6.l.j(i11, companion.a()) && !i6.l.j(i11, companion.f())) {
            throw new IllegalStateException("Invalid TextDirection.");
        }
        if (localeList == null || (platformLocale = localeList.d(0).getPlatformLocale()) == null) {
            platformLocale = Locale.getDefault();
        }
        int iA = m7.i.a(platformLocale);
        return (iA == 0 || iA != 1) ? 2 : 3;
    }
}
