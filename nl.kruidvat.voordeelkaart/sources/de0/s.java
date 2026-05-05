package de0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l6.u;
import v4.e4;
import v4.m3;
import v4.q3;
import v4.x0;

/* JADX INFO: compiled from: TooltipShape.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lde0/s;", "Lv4/e4;", "", "cornerShape", "arrowWidth", "arrowHeight", "arrowPositionX", "<init>", "(FFFF)V", "Lu4/k;", "size", "Ll6/u;", "layoutDirection", "Ll6/e;", "density", "Lv4/m3;", "a", "(JLl6/u;Ll6/e;)Lv4/m3;", "F", "b", "c", "d", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s implements e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float cornerShape;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float arrowWidth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float arrowHeight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float arrowPositionX;

    public s(float f11, float f12, float f13, float f14) {
        this.cornerShape = f11;
        this.arrowWidth = f12;
        this.arrowHeight = f13;
        this.arrowPositionX = f14;
    }

    @Override // v4.e4
    public m3 a(long size, u layoutDirection, l6.e density) {
        kotlin.jvm.internal.s.i(layoutDirection, "layoutDirection");
        kotlin.jvm.internal.s.i(density, "density");
        q3 q3VarA = x0.a();
        q3VarA.reset();
        q3VarA.a(this.cornerShape, 0.0f);
        q3VarA.d(this.arrowPositionX - this.arrowWidth, 0.0f);
        q3VarA.d(this.arrowPositionX, -this.arrowHeight);
        q3VarA.d(this.arrowPositionX + this.arrowWidth, 0.0f);
        int i11 = (int) (size >> 32);
        q3VarA.d(Float.intBitsToFloat(i11) - this.cornerShape, 0.0f);
        long jE = u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat(i11) - this.cornerShape)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
        float f11 = this.cornerShape;
        q3VarA.u(u4.h.c(jE, u4.k.d((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f11) << 32))), 270.0f, 90.0f, false);
        int i12 = (int) (size & 4294967295L);
        q3VarA.d(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12) - this.cornerShape);
        float fIntBitsToFloat = Float.intBitsToFloat(i11) - this.cornerShape;
        long jE2 = u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat(i12) - this.cornerShape)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
        float f12 = this.cornerShape;
        q3VarA.u(u4.h.c(jE2, u4.k.d((((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L))), 0.0f, 90.0f, false);
        q3VarA.d(this.cornerShape, Float.intBitsToFloat(i12));
        long jE3 = u4.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i12) - this.cornerShape)) & 4294967295L));
        float f13 = this.cornerShape;
        q3VarA.u(u4.h.c(jE3, u4.k.d((((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L))), 90.0f, 90.0f, false);
        q3VarA.d(0.0f, this.cornerShape);
        long jE4 = u4.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
        float f14 = this.cornerShape;
        q3VarA.u(u4.h.c(jE4, u4.k.d((((long) Float.floatToRawIntBits(f14)) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32))), 180.0f, 90.0f, false);
        q3VarA.close();
        return new m3.a(q3VarA);
    }
}
