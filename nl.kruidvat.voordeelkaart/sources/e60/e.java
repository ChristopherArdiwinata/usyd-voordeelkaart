package e60;

import k60.e1;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ImplicitClassReceiver.kt */
/* JADX INFO: loaded from: classes5.dex */
public class e implements g, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p40.e f25000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f25001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p40.e f25002c;

    public e(p40.e classDescriptor, e eVar) {
        s.i(classDescriptor, "classDescriptor");
        this.f25000a = classDescriptor;
        this.f25001b = eVar == null ? this : eVar;
        this.f25002c = classDescriptor;
    }

    @Override // e60.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e1 getType() {
        e1 e1VarO = this.f25000a.o();
        s.h(e1VarO, "getDefaultType(...)");
        return e1VarO;
    }

    public boolean equals(Object obj) {
        p40.e eVar = this.f25000a;
        e eVar2 = obj instanceof e ? (e) obj : null;
        return s.e(eVar, eVar2 != null ? eVar2.f25000a : null);
    }

    public int hashCode() {
        return this.f25000a.hashCode();
    }

    @Override // e60.i
    public final p40.e s() {
        return this.f25000a;
    }

    public String toString() {
        return "Class{" + getType() + '}';
    }
}
