package w50;

import java.util.Collection;

/* JADX INFO: compiled from: OverridingStrategy.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class n {
    public abstract void a(p40.b bVar);

    public abstract void b(p40.b bVar, p40.b bVar2);

    public abstract void c(p40.b bVar, p40.b bVar2);

    public void d(p40.b member, Collection<? extends p40.b> overridden) {
        kotlin.jvm.internal.s.i(member, "member");
        kotlin.jvm.internal.s.i(overridden, "overridden");
        member.C0(overridden);
    }
}
