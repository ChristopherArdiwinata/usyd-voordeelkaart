package p40;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o60.j;

/* JADX INFO: compiled from: ValueClassRepresentation.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class q1<Type extends o60.j> {
    public /* synthetic */ q1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract boolean a(t50.f fVar);

    public final <Other extends o60.k> q1<Other> b(z30.l<? super Type, ? extends Other> transform) {
        kotlin.jvm.internal.s.i(transform, "transform");
        if (this instanceof a0) {
            a0 a0Var = (a0) this;
            return new a0(a0Var.c(), transform.invoke(a0Var.d()));
        }
        if (!(this instanceof i0)) {
            throw new NoWhenBranchMatchedException();
        }
        List<l30.s<t50.f, Type>> listC = ((i0) this).c();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listC, 10));
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            l30.s sVar = (l30.s) it.next();
            arrayList.add(l30.z.a((t50.f) sVar.a(), transform.invoke((o60.j) sVar.b())));
        }
        return new i0(arrayList);
    }

    private q1() {
    }
}
