package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class StaticLayoutBuilderCompat {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f17838o = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f17839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextPaint f17840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17841c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17843e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f17850l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private t f17852n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17842d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Layout.Alignment f17844f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17845g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f17846h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f17847i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f17848j = f17838o;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f17849k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextUtils.TruncateAt f17851m = null;

    public static class StaticLayoutBuilderCompatException extends Exception {
    }

    private StaticLayoutBuilderCompat(CharSequence charSequence, TextPaint textPaint, int i11) {
        this.f17839a = charSequence;
        this.f17840b = textPaint;
        this.f17841c = i11;
        this.f17843e = charSequence.length();
    }

    @NonNull
    public static StaticLayoutBuilderCompat b(@NonNull CharSequence charSequence, @NonNull TextPaint textPaint, int i11) {
        return new StaticLayoutBuilderCompat(charSequence, textPaint, i11);
    }

    @NonNull
    public StaticLayout a() throws StaticLayoutBuilderCompatException {
        if (this.f17839a == null) {
            this.f17839a = "";
        }
        int iMax = Math.max(0, this.f17841c);
        CharSequence charSequenceEllipsize = this.f17839a;
        if (this.f17845g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f17840b, iMax, this.f17851m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f17843e);
        this.f17843e = iMin;
        if (this.f17850l && this.f17845g == 1) {
            this.f17844f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f17842d, iMin, this.f17840b, iMax);
        builderObtain.setAlignment(this.f17844f);
        builderObtain.setIncludePad(this.f17849k);
        builderObtain.setTextDirection(this.f17850l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f17851m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f17845g);
        float f11 = this.f17846h;
        if (f11 != 0.0f || this.f17847i != 1.0f) {
            builderObtain.setLineSpacing(f11, this.f17847i);
        }
        if (this.f17845g > 1) {
            builderObtain.setHyphenationFrequency(this.f17848j);
        }
        t tVar = this.f17852n;
        if (tVar != null) {
            tVar.a(builderObtain);
        }
        return builderObtain.build();
    }

    @NonNull
    public StaticLayoutBuilderCompat c(@NonNull Layout.Alignment alignment) {
        this.f17844f = alignment;
        return this;
    }

    @NonNull
    public StaticLayoutBuilderCompat d(TextUtils.TruncateAt truncateAt) {
        this.f17851m = truncateAt;
        return this;
    }

    @NonNull
    public StaticLayoutBuilderCompat e(int i11) {
        this.f17848j = i11;
        return this;
    }

    @NonNull
    public StaticLayoutBuilderCompat f(boolean z11) {
        this.f17849k = z11;
        return this;
    }

    @NonNull
    public StaticLayoutBuilderCompat g(boolean z11) {
        this.f17850l = z11;
        return this;
    }

    @NonNull
    public StaticLayoutBuilderCompat h(float f11, float f12) {
        this.f17846h = f11;
        this.f17847i = f12;
        return this;
    }

    @NonNull
    public StaticLayoutBuilderCompat i(int i11) {
        this.f17845g = i11;
        return this;
    }

    @NonNull
    public StaticLayoutBuilderCompat j(t tVar) {
        this.f17852n = tVar;
        return this;
    }
}
