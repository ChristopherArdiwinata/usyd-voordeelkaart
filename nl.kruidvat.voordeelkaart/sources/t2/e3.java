package t2;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: Padding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a;\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0015\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0017\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001a\u001a\u00020\u000f2\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a7\u0010\u001c\u001a\u00020\u000f2\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lo4/m;", "Ll6/i;", "start", "top", "end", "bottom", "q", "(Lo4/m;FFFF)Lo4/m;", "horizontal", "vertical", "o", "(Lo4/m;FF)Lo4/m;", OTCCPAGeolocationConstants.ALL, "n", "(Lo4/m;F)Lo4/m;", "Lt2/h3;", "paddingValues", "l", "(Lo4/m;Lt2/h3;)Lo4/m;", "Ll6/u;", "layoutDirection", "k", "(Lt2/h3;Ll6/u;)F", "j", "e", "(F)Lt2/h3;", "f", "(FF)Lt2/h3;", "h", "(FFFF)Lt2/h3;", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e3 {
    public static final h3 e(float f11) {
        return new PaddingValues(f11, f11, f11, f11, null);
    }

    public static final h3 f(float f11, float f12) {
        return new PaddingValues(f11, f12, f11, f12, null);
    }

    public static /* synthetic */ h3 g(float f11, float f12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = l6.i.j(0);
        }
        if ((i11 & 2) != 0) {
            f12 = l6.i.j(0);
        }
        return f(f11, f12);
    }

    public static final h3 h(float f11, float f12, float f13, float f14) {
        return new PaddingValues(f11, f12, f13, f14, null);
    }

    public static /* synthetic */ h3 i(float f11, float f12, float f13, float f14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = l6.i.j(0);
        }
        if ((i11 & 2) != 0) {
            f12 = l6.i.j(0);
        }
        if ((i11 & 4) != 0) {
            f13 = l6.i.j(0);
        }
        if ((i11 & 8) != 0) {
            f14 = l6.i.j(0);
        }
        return h(f11, f12, f13, f14);
    }

    public static final float j(h3 h3Var, l6.u uVar) {
        return uVar == l6.u.Ltr ? h3Var.c(uVar) : h3Var.b(uVar);
    }

    public static final float k(h3 h3Var, l6.u uVar) {
        return uVar == l6.u.Ltr ? h3Var.b(uVar) : h3Var.c(uVar);
    }

    public static final o4.m l(o4.m mVar, final h3 h3Var) {
        return mVar.x(new i3(h3Var, new z30.l() { // from class: t2.c3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return e3.m(h3Var, (androidx.compose.ui.platform.a2) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(h3 h3Var, androidx.compose.ui.platform.a2 a2Var) {
        a2Var.b("padding");
        a2Var.getProperties().b("paddingValues", h3Var);
        return l30.j0.f45804a;
    }

    public static final o4.m n(o4.m mVar, final float f11) {
        return mVar.x(new z2(f11, f11, f11, f11, true, new z30.l() { // from class: t2.b3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return e3.s(f11, (androidx.compose.ui.platform.a2) obj);
            }
        }, null));
    }

    public static final o4.m o(o4.m mVar, final float f11, final float f12) {
        return mVar.x(new z2(f11, f12, f11, f12, true, new z30.l() { // from class: t2.d3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return e3.t(f11, f12, (androidx.compose.ui.platform.a2) obj);
            }
        }, null));
    }

    public static /* synthetic */ o4.m p(o4.m mVar, float f11, float f12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = l6.i.j(0);
        }
        if ((i11 & 2) != 0) {
            f12 = l6.i.j(0);
        }
        return o(mVar, f11, f12);
    }

    public static final o4.m q(o4.m mVar, final float f11, final float f12, final float f13, final float f14) {
        return mVar.x(new z2(f11, f12, f13, f14, true, new z30.l() { // from class: t2.a3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return e3.u(f11, f12, f13, f14, (androidx.compose.ui.platform.a2) obj);
            }
        }, null));
    }

    public static /* synthetic */ o4.m r(o4.m mVar, float f11, float f12, float f13, float f14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = l6.i.j(0);
        }
        if ((i11 & 2) != 0) {
            f12 = l6.i.j(0);
        }
        if ((i11 & 4) != 0) {
            f13 = l6.i.j(0);
        }
        if ((i11 & 8) != 0) {
            f14 = l6.i.j(0);
        }
        return q(mVar, f11, f12, f13, f14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(float f11, androidx.compose.ui.platform.a2 a2Var) {
        a2Var.b("padding");
        a2Var.c(l6.i.d(f11));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 t(float f11, float f12, androidx.compose.ui.platform.a2 a2Var) {
        a2Var.b("padding");
        a2Var.getProperties().b("horizontal", l6.i.d(f11));
        a2Var.getProperties().b("vertical", l6.i.d(f12));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(float f11, float f12, float f13, float f14, androidx.compose.ui.platform.a2 a2Var) {
        a2Var.b("padding");
        a2Var.getProperties().b("start", l6.i.d(f11));
        a2Var.getProperties().b("top", l6.i.d(f12));
        a2Var.getProperties().b("end", l6.i.d(f13));
        a2Var.getProperties().b("bottom", l6.i.d(f14));
        return l30.j0.f45804a;
    }
}
