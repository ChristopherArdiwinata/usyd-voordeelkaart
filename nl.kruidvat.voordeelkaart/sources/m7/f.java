package m7;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: PrecomputedTextCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements Spannable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f49507d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Spannable f49508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f49509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PrecomputedText f49510c;

    public a a() {
        return this.f49509b;
    }

    public PrecomputedText b() {
        Spannable spannable = this.f49508a;
        if (c.a(spannable)) {
            return d.a(spannable);
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i11) {
        return this.f49508a.charAt(i11);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f49508a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f49508a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f49508a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i11, int i12, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.f49510c.getSpans(i11, i12, cls) : (T[]) this.f49508a.getSpans(i11, i12, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f49508a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i11, int i12, Class cls) {
        return this.f49508a.nextSpanTransition(i11, i12, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f49510c.removeSpan(obj);
        } else {
            this.f49508a.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i11, int i12, int i13) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f49510c.setSpan(obj, i11, i12, i13);
        } else {
            this.f49508a.setSpan(obj, i11, i12, i13);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i11, int i12) {
        return this.f49508a.subSequence(i11, i12);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f49508a.toString();
    }

    /* JADX INFO: compiled from: PrecomputedTextCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextPaint f49511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f49512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f49513c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f49514d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f49515e;

        /* JADX INFO: renamed from: m7.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PrecomputedTextCompat.java */
        public static class C0734a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final TextPaint f49516a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f49518c = 1;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f49519d = 1;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f49517b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public C0734a(TextPaint textPaint) {
                this.f49516a = textPaint;
            }

            public a a() {
                return new a(this.f49516a, this.f49517b, this.f49518c, this.f49519d);
            }

            public C0734a b(int i11) {
                this.f49518c = i11;
                return this;
            }

            public C0734a c(int i11) {
                this.f49519d = i11;
                return this;
            }

            public C0734a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f49517b = textDirectionHeuristic;
                return this;
            }
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i11, int i12) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f49515e = e.a(textPaint).setBreakStrategy(i11).setHyphenationFrequency(i12).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f49515e = null;
            }
            this.f49511a = textPaint;
            this.f49512b = textDirectionHeuristic;
            this.f49513c = i11;
            this.f49514d = i12;
        }

        public boolean a(a aVar) {
            if (this.f49513c == aVar.b() && this.f49514d == aVar.c() && this.f49511a.getTextSize() == aVar.e().getTextSize() && this.f49511a.getTextScaleX() == aVar.e().getTextScaleX() && this.f49511a.getTextSkewX() == aVar.e().getTextSkewX() && this.f49511a.getLetterSpacing() == aVar.e().getLetterSpacing() && TextUtils.equals(this.f49511a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) && this.f49511a.getFlags() == aVar.e().getFlags() && this.f49511a.getTextLocales().equals(aVar.e().getTextLocales())) {
                return this.f49511a.getTypeface() == null ? aVar.e().getTypeface() == null : this.f49511a.getTypeface().equals(aVar.e().getTypeface());
            }
            return false;
        }

        public int b() {
            return this.f49513c;
        }

        public int c() {
            return this.f49514d;
        }

        public TextDirectionHeuristic d() {
            return this.f49512b;
        }

        public TextPaint e() {
            return this.f49511a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f49512b == aVar.d();
        }

        public int hashCode() {
            return n7.b.b(Float.valueOf(this.f49511a.getTextSize()), Float.valueOf(this.f49511a.getTextScaleX()), Float.valueOf(this.f49511a.getTextSkewX()), Float.valueOf(this.f49511a.getLetterSpacing()), Integer.valueOf(this.f49511a.getFlags()), this.f49511a.getTextLocales(), this.f49511a.getTypeface(), Boolean.valueOf(this.f49511a.isElegantTextHeight()), this.f49512b, Integer.valueOf(this.f49513c), Integer.valueOf(this.f49514d));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f49511a.getTextSize());
            sb2.append(", textScaleX=" + this.f49511a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f49511a.getTextSkewX());
            int i11 = Build.VERSION.SDK_INT;
            sb2.append(", letterSpacing=" + this.f49511a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f49511a.isElegantTextHeight());
            sb2.append(", textLocale=" + this.f49511a.getTextLocales());
            sb2.append(", typeface=" + this.f49511a.getTypeface());
            if (i11 >= 26) {
                sb2.append(", variationSettings=" + this.f49511a.getFontVariationSettings());
            }
            sb2.append(", textDir=" + this.f49512b);
            sb2.append(", breakStrategy=" + this.f49513c);
            sb2.append(", hyphenationFrequency=" + this.f49514d);
            sb2.append("}");
            return sb2.toString();
        }

        public a(PrecomputedText.Params params) {
            this.f49511a = params.getTextPaint();
            this.f49512b = params.getTextDirection();
            this.f49513c = params.getBreakStrategy();
            this.f49514d = params.getHyphenationFrequency();
            this.f49515e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
