package m50;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: SignatureBuildingComponents.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f49353a = new f0();

    private f0() {
    }

    private final String c(String str) {
        if (str.length() <= 1) {
            return str;
        }
        return 'L' + str + ';';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence l(String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return f49353a.c(it);
    }

    public final String[] b(String... signatures) {
        kotlin.jvm.internal.s.i(signatures, "signatures");
        ArrayList arrayList = new ArrayList(signatures.length);
        for (String str : signatures) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public final Set<String> d(String internalName, String... signatures) {
        kotlin.jvm.internal.s.i(internalName, "internalName");
        kotlin.jvm.internal.s.i(signatures, "signatures");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : signatures) {
            linkedHashSet.add(internalName + com.modiface.mfecommon.utils.h.f20778d + str);
        }
        return linkedHashSet;
    }

    public final Set<String> e(String name, String... signatures) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(signatures, "signatures");
        return d(h(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    public final Set<String> f(String name, String... signatures) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(signatures, "signatures");
        return d(i(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    public final String g(String name) {
        kotlin.jvm.internal.s.i(name, "name");
        return "java/util/function/" + name;
    }

    public final String h(String name) {
        kotlin.jvm.internal.s.i(name, "name");
        return "java/lang/" + name;
    }

    public final String i(String name) {
        kotlin.jvm.internal.s.i(name, "name");
        return "java/util/" + name;
    }

    public final String j(String name) {
        kotlin.jvm.internal.s.i(name, "name");
        return "java/util/concurrent/atomic/" + name;
    }

    public final String k(String name, List<String> parameters, String ret) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(parameters, "parameters");
        kotlin.jvm.internal.s.i(ret, "ret");
        return name + '(' + kotlin.collections.u.C0(parameters, "", null, null, 0, null, e0.f49352a, 30, null) + ')' + c(ret);
    }

    public final String m(String internalName, String jvmDescriptor) {
        kotlin.jvm.internal.s.i(internalName, "internalName");
        kotlin.jvm.internal.s.i(jvmDescriptor, "jvmDescriptor");
        return internalName + com.modiface.mfecommon.utils.h.f20778d + jvmDescriptor;
    }
}
