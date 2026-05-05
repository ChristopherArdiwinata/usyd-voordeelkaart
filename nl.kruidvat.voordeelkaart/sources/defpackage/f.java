package defpackage;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.repository.GandalfGson;
import com.ovolab.aswgandalf.repository.SimpleGson;
import com.ovolab.aswgandalf.repository.e;
import com.ovolab.aswgandalf.repository.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import l30.j0;
import mj0.KoinDefinition;
import oj0.h;
import tj0.DefinitionParameters;
import uj0.c;
import vj0.d;
import xj0.a;
import z30.l;
import z30.p;
import zj0.b;

/* JADX INFO: compiled from: KoinModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a3\u0010\u0007\u001a\u00020\u00062$\b\u0002\u0010\u0005\u001a\u001e\u0012\u0018\u0012\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001\u0018\u00010\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"", "Ll30/s;", "Ljava/lang/Class;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "", "customComponents", "Lqj0/a;", "f", "(Ljava/util/List;)Lqj0/a;", "a", "Lqj0/a;", "getGandalfModule", "()Lqj0/a;", "gandalfModule", "aswgandalf_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final qj0.a f26749a = g(null, 1, null);

    /* JADX INFO: compiled from: FactoryOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements p<xj0.a, DefinitionParameters, e> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e invoke(xj0.a factory, DefinitionParameters it) {
            s.i(factory, "$this$factory");
            s.i(it, "it");
            Object objB = factory.b(o0.c(Context.class), null, null);
            Object objB2 = factory.b(o0.c(GandalfGson.class), null, null);
            Object objB3 = factory.b(o0.c(SimpleGson.class), null, null);
            return new e((Context) objB, (GandalfGson) objB2, (SimpleGson) objB3, (yy.a) factory.b(o0.c(yy.a.class), null, null), (zy.a) factory.b(o0.c(zy.a.class), null, null));
        }
    }

    public static final qj0.a f(final List<? extends l30.s<? extends Class<? extends GandalfComponent>, String>> list) {
        return b.b(false, new l() { // from class: a
            @Override // z30.l
            public final Object invoke(Object obj) {
                return f.h(list, (qj0.a) obj);
            }
        }, 1, null);
    }

    public static /* synthetic */ qj0.a g(List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = null;
        }
        return f(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(final List list, qj0.a module) {
        s.i(module, "$this$module");
        p pVar = new p() { // from class: b
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return f.i((a) obj, (DefinitionParameters) obj2);
            }
        };
        d.Companion companion = d.INSTANCE;
        c cVarA = companion.a();
        mj0.d dVar = mj0.d.Factory;
        oj0.b<?> aVar = new oj0.a<>(new mj0.b(cVarA, o0.c(yy.a.class), null, pVar, dVar, u.n()));
        module.f(aVar);
        new KoinDefinition(module, aVar);
        p pVar2 = new p() { // from class: c
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return f.j((a) obj, (DefinitionParameters) obj2);
            }
        };
        oj0.b<?> aVar2 = new oj0.a<>(new mj0.b(companion.a(), o0.c(zy.a.class), null, pVar2, dVar, u.n()));
        module.f(aVar2);
        new KoinDefinition(module, aVar2);
        a aVar3 = new a();
        oj0.b<?> aVar4 = new oj0.a<>(new mj0.b(companion.a(), o0.c(e.class), null, aVar3, dVar, u.n()));
        module.f(aVar4);
        rj0.a.b(new KoinDefinition(module, aVar4), null);
        p pVar3 = new p() { // from class: d
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return f.k(list, (a) obj, (DefinitionParameters) obj2);
            }
        };
        c cVarA2 = companion.a();
        mj0.d dVar2 = mj0.d.Singleton;
        h<?> hVar = new h<>(new mj0.b(cVarA2, o0.c(GandalfGson.class), null, pVar3, dVar2, u.n()));
        module.f(hVar);
        if (module.get_createdAtStart()) {
            module.h(hVar);
        }
        new KoinDefinition(module, hVar);
        p pVar4 = new p() { // from class: e
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return f.l((a) obj, (DefinitionParameters) obj2);
            }
        };
        h<?> hVar2 = new h<>(new mj0.b(companion.a(), o0.c(SimpleGson.class), null, pVar4, dVar2, u.n()));
        module.f(hVar2);
        if (module.get_createdAtStart()) {
            module.h(hVar2);
        }
        new KoinDefinition(module, hVar2);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yy.a i(xj0.a factory, DefinitionParameters it) {
        s.i(factory, "$this$factory");
        s.i(it, "it");
        return new yy.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zy.a j(xj0.a factory, DefinitionParameters it) {
        s.i(factory, "$this$factory");
        s.i(it, "it");
        return new zy.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GandalfGson k(List list, xj0.a single, DefinitionParameters it) {
        s.i(single, "$this$single");
        s.i(it, "it");
        return i.a(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleGson l(xj0.a single, DefinitionParameters it) {
        s.i(single, "$this$single");
        s.i(it, "it");
        return i.c();
    }
}
