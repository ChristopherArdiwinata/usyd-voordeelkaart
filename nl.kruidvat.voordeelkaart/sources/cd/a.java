package cd;

import com.adyen.checkout.components.core.action.Action;
import com.adyen.threeds2.R;
import ef.m;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import mk.c;
import yl.e;

/* JADX INFO: compiled from: ActionComponentExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0003\u001a\u0010\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"*\u0010\b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003\u0012\u0006\b\u0001\u0012\u00020\u0006\u0012\u0002\b\u00030\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/adyen/checkout/components/core/action/Action;", "action", "Lmf/a;", "a", "(Lcom/adyen/checkout/components/core/action/Action;)Lmf/a;", "", "Lef/m;", "Ljava/util/List;", "allActionProviders", "action-core_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<mf.a<?, ? extends m, ?>> f12817a;

    static {
        sf.a aVar;
        sf.b bVarA;
        StringBuilder sb2;
        mf.a<ed.a, ed.b, jd.b> aVar2;
        sf.a aVar3;
        sf.b bVarA2;
        StringBuilder sb3;
        mf.a<ld.a, Object, od.b> aVar4;
        sf.a aVar5;
        sf.b bVarA3;
        StringBuilder sb4;
        mf.a<ck.a, Object, gk.b> aVar6;
        sf.a aVar7;
        sf.b bVarA4;
        StringBuilder sb5;
        mf.a<jk.a, Object, c> aVar8;
        sf.a aVar9;
        sf.b bVarA5;
        StringBuilder sb6;
        dl.a aVar10;
        sf.a aVar11;
        sf.b bVarA6;
        StringBuilder sb7;
        mf.a<e, Object, bm.c> aVar12;
        sf.a aVar13;
        sf.b bVarA7;
        StringBuilder sb8;
        mf.a<dm.a, Object, fm.c> aVar14 = null;
        try {
            aVar2 = ed.a.f25479f;
        } catch (ClassNotFoundException e11) {
            e = e11;
            aVar = sf.a.WARN;
            if (sf.b.INSTANCE.a().b(aVar)) {
                bVarA = sf.b.INSTANCE.a();
                sb2 = new StringBuilder();
                sb2.append("CO.");
                sb2.append("runCompileOnly");
                bVarA.a(aVar, sb2.toString(), "Class not found. Are you missing a dependency?", e);
            }
            aVar2 = null;
        } catch (NoClassDefFoundError e12) {
            e = e12;
            aVar = sf.a.WARN;
            if (sf.b.INSTANCE.a().b(aVar)) {
                bVarA = sf.b.INSTANCE.a();
                sb2 = new StringBuilder();
                sb2.append("CO.");
                sb2.append("runCompileOnly");
                bVarA.a(aVar, sb2.toString(), "Class not found. Are you missing a dependency?", e);
            }
            aVar2 = null;
        }
        try {
            aVar4 = ld.a.f48027e;
        } catch (ClassNotFoundException e13) {
            e = e13;
            aVar3 = sf.a.WARN;
            if (sf.b.INSTANCE.a().b(aVar3)) {
                bVarA2 = sf.b.INSTANCE.a();
                sb3 = new StringBuilder();
                sb3.append("CO.");
                sb3.append("runCompileOnly");
                bVarA2.a(aVar3, sb3.toString(), "Class not found. Are you missing a dependency?", e);
            }
            aVar4 = null;
        } catch (NoClassDefFoundError e14) {
            e = e14;
            aVar3 = sf.a.WARN;
            if (sf.b.INSTANCE.a().b(aVar3)) {
                bVarA2 = sf.b.INSTANCE.a();
                sb3 = new StringBuilder();
                sb3.append("CO.");
                sb3.append("runCompileOnly");
                bVarA2.a(aVar3, sb3.toString(), "Class not found. Are you missing a dependency?", e);
            }
            aVar4 = null;
        }
        try {
            aVar6 = ck.a.f13075e;
        } catch (ClassNotFoundException e15) {
            e = e15;
            aVar5 = sf.a.WARN;
            if (sf.b.INSTANCE.a().b(aVar5)) {
                bVarA3 = sf.b.INSTANCE.a();
                sb4 = new StringBuilder();
                sb4.append("CO.");
                sb4.append("runCompileOnly");
                bVarA3.a(aVar5, sb4.toString(), "Class not found. Are you missing a dependency?", e);
            }
            aVar6 = null;
        } catch (NoClassDefFoundError e16) {
            e = e16;
            aVar5 = sf.a.WARN;
            if (sf.b.INSTANCE.a().b(aVar5)) {
                bVarA3 = sf.b.INSTANCE.a();
                sb4 = new StringBuilder();
                sb4.append("CO.");
                sb4.append("runCompileOnly");
                bVarA3.a(aVar5, sb4.toString(), "Class not found. Are you missing a dependency?", e);
            }
            aVar6 = null;
        }
        try {
            aVar8 = jk.a.f42254f;
        } catch (ClassNotFoundException e17) {
            e = e17;
            aVar7 = sf.a.WARN;
            if (sf.b.INSTANCE.a().b(aVar7)) {
                bVarA4 = sf.b.INSTANCE.a();
                sb5 = new StringBuilder();
                sb5.append("CO.");
                sb5.append("runCompileOnly");
                bVarA4.a(aVar7, sb5.toString(), "Class not found. Are you missing a dependency?", e);
            }
            aVar8 = null;
        } catch (NoClassDefFoundError e18) {
            e = e18;
            aVar7 = sf.a.WARN;
            if (sf.b.INSTANCE.a().b(aVar7)) {
                bVarA4 = sf.b.INSTANCE.a();
                sb5 = new StringBuilder();
                sb5.append("CO.");
                sb5.append("runCompileOnly");
                bVarA4.a(aVar7, sb5.toString(), "Class not found. Are you missing a dependency?", e);
            }
            aVar8 = null;
        }
        try {
            aVar10 = bl.c.f10570f;
        } catch (ClassNotFoundException e19) {
            e = e19;
            aVar9 = sf.a.WARN;
            if (sf.b.INSTANCE.a().b(aVar9)) {
                bVarA5 = sf.b.INSTANCE.a();
                sb6 = new StringBuilder();
                sb6.append("CO.");
                sb6.append("runCompileOnly");
                bVarA5.a(aVar9, sb6.toString(), "Class not found. Are you missing a dependency?", e);
            }
            aVar10 = null;
        } catch (NoClassDefFoundError e21) {
            e = e21;
            aVar9 = sf.a.WARN;
            if (sf.b.INSTANCE.a().b(aVar9)) {
                bVarA5 = sf.b.INSTANCE.a();
                sb6 = new StringBuilder();
                sb6.append("CO.");
                sb6.append("runCompileOnly");
                bVarA5.a(aVar9, sb6.toString(), "Class not found. Are you missing a dependency?", e);
            }
            aVar10 = null;
        }
        try {
            aVar12 = e.f90894f;
        } catch (ClassNotFoundException e22) {
            e = e22;
            aVar11 = sf.a.WARN;
            if (sf.b.INSTANCE.a().b(aVar11)) {
                bVarA6 = sf.b.INSTANCE.a();
                sb7 = new StringBuilder();
                sb7.append("CO.");
                sb7.append("runCompileOnly");
                bVarA6.a(aVar11, sb7.toString(), "Class not found. Are you missing a dependency?", e);
            }
            aVar12 = null;
        } catch (NoClassDefFoundError e23) {
            e = e23;
            aVar11 = sf.a.WARN;
            if (sf.b.INSTANCE.a().b(aVar11)) {
                bVarA6 = sf.b.INSTANCE.a();
                sb7 = new StringBuilder();
                sb7.append("CO.");
                sb7.append("runCompileOnly");
                bVarA6.a(aVar11, sb7.toString(), "Class not found. Are you missing a dependency?", e);
            }
            aVar12 = null;
        }
        try {
            aVar14 = dm.a.f24377f;
        } catch (ClassNotFoundException e24) {
            e = e24;
            aVar13 = sf.a.WARN;
            if (sf.b.INSTANCE.a().b(aVar13)) {
                bVarA7 = sf.b.INSTANCE.a();
                sb8 = new StringBuilder();
                sb8.append("CO.");
                sb8.append("runCompileOnly");
                bVarA7.a(aVar13, sb8.toString(), "Class not found. Are you missing a dependency?", e);
            }
        } catch (NoClassDefFoundError e25) {
            e = e25;
            aVar13 = sf.a.WARN;
            if (sf.b.INSTANCE.a().b(aVar13)) {
                bVarA7 = sf.b.INSTANCE.a();
                sb8 = new StringBuilder();
                sb8.append("CO.");
                sb8.append("runCompileOnly");
                bVarA7.a(aVar13, sb8.toString(), "Class not found. Are you missing a dependency?", e);
            }
        }
        f12817a = u.s(aVar2, aVar4, aVar6, aVar8, aVar10, aVar12, aVar14);
    }

    public static final mf.a<?, ?, ?> a(Action action) {
        Object next;
        s.i(action, "action");
        Iterator<T> it = f12817a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((mf.a) next).c(action)) {
                break;
            }
        }
        return (mf.a) next;
    }
}
