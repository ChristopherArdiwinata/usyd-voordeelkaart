package s4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.e3;
import v4.e4;
import v4.x3;

/* JADX INFO: compiled from: Shadow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aC\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lo4/m;", "Ll6/i;", "elevation", "Lv4/e4;", "shape", "", "clip", "Lv4/r1;", "ambientColor", "spotColor", "a", "(Lo4/m;FLv4/e4;ZJJ)Lo4/m;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x {
    public static final o4.m a(o4.m mVar, float f11, e4 e4Var, boolean z11, long j11, long j12) {
        return (l6.i.i(f11, l6.i.j((float) 0)) > 0 || z11) ? mVar.x(new ShadowGraphicsLayerElement(f11, e4Var, z11, j11, j12, null)) : mVar;
    }

    public static /* synthetic */ o4.m b(o4.m mVar, float f11, e4 e4Var, boolean z11, long j11, long j12, int i11, Object obj) {
        boolean z12;
        e4 e4VarA = (i11 & 2) != 0 ? x3.a() : e4Var;
        if ((i11 & 4) != 0) {
            z12 = false;
            if (l6.i.i(f11, l6.i.j(0)) > 0) {
                z12 = true;
            }
        } else {
            z12 = z11;
        }
        return a(mVar, f11, e4VarA, z12, (i11 & 8) != 0 ? e3.a() : j11, (i11 & 16) != 0 ? e3.a() : j12);
    }
}
