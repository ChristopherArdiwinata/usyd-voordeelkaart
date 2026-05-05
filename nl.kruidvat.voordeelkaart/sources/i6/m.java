package i6;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.j1;
import v4.r1;
import v4.t1;
import x5.i3;

/* JADX INFO: compiled from: TextForegroundStyle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\r\u001a\u00020\u0003*\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Li6/p;", "start", "stop", "", "fraction", "b", "(Li6/p;Li6/p;F)Li6/p;", "Lv4/r1;", "alpha", "c", "(JF)J", "Lkotlin/Function0;", "block", "d", "(FLz30/a;)F", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {
    public static final p b(p pVar, p pVar2, float f11) {
        boolean z11 = pVar instanceof BrushStyle;
        if (!z11 && !(pVar2 instanceof BrushStyle)) {
            return p.INSTANCE.b(t1.h(pVar.getValue(), pVar2.getValue(), f11));
        }
        if (!z11 || !(pVar2 instanceof BrushStyle)) {
            return (p) i3.d(pVar, pVar2, f11);
        }
        BrushStyle cVar = (BrushStyle) pVar;
        BrushStyle cVar2 = (BrushStyle) pVar2;
        return p.INSTANCE.a((j1) i3.d(cVar.k(), cVar2.k(), f11), n6.c.b(cVar.getAlpha(), cVar2.getAlpha(), f11));
    }

    public static final long c(long j11, float f11) {
        return (Float.isNaN(f11) || f11 >= 1.0f) ? j11 : r1.n(j11, r1.q(j11) * f11, 0.0f, 0.0f, 0.0f, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(float f11, z30.a<Float> aVar) {
        return Float.isNaN(f11) ? aVar.invoke().floatValue() : f11;
    }
}
