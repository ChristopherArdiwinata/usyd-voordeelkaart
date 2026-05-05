package kotlin;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import l30.j0;
import l30.s;
import l6.c;
import l6.o;
import z30.a;
import z30.l;

/* JADX INFO: compiled from: BasicText.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\u000e\u001a\u00020\r*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lc3/q3;", "Ll5/v0;", "Lkotlin/Function0;", "", "shouldMeasureLinks", "<init>", "(Lz30/a;)V", "Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;", "a", "Lz30/a;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class q3 implements InterfaceC2455v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a<Boolean> shouldMeasureLinks;

    public q3(a<Boolean> aVar) {
        this.shouldMeasureLinks = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(List list, q3 q3Var, AbstractC2444s1.a aVar) {
        List listI = l0.I(list, q3Var.shouldMeasureLinks);
        if (listI != null) {
            int size = listI.size();
            for (int i11 = 0; i11 < size; i11++) {
                s sVar = (s) listI.get(i11);
                AbstractC2444s1 abstractC2444s1 = (AbstractC2444s1) sVar.a();
                a aVar2 = (a) sVar.b();
                AbstractC2444s1.a.G(aVar, abstractC2444s1, aVar2 != null ? ((o) aVar2.invoke()).getPackedValue() : o.INSTANCE.b(), 0.0f, 2, null);
            }
        }
        return j0.f45804a;
    }

    @Override // kotlin.InterfaceC2455v0
    public InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, final List<? extends InterfaceC2451u0> list, long j11) {
        return InterfaceC2461x0.U1(interfaceC2461x0, c.l(j11), c.k(j11), null, new l() { // from class: c3.p3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return q3.c(list, this, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }
}
