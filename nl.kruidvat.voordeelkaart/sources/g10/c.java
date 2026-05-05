package g10;

import com.adyen.threeds2.R;
import com.google.gson.GsonBuilder;
import e10.o;
import gk0.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import l30.j0;
import mj0.KoinDefinition;
import oj0.h;
import tj0.DefinitionParameters;
import ve0.z;
import vj0.d;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: WaitingRoom.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lg10/c;", "", "<init>", "()V", "Lqj0/a;", "d", "()Lqj0/a;", "", "c", "()Ljava/util/List;", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f30845a = new c();

    /* JADX INFO: compiled from: ViewModelOf.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements p<xj0.a, DefinitionParameters, o> {
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final o invoke(xj0.a viewModel, DefinitionParameters it) {
            s.i(viewModel, "$this$viewModel");
            s.i(it, "it");
            return new o();
        }
    }

    private c() {
    }

    private final qj0.a d() {
        return zj0.b.b(false, new l() { // from class: g10.a
            @Override // z30.l
            public final Object invoke(Object obj) {
                return c.e((qj0.a) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(qj0.a module) {
        s.i(module, "$this$module");
        p pVar = new p() { // from class: g10.b
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return c.f((xj0.a) obj, (DefinitionParameters) obj2);
            }
        };
        d.Companion companion = d.INSTANCE;
        h<?> hVar = new h<>(new mj0.b(companion.a(), o0.c(com.ovolab.waiting_room.manager.a.class), null, pVar, mj0.d.Singleton, u.n()));
        module.f(hVar);
        module.h(hVar);
        new KoinDefinition(module, hVar);
        a aVar = new a();
        oj0.b<?> aVar2 = new oj0.a<>(new mj0.b(companion.a(), o0.c(o.class), null, aVar, mj0.d.Factory, u.n()));
        module.f(aVar2);
        rj0.a.b(new KoinDefinition(module, aVar2), null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.ovolab.waiting_room.manager.a f(xj0.a single, DefinitionParameters it) {
        s.i(single, "$this$single");
        s.i(it, "it");
        j10.a aVar = (j10.a) new z.b().b("https://placeholder.com/").f(new z.a().c()).a(hk0.a.f(new GsonBuilder().create())).d().b(j10.a.class);
        s.f(aVar);
        return new com.ovolab.waiting_room.manager.a(new i10.a(aVar));
    }

    public final List<qj0.a> c() {
        return u.e(d());
    }
}
