package k4;

import com.adyen.threeds2.R;
import f2.g1;
import f2.t0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import k4.p;
import kotlin.Metadata;

/* JADX INFO: compiled from: SaveableStateRegistry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0018\u00010\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00032\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R*\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR2\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00120\u001c\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b¨\u0006\u001f"}, d2 = {"Lk4/q;", "Lk4/p;", "", "", "", "", "restored", "Lkotlin/Function1;", "", "canBeSaved", "<init>", "(Ljava/util/Map;Lz30/l;)V", "value", "a", "(Ljava/lang/Object;)Z", "key", "f", "(Ljava/lang/String;)Ljava/lang/Object;", "Lkotlin/Function0;", "valueProvider", "Lk4/p$a;", "b", "(Ljava/lang/String;Lz30/a;)Lk4/p$a;", "e", "()Ljava/util/Map;", "Lz30/l;", "Lf2/t0;", "Lf2/t0;", "", "c", "valueProviders", "runtime-saveable"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class q implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.l<Object, Boolean> canBeSaved;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final t0<String, List<Object>> restored;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private t0<String, List<z30.a<Object>>> valueProviders;

    /* JADX INFO: compiled from: SaveableStateRegistry.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"k4/q$a", "Lk4/p$a;", "Ll30/j0;", "a", "()V", "runtime-saveable"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements p.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t0<String, List<z30.a<Object>>> f43086a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f43087b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.a<Object> f43088c;

        a(t0<String, List<z30.a<Object>>> t0Var, String str, z30.a<? extends Object> aVar) {
            this.f43086a = t0Var;
            this.f43087b = str;
            this.f43088c = aVar;
        }

        @Override // k4.p.a
        public void a() {
            List<z30.a<Object>> listU = this.f43086a.u(this.f43087b);
            if (listU != null) {
                listU.remove(this.f43088c);
            }
            if (listU == null || listU.isEmpty()) {
                return;
            }
            this.f43086a.x(this.f43087b, listU);
        }
    }

    public q(Map<String, ? extends List<? extends Object>> map, z30.l<Object, Boolean> lVar) {
        this.canBeSaved = lVar;
        this.restored = (map == null || map.isEmpty()) ? null : s.h(map);
    }

    @Override // k4.p
    public boolean a(Object value) {
        return this.canBeSaved.invoke(value).booleanValue();
    }

    @Override // k4.p
    public p.a b(String key, z30.a<? extends Object> valueProvider) {
        if (s.f(key)) {
            throw new IllegalArgumentException("Registered key is empty or blank");
        }
        t0<String, List<z30.a<Object>>> t0VarC = this.valueProviders;
        if (t0VarC == null) {
            t0VarC = g1.c();
            this.valueProviders = t0VarC;
        }
        List<z30.a<Object>> listE = t0VarC.e(key);
        if (listE == null) {
            listE = new ArrayList<>();
            t0VarC.x(key, listE);
        }
        listE.add(valueProvider);
        return new a(t0VarC, key, valueProvider);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    @Override // k4.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.util.List<java.lang.Object>> e() {
        /*
            Method dump skipped, instruction units count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k4.q.e():java.util.Map");
    }

    @Override // k4.p
    public Object f(String key) {
        t0<String, List<Object>> t0Var;
        t0<String, List<Object>> t0Var2 = this.restored;
        List<Object> listU = t0Var2 != null ? t0Var2.u(key) : null;
        if (listU == null || listU.isEmpty()) {
            return null;
        }
        if (listU.size() > 1 && (t0Var = this.restored) != null) {
            t0Var.r(key, listU.subList(1, listU.size()));
        }
        return listU.get(0);
    }
}
