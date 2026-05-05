package r60;

import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r60.g;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t50.f f64742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x60.o f64743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Collection<t50.f> f64744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z30.l<p40.z, String> f64745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f[] f64746e;

    /* JADX INFO: compiled from: modifierChecks.kt */
    static final class a implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f64747a = new a();

        a() {
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(p40.z zVar) {
            kotlin.jvm.internal.s.i(zVar, "<this>");
            return null;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    static final class b implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f64748a = new b();

        b() {
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(p40.z zVar) {
            kotlin.jvm.internal.s.i(zVar, "<this>");
            return null;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    static final class c implements z30.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f64749a = new c();

        c() {
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(p40.z zVar) {
            kotlin.jvm.internal.s.i(zVar, "<this>");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private h(t50.f fVar, x60.o oVar, Collection<t50.f> collection, z30.l<? super p40.z, String> lVar, f... fVarArr) {
        this.f64742a = fVar;
        this.f64743b = oVar;
        this.f64744c = collection;
        this.f64745d = lVar;
        this.f64746e = fVarArr;
    }

    public final g a(p40.z functionDescriptor) {
        kotlin.jvm.internal.s.i(functionDescriptor, "functionDescriptor");
        for (f fVar : this.f64746e) {
            String strC = fVar.c(functionDescriptor);
            if (strC != null) {
                return new g.b(strC);
            }
        }
        String strInvoke = this.f64745d.invoke(functionDescriptor);
        return strInvoke != null ? new g.b(strInvoke) : g.c.f64741b;
    }

    public final boolean b(p40.z functionDescriptor) {
        kotlin.jvm.internal.s.i(functionDescriptor, "functionDescriptor");
        if (this.f64742a != null && !kotlin.jvm.internal.s.e(functionDescriptor.getName(), this.f64742a)) {
            return false;
        }
        if (this.f64743b != null) {
            String strB = functionDescriptor.getName().b();
            kotlin.jvm.internal.s.h(strB, "asString(...)");
            if (!this.f64743b.j(strB)) {
                return false;
            }
        }
        Collection<t50.f> collection = this.f64744c;
        return collection == null || collection.contains(functionDescriptor.getName());
    }

    public /* synthetic */ h(t50.f fVar, f[] fVarArr, z30.l lVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, fVarArr, (z30.l<? super p40.z, String>) ((i11 & 4) != 0 ? a.f64747a : lVar));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(t50.f name, f[] checks, z30.l<? super p40.z, String> additionalChecks) {
        this(name, (x60.o) null, (Collection<t50.f>) null, additionalChecks, (f[]) Arrays.copyOf(checks, checks.length));
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(checks, "checks");
        kotlin.jvm.internal.s.i(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ h(x60.o oVar, f[] fVarArr, z30.l lVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(oVar, fVarArr, (z30.l<? super p40.z, String>) ((i11 & 4) != 0 ? b.f64748a : lVar));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(x60.o regex, f[] checks, z30.l<? super p40.z, String> additionalChecks) {
        this((t50.f) null, regex, (Collection<t50.f>) null, additionalChecks, (f[]) Arrays.copyOf(checks, checks.length));
        kotlin.jvm.internal.s.i(regex, "regex");
        kotlin.jvm.internal.s.i(checks, "checks");
        kotlin.jvm.internal.s.i(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ h(Collection collection, f[] fVarArr, z30.l lVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((Collection<t50.f>) collection, fVarArr, (z30.l<? super p40.z, String>) ((i11 & 4) != 0 ? c.f64749a : lVar));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(Collection<t50.f> nameList, f[] checks, z30.l<? super p40.z, String> additionalChecks) {
        this((t50.f) null, (x60.o) null, nameList, additionalChecks, (f[]) Arrays.copyOf(checks, checks.length));
        kotlin.jvm.internal.s.i(nameList, "nameList");
        kotlin.jvm.internal.s.i(checks, "checks");
        kotlin.jvm.internal.s.i(additionalChecks, "additionalChecks");
    }
}
