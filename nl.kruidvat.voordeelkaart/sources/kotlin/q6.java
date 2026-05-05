package kotlin;

import com.adyen.threeds2.R;
import java.util.ArrayList;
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
import l6.d;
import l6.o;
import u4.g;
import z30.a;
import z30.l;

/* JADX INFO: compiled from: BasicText.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00050\u0002¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0010\u001a\u00020\u000f*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lc3/q6;", "Ll5/v0;", "Lkotlin/Function0;", "", "shouldMeasureLinks", "", "Lu4/g;", "placements", "<init>", "(Lz30/a;Lz30/a;)V", "Ll5/x0;", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;", "a", "Lz30/a;", "b", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class q6 implements InterfaceC2455v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a<Boolean> shouldMeasureLinks;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a<List<g>> placements;

    /* JADX WARN: Multi-variable type inference failed */
    public q6(a<Boolean> aVar, a<? extends List<g>> aVar2) {
        this.shouldMeasureLinks = aVar;
        this.placements = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(List list, List list2, AbstractC2444s1.a aVar) {
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                s sVar = (s) list.get(i11);
                AbstractC2444s1.a.G(aVar, (AbstractC2444s1) sVar.a(), ((o) sVar.b()).getPackedValue(), 0.0f, 2, null);
            }
        }
        if (list2 != null) {
            int size2 = list2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                s sVar2 = (s) list2.get(i12);
                AbstractC2444s1 abstractC2444s1 = (AbstractC2444s1) sVar2.a();
                a aVar2 = (a) sVar2.b();
                AbstractC2444s1.a.G(aVar, abstractC2444s1, aVar2 != null ? ((o) aVar2.invoke()).getPackedValue() : o.INSTANCE.b(), 0.0f, 2, null);
            }
        }
        return j0.f45804a;
    }

    @Override // kotlin.InterfaceC2455v0
    public InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC2451u0 interfaceC2451u0 = list.get(i11);
            if (!(interfaceC2451u0.getParentData() instanceof u6)) {
                arrayList.add(interfaceC2451u0);
            }
        }
        List<g> listInvoke = this.placements.invoke();
        final ArrayList arrayList2 = null;
        if (listInvoke != null) {
            ArrayList arrayList3 = new ArrayList(listInvoke.size());
            int size2 = listInvoke.size();
            for (int i12 = 0; i12 < size2; i12++) {
                g gVar = listInvoke.get(i12);
                s sVar = gVar != null ? new s(((InterfaceC2451u0) arrayList.get(i12)).n0(d.b(0, (int) Math.floor(gVar.getRight() - gVar.getLeft()), 0, (int) Math.floor(gVar.getBottom() - gVar.getTop()), 5, null)), o.c(o.d((((long) Math.round(gVar.getLeft())) << 32) | (((long) Math.round(gVar.getTop())) & 4294967295L)))) : null;
                if (sVar != null) {
                    arrayList3.add(sVar);
                }
            }
            arrayList2 = arrayList3;
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        int size3 = list.size();
        for (int i13 = 0; i13 < size3; i13++) {
            InterfaceC2451u0 interfaceC2451u02 = list.get(i13);
            if (interfaceC2451u02.getParentData() instanceof u6) {
                arrayList4.add(interfaceC2451u02);
            }
        }
        final List listI = l0.I(arrayList4, this.shouldMeasureLinks);
        return InterfaceC2461x0.U1(interfaceC2461x0, c.l(j11), c.k(j11), null, new l() { // from class: c3.p6
            @Override // z30.l
            public final Object invoke(Object obj) {
                return q6.c(arrayList2, listI, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }
}
