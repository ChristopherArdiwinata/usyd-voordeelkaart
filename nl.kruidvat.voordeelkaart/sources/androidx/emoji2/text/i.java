package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: EmojiSpan.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final o f6878b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint.FontMetricsInt f6877a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short f6879c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private short f6880d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6881e = 1.0f;

    i(@NonNull o oVar) {
        n7.g.h(oVar, "rasterizer cannot be null");
        this.f6878b = oVar;
    }

    @NonNull
    public final o a() {
        return this.f6878b;
    }

    final int b() {
        return this.f6879c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i11, int i12, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f6877a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f6877a;
        this.f6881e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f6878b.e();
        this.f6880d = (short) (this.f6878b.e() * this.f6881e);
        short sI = (short) (this.f6878b.i() * this.f6881e);
        this.f6879c = sI;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f6877a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sI;
    }
}
