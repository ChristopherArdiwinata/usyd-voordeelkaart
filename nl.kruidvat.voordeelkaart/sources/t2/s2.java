package t2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Offset.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lo4/m;", "Ll6/i;", "x", "y", "e", "(Lo4/m;FF)Lo4/m;", "Lkotlin/Function1;", "Ll6/e;", "Ll6/o;", "offset", "c", "(Lo4/m;Lz30/l;)Lo4/m;", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s2 {
    public static final o4.m c(o4.m mVar, final z30.l<? super l6.e, l6.o> lVar) {
        return mVar.x(new OffsetPxModifier(lVar, true, new z30.l() { // from class: t2.r2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return s2.d(lVar, (androidx.compose.ui.platform.a2) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(z30.l lVar, androidx.compose.ui.platform.a2 a2Var) {
        a2Var.b("offset");
        a2Var.getProperties().b("offset", lVar);
        return l30.j0.f45804a;
    }

    public static final o4.m e(o4.m mVar, final float f11, final float f12) {
        return mVar.x(new OffsetModifierElement(f11, f12, true, new z30.l() { // from class: t2.q2
            @Override // z30.l
            public final Object invoke(Object obj) {
                return s2.g(f11, f12, (androidx.compose.ui.platform.a2) obj);
            }
        }, null));
    }

    public static /* synthetic */ o4.m f(o4.m mVar, float f11, float f12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = l6.i.j(0);
        }
        if ((i11 & 2) != 0) {
            f12 = l6.i.j(0);
        }
        return e(mVar, f11, f12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(float f11, float f12, androidx.compose.ui.platform.a2 a2Var) {
        a2Var.b("offset");
        a2Var.getProperties().b("x", l6.i.d(f11));
        a2Var.getProperties().b("y", l6.i.d(f12));
        return l30.j0.f45804a;
    }
}
