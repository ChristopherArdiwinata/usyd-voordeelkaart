package l50;

import java.util.Iterator;
import q40.h;

/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes5.dex */
final class g implements q40.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t50.c f46210a;

    public g(t50.c fqNameToMatch) {
        kotlin.jvm.internal.s.i(fqNameToMatch, "fqNameToMatch");
        this.f46210a = fqNameToMatch;
    }

    @Override // q40.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f k(t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        if (kotlin.jvm.internal.s.e(fqName, this.f46210a)) {
            return f.f46203a;
        }
        return null;
    }

    @Override // q40.h
    public boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<q40.c> iterator() {
        return kotlin.collections.u.n().iterator();
    }

    @Override // q40.h
    public /* bridge */ boolean v0(t50.c cVar) {
        return h.b.b(this, cVar);
    }
}
