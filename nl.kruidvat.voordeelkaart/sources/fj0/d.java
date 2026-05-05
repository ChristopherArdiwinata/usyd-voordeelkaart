package fj0;

import android.app.Application;
import android.content.Context;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import l30.j0;
import mj0.KoinDefinition;
import oj0.h;
import tj0.DefinitionParameters;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: KoinExt.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljj0/b;", "Lpj0/b;", "level", "h", "(Ljj0/b;Lpj0/b;)Ljj0/b;", "Landroid/content/Context;", "androidContext", "d", "(Ljj0/b;Landroid/content/Context;)Ljj0/b;", "koin-android_release"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final jj0.b d(jj0.b bVar, final Context androidContext) {
        s.i(bVar, "<this>");
        s.i(androidContext, "androidContext");
        pj0.c logger = bVar.getKoin().getLogger();
        if (logger.getLevel().compareTo(pj0.b.INFO) <= 0) {
            bVar.getKoin().getLogger().e("[init] declare Android Context");
        }
        jj0.a.k(bVar.getKoin(), u.e(zj0.b.b(false, new l() { // from class: fj0.a
            @Override // z30.l
            public final Object invoke(Object obj) {
                return d.e(androidContext, (qj0.a) obj);
            }
        }, 1, null)), false, false, 6, null);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(final Context context, qj0.a module) {
        s.i(module, "$this$module");
        if (context instanceof Application) {
            p pVar = new p() { // from class: fj0.b
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return d.f(context, (xj0.a) obj, (DefinitionParameters) obj2);
                }
            };
            h<?> hVar = new h<>(new mj0.b(vj0.d.INSTANCE.a(), o0.c(Application.class), null, pVar, mj0.d.Singleton, u.n()));
            module.f(hVar);
            if (module.get_createdAtStart()) {
                module.h(hVar);
            }
            zj0.a.a(new KoinDefinition(module, hVar), o0.c(Context.class));
        } else {
            p pVar2 = new p() { // from class: fj0.c
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return d.g(context, (xj0.a) obj, (DefinitionParameters) obj2);
                }
            };
            h<?> hVar2 = new h<>(new mj0.b(vj0.d.INSTANCE.a(), o0.c(Context.class), null, pVar2, mj0.d.Singleton, u.n()));
            module.f(hVar2);
            if (module.get_createdAtStart()) {
                module.h(hVar2);
            }
            new KoinDefinition(module, hVar2);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Application f(Context context, xj0.a single, DefinitionParameters it) {
        s.i(single, "$this$single");
        s.i(it, "it");
        return (Application) context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context g(Context context, xj0.a single, DefinitionParameters it) {
        s.i(single, "$this$single");
        s.i(it, "it");
        return context;
    }

    public static final jj0.b h(jj0.b bVar, pj0.b level) {
        s.i(bVar, "<this>");
        s.i(level, "level");
        bVar.getKoin().l(new gj0.a(level));
        return bVar;
    }

    public static /* synthetic */ jj0.b i(jj0.b bVar, pj0.b bVar2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bVar2 = pj0.b.INFO;
        }
        return h(bVar, bVar2);
    }
}
