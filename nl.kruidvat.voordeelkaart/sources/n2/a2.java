package n2;

import android.os.Build;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Magnifier.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u009f\u0001\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00012\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001b\u001a\u00020\u000b*\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001b\u0010\u001c\"&\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u001e0\u001d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lo4/m;", "Lkotlin/Function1;", "Ll6/e;", "Lu4/e;", "sourceCenter", "magnifierCenter", "Ll6/l;", "Ll30/j0;", "onSizeChanged", "", "zoom", "", "useTextDefault", "size", "Ll6/i;", "cornerRadius", "elevation", "clippingEnabled", "Ln2/m2;", "platformMagnifierFactory", "e", "(Lo4/m;Lz30/l;Lz30/l;Lz30/l;FZJFFZLn2/m2;)Lo4/m;", "", "sdkVersion", "c", "(I)Z", "other", "a", "(FF)Z", "Lu5/h0;", "Lkotlin/Function0;", "Lu5/h0;", "b", "()Lu5/h0;", "MagnifierPositionInRoot", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u5.h0<z30.a<u4.e>> f50446a = new u5.h0<>("MagnifierPositionInRoot", (z30.p) null, 2, (DefaultConstructorMarker) null);

    public static final boolean a(float f11, float f12) {
        return (Float.isNaN(f11) && Float.isNaN(f12)) || f11 == f12;
    }

    public static final u5.h0<z30.a<u4.e>> b() {
        return f50446a;
    }

    public static final boolean c(int i11) {
        return i11 >= 28;
    }

    public static /* synthetic */ boolean d(int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = Build.VERSION.SDK_INT;
        }
        return c(i11);
    }

    public static final o4.m e(o4.m mVar, z30.l<? super l6.e, u4.e> lVar, z30.l<? super l6.e, u4.e> lVar2, z30.l<? super l6.l, l30.j0> lVar3, float f11, boolean z11, long j11, float f12, float f13, boolean z12, m2 m2Var) {
        if (d(0, 1, null)) {
            return mVar.x(new u1(lVar, lVar2, lVar3, f11, z11, j11, f12, f13, z12, m2Var == null ? m2.INSTANCE.a() : m2Var, null));
        }
        return mVar;
    }

    public static /* synthetic */ o4.m f(o4.m mVar, z30.l lVar, z30.l lVar2, z30.l lVar3, float f11, boolean z11, long j11, float f12, float f13, boolean z12, m2 m2Var, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            lVar2 = null;
        }
        if ((i11 & 4) != 0) {
            lVar3 = null;
        }
        if ((i11 & 8) != 0) {
            f11 = Float.NaN;
        }
        if ((i11 & 16) != 0) {
            z11 = false;
        }
        if ((i11 & 32) != 0) {
            j11 = l6.l.INSTANCE.a();
        }
        if ((i11 & 64) != 0) {
            f12 = l6.i.INSTANCE.c();
        }
        if ((i11 & 128) != 0) {
            f13 = l6.i.INSTANCE.c();
        }
        if ((i11 & 256) != 0) {
            z12 = true;
        }
        if ((i11 & 512) != 0) {
            m2Var = null;
        }
        return e(mVar, lVar, lVar2, lVar3, f11, z11, j11, f12, f13, z12, m2Var);
    }
}
