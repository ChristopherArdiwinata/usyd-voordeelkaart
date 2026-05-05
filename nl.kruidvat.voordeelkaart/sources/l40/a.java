package l40;

import d50.i0;
import d50.j0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import m50.x;
import p40.g1;
import t50.b;
import t50.c;

/* JADX INFO: compiled from: SpecialJvmAnnotations.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f45890a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<b> f45891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f45892c;

    static {
        List listQ = u.q(j0.f23130a, j0.f23141l, j0.f23142m, j0.f23133d, j0.f23135f, j0.f23138i);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        b.a aVar = b.f71088d;
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(aVar.c((c) it.next()));
        }
        f45891b = linkedHashSet;
        b.a aVar2 = b.f71088d;
        c REPEATABLE_ANNOTATION = j0.f23139j;
        s.h(REPEATABLE_ANNOTATION, "REPEATABLE_ANNOTATION");
        f45892c = aVar2.c(REPEATABLE_ANNOTATION);
    }

    private a() {
    }

    public final b a() {
        return f45892c;
    }

    public final Set<b> b() {
        return f45891b;
    }

    public final boolean c(x klass) {
        s.i(klass, "klass");
        kotlin.jvm.internal.j0 j0Var = new kotlin.jvm.internal.j0();
        klass.c(new C0653a(j0Var), null);
        return j0Var.f45117a;
    }

    /* JADX INFO: renamed from: l40.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SpecialJvmAnnotations.kt */
    public static final class C0653a implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.j0 f45893a;

        C0653a(kotlin.jvm.internal.j0 j0Var) {
            this.f45893a = j0Var;
        }

        @Override // m50.x.c
        public x.a c(b classId, g1 source) {
            s.i(classId, "classId");
            s.i(source, "source");
            if (!s.e(classId, i0.f23119a.a())) {
                return null;
            }
            this.f45893a.f45117a = true;
            return null;
        }

        @Override // m50.x.c
        public void a() {
        }
    }
}
