package ck0;

import com.adyen.threeds2.R;
import g40.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.C2470b;
import kotlin.InterfaceC2471c;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.q;
import x60.r;

/* JADX INFO: compiled from: KoinPlatformTools.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0006\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\u0004\u0018\u00010\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0019\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00142\n\u0010\u0016\u001a\u00060\u0001j\u0002`\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d\"\u0004\b\u0000\u0010\u001b\"\u0004\b\u0001\u0010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 \"\u0004\b\u0000\u0010\u001b¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lck0/b;", "", "<init>", "()V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "", "(Ljava/lang/Exception;)Ljava/lang/String;", "Lg40/d;", "kClass", "d", "(Lg40/d;)Ljava/lang/String;", "c", "Ll30/q;", "b", "()Ll30/q;", "Llj0/c;", "a", "()Llj0/c;", "R", "Lorg/koin/mp/Lockable;", "lock", "Lkotlin/Function0;", "block", "h", "(Ljava/lang/Object;Lz30/a;)Ljava/lang/Object;", "K", "V", "", "f", "()Ljava/util/Map;", "", "g", "()Ljava/util/Set;", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f13105a = new b();

    private b() {
    }

    public final InterfaceC2471c a() {
        return C2470b.f48469a;
    }

    public final q b() {
        return q.SYNCHRONIZED;
    }

    public final String c(d<?> kClass) {
        s.i(kClass, "kClass");
        return kClass.t();
    }

    public final String d(d<?> kClass) {
        s.i(kClass, "kClass");
        String name = y30.a.b(kClass).getName();
        s.h(name, "getName(...)");
        return name;
    }

    public final String e(Exception e11) {
        s.i(e11, "e");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(e11);
        sb2.append("\n\t");
        StackTraceElement[] stackTrace = e11.getStackTrace();
        s.h(stackTrace, "getStackTrace(...)");
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            s.h(className, "getClassName(...)");
            if (r.b0(className, "sun.reflect", false, 2, null)) {
                break;
            }
            arrayList.add(stackTraceElement);
        }
        sb2.append(u.C0(arrayList, "\n\t", null, null, 0, null, null, 62, null));
        return sb2.toString();
    }

    public final <K, V> Map<K, V> f() {
        return new ConcurrentHashMap();
    }

    public final <K> Set<K> g() {
        Set<K> setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        s.h(setNewSetFromMap, "newSetFromMap(...)");
        return setNewSetFromMap;
    }

    public final <R> R h(Object lock, z30.a<? extends R> block) {
        R rInvoke;
        s.i(lock, "lock");
        s.i(block, "block");
        synchronized (lock) {
            rInvoke = block.invoke();
        }
        return rInvoke;
    }
}
