package x5;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Savers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lx5/h;", "", "<init>", "(Ljava/lang/String;I)V", "Paragraph", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.F, "VerbatimTts", "Url", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.L, "Clickable", "String", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class h {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ h[] $VALUES;
    public static final h Paragraph = new h("Paragraph", 0);
    public static final h Span = new h(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.F, 1);
    public static final h VerbatimTts = new h("VerbatimTts", 2);
    public static final h Url = new h("Url", 3);
    public static final h Link = new h(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.L, 4);
    public static final h Clickable = new h("Clickable", 5);
    public static final h String = new h("String", 6);

    static {
        h[] hVarArrA = a();
        $VALUES = hVarArrA;
        $ENTRIES = r30.b.a(hVarArrA);
    }

    private h(String str, int i11) {
    }

    private static final /* synthetic */ h[] a() {
        return new h[]{Paragraph, Span, VerbatimTts, Url, Link, Clickable, String};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }
}
