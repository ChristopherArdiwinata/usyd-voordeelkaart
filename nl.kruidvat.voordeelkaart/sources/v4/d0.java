package v4;

import android.graphics.BlendMode;
import android.graphics.PorterDuff;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.c1;

/* JADX INFO: compiled from: AndroidBlendMode.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lv4/c1;", "Landroid/graphics/PorterDuff$Mode;", "b", "(I)Landroid/graphics/PorterDuff$Mode;", "Landroid/graphics/BlendMode;", "a", "(I)Landroid/graphics/BlendMode;", "ui-graphics"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d0 {
    public static final BlendMode a(int i11) {
        c1.Companion companion = c1.INSTANCE;
        return c1.E(i11, companion.a()) ? BlendMode.CLEAR : c1.E(i11, companion.x()) ? BlendMode.SRC : c1.E(i11, companion.g()) ? BlendMode.DST : c1.E(i11, companion.B()) ? BlendMode.SRC_OVER : c1.E(i11, companion.k()) ? BlendMode.DST_OVER : c1.E(i11, companion.z()) ? BlendMode.SRC_IN : c1.E(i11, companion.i()) ? BlendMode.DST_IN : c1.E(i11, companion.A()) ? BlendMode.SRC_OUT : c1.E(i11, companion.j()) ? BlendMode.DST_OUT : c1.E(i11, companion.y()) ? BlendMode.SRC_ATOP : c1.E(i11, companion.h()) ? BlendMode.DST_ATOP : c1.E(i11, companion.C()) ? BlendMode.XOR : c1.E(i11, companion.t()) ? BlendMode.PLUS : c1.E(i11, companion.q()) ? BlendMode.MODULATE : c1.E(i11, companion.v()) ? BlendMode.SCREEN : c1.E(i11, companion.s()) ? BlendMode.OVERLAY : c1.E(i11, companion.e()) ? BlendMode.DARKEN : c1.E(i11, companion.o()) ? BlendMode.LIGHTEN : c1.E(i11, companion.d()) ? BlendMode.COLOR_DODGE : c1.E(i11, companion.c()) ? BlendMode.COLOR_BURN : c1.E(i11, companion.m()) ? BlendMode.HARD_LIGHT : c1.E(i11, companion.w()) ? BlendMode.SOFT_LIGHT : c1.E(i11, companion.f()) ? BlendMode.DIFFERENCE : c1.E(i11, companion.l()) ? BlendMode.EXCLUSION : c1.E(i11, companion.r()) ? BlendMode.MULTIPLY : c1.E(i11, companion.n()) ? BlendMode.HUE : c1.E(i11, companion.u()) ? BlendMode.SATURATION : c1.E(i11, companion.b()) ? BlendMode.COLOR : c1.E(i11, companion.p()) ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final PorterDuff.Mode b(int i11) {
        c1.Companion companion = c1.INSTANCE;
        return c1.E(i11, companion.a()) ? PorterDuff.Mode.CLEAR : c1.E(i11, companion.x()) ? PorterDuff.Mode.SRC : c1.E(i11, companion.g()) ? PorterDuff.Mode.DST : c1.E(i11, companion.B()) ? PorterDuff.Mode.SRC_OVER : c1.E(i11, companion.k()) ? PorterDuff.Mode.DST_OVER : c1.E(i11, companion.z()) ? PorterDuff.Mode.SRC_IN : c1.E(i11, companion.i()) ? PorterDuff.Mode.DST_IN : c1.E(i11, companion.A()) ? PorterDuff.Mode.SRC_OUT : c1.E(i11, companion.j()) ? PorterDuff.Mode.DST_OUT : c1.E(i11, companion.y()) ? PorterDuff.Mode.SRC_ATOP : c1.E(i11, companion.h()) ? PorterDuff.Mode.DST_ATOP : c1.E(i11, companion.C()) ? PorterDuff.Mode.XOR : c1.E(i11, companion.t()) ? PorterDuff.Mode.ADD : c1.E(i11, companion.v()) ? PorterDuff.Mode.SCREEN : c1.E(i11, companion.s()) ? PorterDuff.Mode.OVERLAY : c1.E(i11, companion.e()) ? PorterDuff.Mode.DARKEN : c1.E(i11, companion.o()) ? PorterDuff.Mode.LIGHTEN : c1.E(i11, companion.q()) ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }
}
