package kotlin;

import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l30.j0;
import z30.a;
import z30.l;

/* JADX INFO: renamed from: ix.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraPositionState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lix/b;", "a", "()Lix/b;"}, k = 3, mv = {1, 9, 0})
public final class C2274e extends u implements a<C2262b> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ l<C2262b, j0> f40152b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2274e(l<? super C2262b, j0> lVar) {
        super(0);
        this.f40152b = lVar;
    }

    @Override // z30.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C2262b invoke() {
        C2262b c2262b = new C2262b(null, 1, null);
        this.f40152b.invoke(c2262b);
        return c2262b;
    }
}
