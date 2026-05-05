package g9;

import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC1895y1;
import kotlin.AbstractC2194c0;
import kotlin.AbstractC2200e0;
import kotlin.C1815d0;
import kotlin.C1816d1;
import kotlin.C1864p1;
import kotlin.C1874s;
import kotlin.InterfaceC2205g;
import kotlin.InterfaceC2211i;
import kotlin.InterfaceC2216j1;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavGraphBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aó\u0001\u0010\u0017\u001a\u00020\u0015*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u001e\b\u0002\u0010\f\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\b2\u001e\b\u0002\u0010\u000e\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\b2\u001e\b\u0002\u0010\u000f\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\b2\u001e\b\u0002\u0010\u0010\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\b2\u001e\b\u0002\u0010\u0012\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\b2\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u008d\u0002\u0010 \u001a\u00020\u0015\"\b\b\u0000\u0010\u001a*\u00020\u0019*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b2\u0018\b\u0002\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001e0\u001c2\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u001e\b\u0002\u0010\f\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\b2\u001e\b\u0002\u0010\u000e\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\b2\u001e\b\u0002\u0010\u000f\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\b2\u001e\b\u0002\u0010\u0010\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\b2\u001e\b\u0002\u0010\u0012\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\b2\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Le9/p1;", "", "route", "", "Le9/s;", "arguments", "Le9/d1;", "deepLinks", "Lkotlin/Function1;", "Lh2/i;", "Le9/d0;", "Lh2/c0;", "enterTransition", "Lh2/e0;", "exitTransition", "popEnterTransition", "popExitTransition", "Lh2/j1;", "sizeTransform", "Lkotlin/Function2;", "Lh2/g;", "Ll30/j0;", "content", "b", "(Le9/p1;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/r;)V", "", "T", "Lg40/d;", "", "Lg40/p;", "Le9/y1;", "typeMap", "a", "(Le9/p1;Lg40/d;Ljava/util/Map;Ljava/util/List;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/r;)V", "navigation-compose_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s {
    public static final <T> void a(C1864p1 c1864p1, g40.d<T> dVar, Map<g40.p, AbstractC1895y1<?>> map, List<C1816d1> list, z30.l<? super InterfaceC2211i<C1815d0>, AbstractC2194c0> lVar, z30.l<? super InterfaceC2211i<C1815d0>, AbstractC2200e0> lVar2, z30.l<? super InterfaceC2211i<C1815d0>, AbstractC2194c0> lVar3, z30.l<? super InterfaceC2211i<C1815d0>, AbstractC2200e0> lVar4, z30.l<? super InterfaceC2211i<C1815d0>, InterfaceC2216j1> lVar5, z30.r<? super InterfaceC2205g, ? super C1815d0, ? super InterfaceC3901q, ? super Integer, l30.j0> rVar) {
        f fVar = new f((e) c1864p1.getProvider().d(e.class), dVar, map, rVar);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            fVar.c((C1816d1) it.next());
        }
        fVar.h(lVar);
        fVar.i(lVar2);
        fVar.j(lVar3);
        fVar.k(lVar4);
        fVar.l(lVar5);
        c1864p1.i(fVar);
    }

    public static final void b(C1864p1 c1864p1, String str, List<C1874s> list, List<C1816d1> list2, z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> lVar, z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> lVar2, z30.l<InterfaceC2211i<C1815d0>, AbstractC2194c0> lVar3, z30.l<InterfaceC2211i<C1815d0>, AbstractC2200e0> lVar4, z30.l<InterfaceC2211i<C1815d0>, InterfaceC2216j1> lVar5, z30.r<? super InterfaceC2205g, ? super C1815d0, ? super InterfaceC3901q, ? super Integer, l30.j0> rVar) {
        f fVar = new f((e) c1864p1.getProvider().d(e.class), str, rVar);
        for (C1874s c1874s : list) {
            fVar.a(c1874s.getName(), c1874s.getArgument());
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            fVar.c((C1816d1) it.next());
        }
        fVar.h(lVar);
        fVar.i(lVar2);
        fVar.j(lVar3);
        fVar.k(lVar4);
        fVar.l(lVar5);
        c1864p1.i(fVar);
    }

    public static /* synthetic */ void c(C1864p1 c1864p1, String str, List list, List list2, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.l lVar5, z30.r rVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            list = kotlin.collections.u.n();
        }
        List list3 = list;
        if ((i11 & 4) != 0) {
            list2 = kotlin.collections.u.n();
        }
        List list4 = list2;
        z30.l lVar6 = (i11 & 8) != 0 ? null : lVar;
        z30.l lVar7 = (i11 & 16) != 0 ? null : lVar2;
        b(c1864p1, str, list3, list4, lVar6, lVar7, (i11 & 32) != 0 ? lVar6 : lVar3, (i11 & 64) != 0 ? lVar7 : lVar4, (i11 & 128) != 0 ? null : lVar5, rVar);
    }
}
