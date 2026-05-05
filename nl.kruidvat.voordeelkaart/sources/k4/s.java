package k4;

import com.adyen.threeds2.R;
import f2.t0;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC3870l3;
import kotlin.C3881n0;
import kotlin.Metadata;

/* JADX INFO: compiled from: SaveableStateRegistry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a?\u0010\t\u001a\u00020\b2\u001c\u0010\u0004\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0018\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u0006*\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u000f*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\"\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"", "", "", "", "restoredValues", "Lkotlin/Function1;", "", "canBeSaved", "Lk4/p;", "c", "(Ljava/util/Map;Lz30/l;)Lk4/p;", "", "f", "(Ljava/lang/CharSequence;)Z", "K", "V", "Lf2/t0;", "h", "(Ljava/util/Map;)Lf2/t0;", "Lz3/l3;", "a", "Lz3/l3;", "g", "()Lz3/l3;", "LocalSaveableStateRegistry", "runtime-saveable"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<p> f43089a = C3881n0.j(new z30.a() { // from class: k4.r
        @Override // z30.a
        public final Object invoke() {
            return s.b();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final p b() {
        return null;
    }

    public static final p c(Map<String, ? extends List<? extends Object>> map, z30.l<Object, Boolean> lVar) {
        return new q(map, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (!x60.a.c(charSequence.charAt(i11))) {
                return false;
            }
        }
        return true;
    }

    public static final AbstractC3870l3<p> g() {
        return f43089a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <K, V> t0<K, V> h(Map<K, ? extends V> map) {
        t0<K, V> t0Var = new t0<>(map.size());
        t0Var.t(map);
        return t0Var;
    }
}
