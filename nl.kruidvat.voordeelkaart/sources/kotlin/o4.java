package kotlin;

import b6.m;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import i6.v;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import kotlin.collections.u;
import l6.d;
import l6.e;
import l6.s;
import u4.g;
import u4.h;
import u4.k;
import x5.TextLayoutResult;
import x5.TextStyle;
import x5.c0;
import x5.x;
import x60.r;
import z30.a;

/* JADX INFO: compiled from: TextFieldDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a;\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\"\u001a\u0010\u001a\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lx5/b4;", "style", "Ll6/e;", "density", "Lb6/m$b;", "fontFamilyResolver", "", "text", "", "maxLines", "Ll6/s;", "a", "(Lx5/b4;Ll6/e;Lb6/m$b;Ljava/lang/String;I)J", "Lx5/s3;", "layoutResult", "Ll5/a0;", "layoutCoordinates", "focusOffset", "Lkotlin/Function0;", "sizeForDefaultText", "Lu4/g;", "c", "(Lx5/s3;Ll5/a0;ILz30/a;)Lu4/g;", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "EmptyTextReplacement", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f11913a = r.L(i.f21753n, 10);

    public static final long a(TextStyle textStyle, e eVar, m.b bVar, String str, int i11) {
        x xVarA = c0.a(str, textStyle, d.b(0, 0, 0, 0, 15, null), eVar, bVar, (64 & 32) != 0 ? u.n() : u.n(), (64 & 64) != 0 ? u.n() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : i11, (64 & 256) != 0 ? v.INSTANCE.a() : v.INSTANCE.a());
        return s.c((((long) f4.a(xVarA.d())) << 32) | (((long) f4.a(xVarA.b())) & 4294967295L));
    }

    public static /* synthetic */ long b(TextStyle textStyle, e eVar, m.b bVar, String str, int i11, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            str = f11913a;
        }
        if ((i12 & 16) != 0) {
            i11 = 1;
        }
        return a(textStyle, eVar, bVar, str, i11);
    }

    public static final g c(TextLayoutResult textLayoutResult, InterfaceC2371a0 interfaceC2371a0, int i11, a<s> aVar) {
        g gVarD = i11 < textLayoutResult.getLayoutInput().getText().length() ? textLayoutResult.d(i11) : i11 != 0 ? textLayoutResult.d(i11 - 1) : new g(0.0f, 0.0f, 1.0f, (int) (aVar.invoke().getPackedValue() & 4294967295L));
        long jU0 = interfaceC2371a0.u0(u4.e.e((((long) Float.floatToRawIntBits(gVarD.getTop())) & 4294967295L) | (((long) Float.floatToRawIntBits(gVarD.getLeft())) << 32)));
        return h.c(u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jU0 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jU0 & 4294967295L)))) & 4294967295L)), k.d((((long) Float.floatToRawIntBits(gVarD.getBottom() - gVarD.getTop())) & 4294967295L) | (((long) Float.floatToRawIntBits(gVarD.getRight() - gVarD.getLeft())) << 32)));
    }

    public static final String d() {
        return f11913a;
    }
}
