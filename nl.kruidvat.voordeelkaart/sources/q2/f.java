package q2;

import com.adyen.threeds2.R;
import kotlin.EnumC2622y1;
import kotlin.Metadata;
import v2.c0;

/* JADX INFO: compiled from: LazyListSnapLayoutInfoProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0018\u0010\n\u001a\u00020\u0007*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Ll6/e;", "", "velocity", "Lq2/d;", "a", "(Ll6/e;F)I", "Lv2/c0;", "", "b", "(Lv2/c0;)I", "singleAxisViewportSize", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    public static final int a(l6.e eVar, float f11) {
        return Math.abs(f11) < eVar.O1(m.m()) ? d.INSTANCE.a() : f11 > 0.0f ? d.INSTANCE.b() : d.INSTANCE.c();
    }

    public static final int b(c0 c0Var) {
        return (int) (c0Var.e() == EnumC2622y1.Vertical ? c0Var.a() & 4294967295L : c0Var.a() >> 32);
    }
}
